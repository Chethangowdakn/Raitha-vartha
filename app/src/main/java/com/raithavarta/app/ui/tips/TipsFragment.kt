package com.raithavarta.app.ui.tips

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.google.android.material.snackbar.Snackbar
import com.raithavarta.app.R
import com.raithavarta.app.adapters.TipCardAdapter
import com.raithavarta.app.databinding.FragmentTipsBinding
import com.raithavarta.app.model.CropCategory
import com.raithavarta.app.viewmodel.TipsViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlin.math.abs

@AndroidEntryPoint
class TipsFragment : Fragment() {
    private var _binding: FragmentTipsBinding? = null
    private val binding get() = _binding!!
    private val viewModel: TipsViewModel by viewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentTipsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val adapter = TipCardAdapter(
            onLike = { viewModel.like(it) },
            onSave = {
                viewModel.save(it)
                Snackbar.make(binding.root, R.string.tip_saved, Snackbar.LENGTH_SHORT).show()
            },
            onViewed = { viewModel.viewed(it) }
        )
        binding.tipPager.adapter = adapter
        binding.tipPager.offscreenPageLimit = 2
        binding.tipPager.setPageTransformer { page, position ->
            page.alpha = 0.75f + (1 - abs(position)) * 0.25f
            page.scaleY = 0.92f + (1 - abs(position)) * 0.08f
        }

        binding.chipGroup.setOnCheckedStateChangeListener { _, checkedIds ->
            val category = when (checkedIds.firstOrNull()) {
                R.id.chipPaddy -> CropCategory.PADDY
                R.id.chipCoconut -> CropCategory.COCONUT
                R.id.chipTomato -> CropCategory.TOMATO
                R.id.chipAreca -> CropCategory.ARECA_NUT
                else -> CropCategory.ALL
            }
            viewModel.filter(category)
        }

        viewModel.tips.observe(viewLifecycleOwner) { tips ->
            adapter.submitList(tips)
        }
    }

    override fun onDestroyView() {
        _binding = null
        super.onDestroyView()
    }
}
