package ru.vk.myproject.ui.contentsprovider

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.net.toUri
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.navArgs
import coil.load
import coil.transform.CircleCropTransformation
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import ru.vk.myproject.R
import ru.vk.myproject.databinding.FragmentContactBinding
import ru.vk.myproject.viewmodel.ContactViewModel
import kotlin.getValue

@AndroidEntryPoint
class ContactFragment : Fragment() {
    private var _binding: FragmentContactBinding? = null
    private val binding get() = _binding!!
    private val args: ContactFragmentArgs by navArgs()
    private val viewModel: ContactViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentContactBinding.inflate(inflater, container, false)

        viewLifecycleOwner.lifecycleScope.launch {
           val contact = viewModel.getDataContactById(args.contactId)
            if(contact.photo !=null){
                binding.avatarImageView.setImageBitmap(contact.photo)
                binding.nameTextView.text = contact.name
                contact.phones.forEach { binding.phoneTextView.text = it.toString() }
            }
        }



        return binding.root
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}