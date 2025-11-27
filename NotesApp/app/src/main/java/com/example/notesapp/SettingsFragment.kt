package com.example.notesapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.notesapp.databinding.FragmentSettingsBinding

class SettingsFragment : Fragment() {

    private var _binding: FragmentSettingsBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSettingsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Simulate theme switch (just for demonstration)
        binding.switchTheme.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                binding.textViewThemeLabel.text = getString(R.string.dark_theme)
            } else {
                binding.textViewThemeLabel.text = getString(R.string.light_theme)
            }
        }

        // Set initial state
        binding.switchTheme.isChecked = false
        binding.textViewThemeLabel.text = getString(R.string.light_theme)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

