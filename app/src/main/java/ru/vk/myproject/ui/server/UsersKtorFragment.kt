package ru.vk.myproject.ui.server

import androidx.fragment.app.viewModels
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import ru.vk.myproject.R
import ru.vk.myproject.adapter.UsersKtorAdapter
import ru.vk.myproject.databinding.FragmentKtorUsersBinding
import ru.vk.myproject.dto.UserKtorUiState
import ru.vk.myproject.server.LocalKtorServer
import ru.vk.myproject.storage.TokenStorage
import ru.vk.myproject.viewmodel.server.UsersKtorViewModel
import javax.inject.Inject

@AndroidEntryPoint
class UsersKtorFragment : Fragment() {
    private var _binding: FragmentKtorUsersBinding? = null
    private val binding get() = _binding!!

    private val viewModel: UsersKtorViewModel by viewModels()
    private lateinit var adapter: UsersKtorAdapter

    @Inject
    lateinit var tokenStorage: TokenStorage

    @Inject
    lateinit var localServer: LocalKtorServer

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentKtorUsersBinding.inflate(inflater, container, false)
        initGetAllUsers()

        adapter = UsersKtorAdapter(deleteUserOnClick = ::deleteUserKtor)
        binding.usersRecyclerView.adapter = adapter

        binding.tokenTextView.text = tokenStorage.getAccessToken()

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->
                    when (state) {
                        is UserKtorUiState.Error -> {}
                        UserKtorUiState.Loading -> {}
                        is UserKtorUiState.Success -> {
                            adapter.submitList(state.userList)
                        }
                    }
                }
            }
        }


        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.exitButton.setOnClickListener {
            localServer.stop()
            findNavController().navigate(R.id.action_usersKtorFragment_to_serverFragment)
        }
    }

    private fun deleteUserKtor(id: Int) {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.deleteUserById(id)
            viewModel.getAllUsers()
        }
    }

    private fun initGetAllUsers() {
        viewModel.getAllUsers()
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}