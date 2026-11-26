package ru.vk.myproject.ui.server

import android.content.res.ColorStateList
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import ru.vk.myproject.R
import ru.vk.myproject.databinding.FragmentServerBinding
import ru.vk.myproject.dto.UserKtor
import ru.vk.myproject.server.LocalKtorServer
import ru.vk.myproject.viewmodel.server.ServerViewModel
import javax.inject.Inject
import kotlin.time.Duration.Companion.milliseconds


@AndroidEntryPoint
class ServerFragment : Fragment() {
    private var _binding: FragmentServerBinding? = null
    private val binding get() = _binding!!

    @Inject
    lateinit var localServer: LocalKtorServer

    private val viewModel: ServerViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentServerBinding.inflate(inflater, container, false)

        val title = "Получение IP адреса..."
        binding.ipAddressTextView.text = title
        val redColor = ContextCompat.getColor(requireContext(), R.color.red)
        binding.serverImageView.imageTintList = ColorStateList.valueOf(redColor)
        binding.startServerButton.visibility = View.GONE
        binding.sinInServerLinearLayout.visibility = View.GONE


        viewLifecycleOwner.lifecycleScope.launch {
            val publicIp = viewModel.getIp()
            withContext(Dispatchers.Main) {
                binding.ipAddressTextView.text = publicIp ?: "Не удалось получить IP"
                if (publicIp != null) binding.startServerButton.visibility = View.VISIBLE
            }
        }


        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)



        binding.startServerButton.setOnClickListener {
            viewLifecycleOwner.lifecycleScope.launch(Dispatchers.IO) {
                localServer.start()
                val statusServer = viewModel.testServer()
                withContext(Dispatchers.Main) {
                    binding.startServerButton.visibility = View.GONE
                    binding.serverStatusTextView.text = statusServer
                    val greenColor = ContextCompat.getColor(requireContext(), R.color.bright_green)
                    binding.serverImageView.imageTintList = ColorStateList.valueOf(greenColor)
                    delay(2000L.milliseconds)
                    binding.idAddressLinearLayout.visibility = View.GONE
                    binding.sinInServerLinearLayout.visibility = View.VISIBLE
                    binding.singInTextView.text = getString(R.string.user_registration)
                }
            }

        }


        binding.sinInButton.setOnClickListener {
            val loginFr = binding.loginTextView.text.toString()
            val passwordFr = binding.passwordTextView.text.toString()
            val userKtor = UserKtor(
                id = 0,
                login = loginFr,
                password = passwordFr,
                token = ""
            )
            viewModel.insertUser(userKtor)
            viewModel.successfulRegistration.observe(viewLifecycleOwner) {
                if (it == true) {
                    Toast.makeText(requireContext(), "Регистарция успешна", Toast.LENGTH_SHORT).show()
                    findNavController().navigate(R.id.action_serverFragment_to_usersKtorFragment)
                } else {
                    Toast.makeText(requireContext(), "Отказано в доступе", Toast.LENGTH_SHORT).show()
                }
            }
        }


        binding.exitButton.setOnClickListener {
            viewLifecycleOwner.lifecycleScope.launch(Dispatchers.IO) {
                localServer.stop()
            }
            findNavController().navigate(R.id.action_serverFragment_to_mainFragment)
        }
    }


    override fun onDestroy() {
        super.onDestroy()
        localServer.stop()
        _binding = null
    }
}