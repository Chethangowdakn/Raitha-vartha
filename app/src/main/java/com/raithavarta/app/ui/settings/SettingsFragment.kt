package com.raithavarta.app.ui.settings

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.google.android.material.snackbar.Snackbar
import com.raithavarta.app.R
import com.raithavarta.app.databinding.FragmentSettingsBinding
import com.raithavarta.app.viewmodel.SettingsViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class SettingsFragment : Fragment() {
    private var _binding: FragmentSettingsBinding? = null
    private val binding get() = _binding!!
    private val viewModel: SettingsViewModel by viewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentSettingsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        viewModel.language.observe(viewLifecycleOwner) {
            binding.languageToggle.check(if (it == "kn") R.id.kannadaButton else R.id.englishButton)
        }
        viewModel.darkMode.observe(viewLifecycleOwner) { binding.darkModeSwitch.isChecked = it }
        viewModel.textSize.observe(viewLifecycleOwner) {
            binding.textSizeToggle.check(
                when (it) {
                    "Large" -> R.id.largeButton
                    "Extra Large" -> R.id.xlButton
                    else -> R.id.normalButton
                }
            )
        }

        binding.languageToggle.addOnButtonCheckedListener { _, checkedId, isChecked ->
            if (!isChecked) return@addOnButtonCheckedListener
            viewModel.setLanguage(if (checkedId == R.id.kannadaButton) "kn" else "en")
            Snackbar.make(binding.root, R.string.language_restart, Snackbar.LENGTH_SHORT).show()
        }
        binding.darkModeSwitch.setOnCheckedChangeListener { _, checked -> viewModel.setDarkMode(checked) }
        binding.textSizeToggle.addOnButtonCheckedListener { _, checkedId, isChecked ->
            if (!isChecked) return@addOnButtonCheckedListener
            val size = when (checkedId) {
                R.id.largeButton -> "Large"
                R.id.xlButton -> "Extra Large"
                else -> "Normal"
            }
            viewModel.setTextSize(size)
        }
    }

    override fun onDestroyView() {
        _binding = null
        super.onDestroyView()
    }
}
