package ru.vk.myproject.ui.broadcastreceive

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import ru.vk.myproject.R
import ru.vk.myproject.databinding.FragmentBroadcastReceiveBinding


class BroadcastReceiveFragment : Fragment() {
    private var _binding: FragmentBroadcastReceiveBinding? =null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View{
    _binding = FragmentBroadcastReceiveBinding.inflate(inflater, container, false)


    return binding.root}

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.exitButton.setOnClickListener {
            findNavController().navigate(R.id.action_broadcastReceiveFragment_to_mainFragment)
        }

        binding.usbConnectButton.setOnClickListener {
            findNavController().navigate(R.id.action_broadcastReceiveFragment_to_BRUsbFragment)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}