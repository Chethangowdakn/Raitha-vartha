package com.raithavarta.app.ui.ask

import android.graphics.Bitmap
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.bumptech.glide.Glide
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.snackbar.Snackbar
import com.raithavarta.app.R
import com.raithavarta.app.databinding.FragmentAskExpertBinding
import com.raithavarta.app.viewmodel.AskExpertViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class AskExpertFragment : Fragment() {
    private var _binding: FragmentAskExpertBinding? = null
    private val binding get() = _binding!!
    private val viewModel: AskExpertViewModel by viewModels()
    private var hasImage = false

    private val pickImage = registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        uri?.let {
            hasImage = true
            Glide.with(binding.previewImage).load(it).centerCrop().into(binding.previewImage)
        }
    }

    private val takePicture = registerForActivityResult(ActivityResultContracts.TakePicturePreview()) { bitmap: Bitmap? ->
        bitmap?.let {
            hasImage = true
            Glide.with(binding.previewImage).load(it).centerCrop().into(binding.previewImage)
        }
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentAskExpertBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        binding.uploadButton.setOnClickListener {
            MaterialAlertDialogBuilder(requireContext())
                .setTitle(R.string.upload_leaf_image)
                .setItems(arrayOf(getString(R.string.gallery), getString(R.string.camera))) { _, which ->
                    if (which == 0) pickImage.launch("image/*") else takePicture.launch(null)
                }
                .show()
        }
        binding.analyzeButton.setOnClickListener {
            if (hasImage) viewModel.analyze() else Snackbar.make(binding.root, R.string.upload_leaf_image, Snackbar.LENGTH_SHORT).show()
        }
        viewModel.loading.observe(viewLifecycleOwner) { loading ->
            binding.progress.visibility = if (loading) View.VISIBLE else View.GONE
            binding.analyzeButton.isEnabled = !loading
        }
        viewModel.result.observe(viewLifecycleOwner) { result ->
            result ?: return@observe
            binding.resultCard.visibility = View.VISIBLE
            binding.diseaseText.text = getString(R.string.possible_disease) + ":\n" + result.disease
            binding.actionText.text = getString(R.string.suggested_action) + ":\n" + result.action
            binding.confidenceText.text = getString(R.string.confidence) + ": " + result.confidence + "%"
            binding.preventionText.text = getString(R.string.prevention_tips) + ":\n" + result.prevention
        }
    }

    override fun onDestroyView() {
        _binding = null
        super.onDestroyView()
    }
}
