package ru.vk.myproject.ui.maps

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import ru.vk.myproject.R
import androidx.navigation.fragment.findNavController
import ru.vk.myproject.databinding.FragmentMapsBinding


class MapsFragment : Fragment() {
    private var _binding: FragmentMapsBinding? = null
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMapsBinding.inflate(inflater, container, false)


        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.exitButton.setOnClickListener {
            findNavController().navigate(R.id.action_mapsFragment_to_mainFragment)
        }

        binding.openFreeMapButton.setOnClickListener {
            findNavController().navigate(R.id.action_mapsFragment_to_openFreeMapFragment)
        }
        binding.compassButton.setOnClickListener {
            findNavController().navigate(R.id.action_mapsFragment_to_compassFragment)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}