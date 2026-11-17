package ru.vk.myproject.ui.contentsprovider.contacts

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.widget.SearchView
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import dagger.hilt.android.AndroidEntryPoint
import me.zhanghai.android.fastscroll.FastScrollerBuilder
import ru.vk.myproject.R
import ru.vk.myproject.adapter.ContactsAdapter
import ru.vk.myproject.databinding.FragmentContactsBinding
import ru.vk.myproject.viewmodel.contentsprovider.contacts.ContactsViewModel

@AndroidEntryPoint
class ContactsFragment : Fragment() {
    private var _binding: FragmentContactsBinding? = null
    private val binding get() = _binding!!
    private val viewModel: ContactsViewModel by viewModels()
    private lateinit var adapter: ContactsAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentContactsBinding.inflate(inflater, container, false)

        FastScrollerBuilder(binding.contactsRecyclerView)
            .useMd2Style() // Современный крупный и удобный стиль ползунка (Material Design 2)
            .build()
        adapter = ContactsAdapter(onItemClick = ::navigateToContactFragment)
        binding.contactsRecyclerView.adapter = adapter
        viewModel.listContacts.observe(viewLifecycleOwner) {
            adapter.submitList(it)

        }
        setupSearchView()
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.exitButton.setOnClickListener {
            findNavController().navigate(R.id.action_contactsFragment_to_contentProviderMenuFragment)
        }

        binding.createContactButton.setOnClickListener {
            findNavController().navigate(R.id.action_contactsFragment_to_addContactFragment)
        }


    }

    private fun navigateToContactFragment(contactId:Long) {
        findNavController().navigate(
            ContactsFragmentDirections.actionContactsFragmentToContactFragment(
                contactId
            )
        )
    }

    private fun setupSearchView() {
        binding.contactSearchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {

            override fun onQueryTextSubmit(query: String?): Boolean {
                binding.contactSearchView.clearFocus() // Скрываю клавиатуру при нажатии "Поиск"
                return true
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                filterContacts(newText)
                return true
            }
        })
    }

    private fun filterContacts(query: String?) {
        viewModel.listContacts.observe(viewLifecycleOwner) { listContacts ->
            val searchText = query?.trim().orEmpty()

            val filteredList = if (searchText.isEmpty()) {
                listContacts
            } else {
                listContacts.filter { contact ->
                    contact.displayNamePrimary?.contains(searchText, ignoreCase = true) ?: false
                }
            }

            adapter.submitList(filteredList) {
                binding.contactsRecyclerView.scrollToPosition(0)
            }
        }
    }


    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}