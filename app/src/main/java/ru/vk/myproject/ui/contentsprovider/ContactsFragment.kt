package ru.vk.myproject.ui.contentsprovider

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import dagger.hilt.android.AndroidEntryPoint
import ru.vk.myproject.R
import ru.vk.myproject.adapter.ContactsAdapter
import ru.vk.myproject.databinding.FragmentContactsBinding
import ru.vk.myproject.dto.Contact
import ru.vk.myproject.viewmodel.ContactsViewModel

@AndroidEntryPoint
class ContactsFragment : Fragment() {
    private var _binding: FragmentContactsBinding? = null
    private val binding get() = _binding!!
    private val viewModel: ContactsViewModel by viewModels()
    private lateinit var adapter: ContactsAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentContactsBinding.inflate(inflater, container, false)

        adapter =  ContactsAdapter(onItemClick = ::navigateToContactFragment)
        binding.contactsRecyclerView.adapter = adapter
        viewModel.listContacts.observe(viewLifecycleOwner) {
            adapter.submitList(it)
        }

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.exitButton.setOnClickListener {
            findNavController().navigate(R.id.action_contactsFragment_to_contentProviderMenuFragment)
        }
    }

    private fun navigateToContactFragment(contactId: String) {
        findNavController().navigate(
            ContactsFragmentDirections.actionContactsFragmentToContactFragment(
                contactId
            )
        )
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}