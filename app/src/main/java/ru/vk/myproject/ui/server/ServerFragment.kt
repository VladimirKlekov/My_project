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
import androidx.room.Room
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import ru.vk.myproject.R
import ru.vk.myproject.databinding.FragmentServerBinding
import ru.vk.myproject.server.LocalKtorServer
import ru.vk.myproject.viewmodel.server.ServerViewModel
import java.net.HttpURLConnection
import java.net.Inet4Address
import java.net.NetworkInterface
import java.net.URL


@AndroidEntryPoint
class ServerFragment : Fragment() {
    private var _binding: FragmentServerBinding? = null
    private val binding get() = _binding!!
    private val localServer = LocalKtorServer(port = 8080)
    private val viewModel: ServerViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentServerBinding.inflate(inflater, container, false)

//        binding.startServerButton.visibility = View.GONE
        binding.serverEnableTextView.visibility = View.GONE
        val title = "Получение IP адреса..."
        binding.ipAddressTextView.text = title
        val redColor = ContextCompat.getColor(requireContext(), R.color.red)
        binding.serverImageView.imageTintList = ColorStateList.valueOf(redColor)

        val appContext = requireContext().applicationContext

//        val db = Room.databaseBuilder(
//            appContext,
//            AppDatabase::class.java,
//            "server-db"
//        ).build()

//        localServer = LocalServer(db.usersDao())

//        viewLifecycleOwner.lifecycleScope.launch {
            val publicIp = getLocalIpAddress()
            binding.ipAddressTextView.text = publicIp ?: "Не удалось получить IP"
            if (publicIp != null) binding.startServerButton.visibility = View.VISIBLE
//        }

        viewLifecycleOwner.lifecycleScope.launch {
            val publicIp = viewModel.ip()



//            withContext(Dispatchers.Main) {
//                Toast.makeText(requireContext(), publicIp.toString(), Toast.LENGTH_SHORT).show()
//                binding.ipAddressTextView.text = publicIp ?: "Не удалось получить IP"
//                val greenColor =
//                    ContextCompat.getColor(requireContext(), R.color.bright_green)
//                binding.serverImageView.imageTintList =
//                    ColorStateList.valueOf(greenColor)
//            }
        }
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.startServerButton.setOnClickListener {
            viewLifecycleOwner.lifecycleScope.launch(Dispatchers.IO) {
                val d = localServer.start()

                withContext(Dispatchers.Main){
                Toast.makeText(requireContext(), d.toString(), Toast.LENGTH_SHORT).show()}}

        }

binding.sinInButton.setOnClickListener {
    viewLifecycleOwner.lifecycleScope.launch(Dispatchers.IO) {
        val r = viewModel.test()
        withContext(Dispatchers.Main){
            Toast.makeText(requireContext(), r.toString(), Toast.LENGTH_SHORT).show()
        }

    }
}


        binding.exitButton.setOnClickListener {
            viewLifecycleOwner.lifecycleScope.launch(Dispatchers.IO) {
                localServer.stop()
            }
            findNavController().navigate(R.id.action_serverFragment_to_mainFragment)
        }}


    fun getLocalIpAddress(): String? {
        val interfaces = NetworkInterface.getNetworkInterfaces() ?: return null
        for (intf in interfaces) {
            if (!intf.isUp || intf.isLoopback) continue
            for (addr in intf.inetAddresses) {
                if (!addr.isLoopbackAddress && addr is Inet4Address) {
                    return addr.hostAddress
                }
            }
        }
        return null
    }

//    private suspend fun fetchPublicIpv4(): String? = withContext(Dispatchers.IO) {
//        // Список сервисов, которые отдают строго чистый IPv4 текстом
//        val services = listOf(
//            "https://ipify.org",
//            "https://icanhazip.com",
//            "https://amazonaws.com"
//        )
//
//        for (serviceUrl in services) {
//            try {
//                val connection = (URL(serviceUrl).openConnection() as HttpURLConnection).apply {
//                    connectTimeout = 4000
//                    readTimeout = 4000
//                    requestMethod = "GET"
//                }
//
//                if (connection.responseCode == HttpURLConnection.HTTP_OK) {
//                    val ip = connection.inputStream.bufferedReader().use { it.readText().trim() }
//                    connection.disconnect()
//
//                    if (ip.matches(Regex("^\\d{1,3}(\\.\\d{1,3}){3}$"))) {
//                        return@withContext ip
//                    }
//                }
//                connection.disconnect()
//            } catch (_: Exception) {
//
//            }
//        }
//        return@withContext null
//    }

    override fun onDestroy() {
        super.onDestroy()
        localServer.stop()
        _binding = null
    }
}