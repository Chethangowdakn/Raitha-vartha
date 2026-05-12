package com.raithavarta.app.ui.stories

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.raithavarta.app.adapters.SuccessStoryAdapter
import com.raithavarta.app.databinding.FragmentStoriesBinding
import com.raithavarta.app.viewmodel.StoriesViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class SuccessStoriesFragment : Fragment() {
    private var _binding: FragmentStoriesBinding? = null
    private val binding get() = _binding!!
    private val viewModel: StoriesViewModel by viewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentStoriesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val adapter = SuccessStoryAdapter()
        binding.storiesList.layoutManager = LinearLayoutManager(requireContext())
        binding.storiesList.adapter = adapter
        viewModel.stories.observe(viewLifecycleOwner) { adapter.submitList(it) }
    }

    override fun onDestroyView() {
        _binding = null
        super.onDestroyView()
    }
}
