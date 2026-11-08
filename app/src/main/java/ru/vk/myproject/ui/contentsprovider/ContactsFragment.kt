package ru.vk.myproject.ui.contentsprovider

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import dagger.hilt.android.AndroidEntryPoint
import ru.vk.myproject.databinding.FragmentContactsBinding

@AndroidEntryPoint
class ContactsFragment : Fragment() {
    private var _binding: FragmentContactsBinding? = null
    private val binding get() = _binding
        ?: throw IllegalStateException("Binding forFragmentContactsBinding must not be null")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
    _binding = FragmentContactsBinding.inflate(inflater, container, false)


        return  binding.root
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}