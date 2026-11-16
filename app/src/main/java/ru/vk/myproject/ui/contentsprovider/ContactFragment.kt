package ru.vk.myproject.ui.contentsprovider

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.net.toUri
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import coil.load
import coil.transform.CircleCropTransformation
import contacts.core.util.phoneList
import contacts.core.util.phones
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import ru.vk.myproject.R
import ru.vk.myproject.databinding.FragmentContactBinding
import ru.vk.myproject.dto.ContactDetails
import ru.vk.myproject.viewmodel.ContactViewModel
import kotlin.collections.filterNotNull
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
            val contact = viewModel.getDataContactById(args.lookupKey)

            if (contact != null) {
                if (contact.photoUri != null) {
                    binding.avatarImageView.load(contact.photoUri) {
                        crossfade(true)
                        placeholder(R.drawable.ic_contact_24)
                        error(R.drawable.ic_contact_24)
                        transformations(CircleCropTransformation())
                    }
                } else {
                    binding.avatarImageView.setImageResource(R.drawable.ic_contact_24)
                }


                binding.nameTextView.text = contact.displayNamePrimary
                contact.phoneList().forEach {
                    if (it.number == null) {
                        binding.phoneTextView.text = it.normalizedNumber
                    } else {
                        binding.phoneTextView.text = it.number
                    }

                }
            }
        }



        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.exitButton.setOnClickListener {
            findNavController().navigate(R.id.action_contactFragment_to_contactsFragment)
        }

        binding.editButton.setOnClickListener {
            navigateToEditContactFragment(args.lookupKey)
        }
    }

    private fun navigateToEditContactFragment(lookupKey: String) {
        findNavController().navigate(
            ContactFragmentDirections.actionContactFragmentToEditContactFragment(lookupKey)
        )
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}