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
    private lateinit var contact: ContactDetails

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentContactBinding.inflate(inflater, container, false)

        viewLifecycleOwner.lifecycleScope.launch {
            contact = viewModel.getDataContactById(args.contactId)
            if (contact.photoUri != null) {
                binding.avatarImageView.load(contact.photoUri!!.toUri()) {
                    crossfade(true)
                    placeholder(R.drawable.ic_contact_24)
                    error(R.drawable.ic_contact_24)
                    transformations(CircleCropTransformation())
                }
            } else {
                binding.avatarImageView.setImageResource(R.drawable.ic_contact_24)
            }
            binding.nameTextView.text = contact.name
            binding.phoneTextView.text = contact.phoneNumbers.filterNotNull().firstOrNull()
            if (contact.emails.isEmpty()) {
                binding.emailTextView.setText(R.string.email_missing)
            } else {
                binding.emailTextView.text = contact.emails.first()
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
            viewLifecycleOwner.lifecycleScope.launch {
                contact = viewModel.getDataContactById(args.contactId)
                findNavController().navigate(
                    ContactFragmentDirections.actionContactFragmentToEditContactFragment(
                        contactName = contact.name,
                        contactId = contact.id,
                        contactPhone = contact.phoneNumbers.firstOrNull(),
                        contactPhotoUri = contact.photoUri,
                        contactEmail = contact.emails.firstOrNull()
                    )
                )
            }
        }
    }


    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}