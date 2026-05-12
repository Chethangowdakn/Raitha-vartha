package com.raithavarta.app.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.bumptech.glide.Glide
import com.raithavarta.app.R
import com.raithavarta.app.databinding.FragmentHomeBinding
import com.raithavarta.app.model.CropCategory
import com.raithavarta.app.viewmodel.TipsViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class HomeFragment : Fragment() {
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private val viewModel: TipsViewModel by viewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        viewModel.tips.observe(viewLifecycleOwner) { tips ->
            tips.firstOrNull()?.let { tip ->
                val card = binding.todayTip
                Glide.with(card.cropImage).load(tip.imageRes).into(card.cropImage)
                card.cropName.text = tip.cropName
                card.pestName.text = tip.pestName
                card.actionTip.text = tip.actionTip
                card.kannadaTip.text = tip.kannadaTip
                card.bestTime.text = getString(R.string.best_time) + ": " + tip.bestTime
                card.district.text = getString(R.string.district) + ": " + tip.district
                card.soilType.text = getString(R.string.soil_type) + ": " + tip.soilType
                card.likeButton.setOnClickListener { viewModel.like(tip) }
                card.saveButton.setOnClickListener { viewModel.save(tip) }
                card.shareButton.setOnClickListener { findNavController().navigate(R.id.tipsFragment) }
            }
        }

        binding.chipPaddy.setOnClickListener { openTips(CropCategory.PADDY) }
        binding.chipAreca.setOnClickListener { openTips(CropCategory.ARECA_NUT) }
        binding.chipCoconut.setOnClickListener { openTips(CropCategory.COCONUT) }
        binding.chipTomato.setOnClickListener { openTips(CropCategory.TOMATO) }
        binding.storiesButton.setOnClickListener {
            findNavController().navigate(R.id.action_homeFragment_to_successStoriesFragment)
        }
    }

    private fun openTips(category: CropCategory) {
        viewModel.filter(category)
        findNavController().navigate(R.id.tipsFragment)
    }

    override fun onDestroyView() {
        _binding = null
        super.onDestroyView()
    }
}
