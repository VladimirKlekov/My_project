package ru.vk.myproject.ui.contentsprovider

import androidx.fragment.app.viewModels
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import dagger.hilt.android.AndroidEntryPoint
import ru.vk.myproject.databinding.FragmentContentProviderMenuBinding
import ru.vk.myproject.viewmodel.ContentProviderMenuViewModel

@AndroidEntryPoint
class ContentProviderMenuFragment : Fragment() {
    private var _binding: FragmentContentProviderMenuBinding? = null
    private val binding get() = _binding!!

    private val viewModel: ContentProviderMenuViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentContentProviderMenuBinding.inflate(inflater, container, false)

        return binding.root
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}