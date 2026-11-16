package ru.vk.myproject.ui.contentsprovider

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import coil.load
import coil.transform.CircleCropTransformation
import contacts.core.util.phoneList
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

        viewModel.messageContactDelete.observe(viewLifecycleOwner) {
            Toast.makeText(requireContext(), R.string.contact_deleted, Toast.LENGTH_SHORT).show()
        }

        viewLifecycleOwner.lifecycleScope.launch {
            val contact = viewModel.getDataContactById(args.contactId)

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
            navigateToEditContactFragment(args.contactId)
        }

        binding.deleteButton.setOnClickListener {
            viewModel.deleteContact(args.contactId)
        }
    }

    private fun navigateToEditContactFragment(contactId:Long) {
        findNavController().navigate(
            ContactFragmentDirections.actionContactFragmentToEditContactFragment(contactId)
        )
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}