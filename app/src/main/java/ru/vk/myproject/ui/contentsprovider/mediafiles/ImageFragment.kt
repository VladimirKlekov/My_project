package ru.vk.myproject.ui.contentsprovider.mediafiles

import android.os.Build
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.annotation.RequiresApi
import androidx.navigation.NavArgs
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.bumptech.glide.Glide
import ru.vk.myproject.R
import ru.vk.myproject.databinding.FragmentImageBinding
import java.time.Instant
import java.time.LocalDateTime
import java.time.ZoneId
import java.time.format.DateTimeFormatter


class ImageFragment : Fragment() {
    private var _binding: FragmentImageBinding? = null
    private val binding get() = _binding!!

    private val args: ImageFragmentArgs by navArgs()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentImageBinding.inflate(inflater, container, false)

        return binding.root
    }

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.exitButton.setOnClickListener {
            findNavController().navigate(R.id.action_imageFragment_to_imagesFragment)
        }

        val instant = Instant.ofEpochMilli(args.date)
        val localDateTime = LocalDateTime.ofInstant(instant, ZoneId.systemDefault())
        binding.dateTextView.text = localDateTime.format(DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm"))


        Glide.with(binding.photoImageView.context)
            .load(args.uri)
            .centerCrop()
            .into(binding.photoImageView)
    }


    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}