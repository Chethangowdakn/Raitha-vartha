package com.raithavarta.app.ui.saved

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.raithavarta.app.adapters.SavedTipAdapter
import com.raithavarta.app.databinding.FragmentSavedBinding
import com.raithavarta.app.viewmodel.TipsViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class SavedFragment : Fragment() {
    private var _binding: FragmentSavedBinding? = null
    private val binding get() = _binding!!
    private val viewModel: TipsViewModel by viewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentSavedBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val adapter = SavedTipAdapter(onLike = { viewModel.like(it) })
        binding.savedList.layoutManager = LinearLayoutManager(requireContext())
        binding.savedList.adapter = adapter
        viewModel.savedTips.observe(viewLifecycleOwner) { tips ->
            binding.emptyState.visibility = if (tips.isEmpty()) View.VISIBLE else View.GONE
            binding.savedList.visibility = if (tips.isEmpty()) View.GONE else View.VISIBLE
            adapter.submitList(tips)
        }
    }

    override fun onDestroyView() {
        _binding = null
        super.onDestroyView()
    }
}
