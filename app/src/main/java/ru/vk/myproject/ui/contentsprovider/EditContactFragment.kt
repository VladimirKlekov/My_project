package ru.vk.myproject.ui.contentsprovider

import android.app.Activity
import android.content.Intent
import android.net.Uri
import androidx.fragment.app.viewModels
import android.os.Bundle
import android.provider.MediaStore
import android.text.Editable
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.net.toUri
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import coil.load
import coil.transform.CircleCropTransformation
import dagger.hilt.android.AndroidEntryPoint
import ru.vk.myproject.R
import ru.vk.myproject.databinding.FragmentEditContactBinding
import ru.vk.myproject.viewmodel.EditContactViewModel
import kotlin.getValue

@AndroidEntryPoint
class EditContactFragment : Fragment() {
    private var _binding: FragmentEditContactBinding? = null
    private val binding get() = _binding!!

    private val viewModel: EditContactViewModel by viewModels()
    private val args: EditContactFragmentArgs by navArgs()
    private var selectedImageUri: Uri? = null

    private val changeImage = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val data = result.data
            val imgUri = data?.data
            imgUri?.let {
                binding.avatarImageView.setImageURI(it)
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentEditContactBinding.inflate(inflater, container, false)
        insertDataForEdit()



        // Регистрируем контрактер для выбора фото из галереи

        return binding.root
    }

        override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
            super.onViewCreated(view, savedInstanceState)

            binding.exitButton.setOnClickListener {
                findNavController().navigate(R.id.action_editContactFragment_to_contactFragment)
            }

            binding.editPhotoButton.setOnClickListener {
                val intent =
                    Intent(Intent.ACTION_PICK, MediaStore.Images.Media.INTERNAL_CONTENT_URI)
                intent.type = "image/*" // Лучше явно указать тип
                changeImage.launch(intent)

            }
            binding.saveButton.setOnClickListener {}


        }



        private fun insertDataForEdit() {
            if (args.contactPhotoUri != null) {
                binding.avatarImageView.load(args.contactPhotoUri!!.toUri()) {
                    crossfade(true)
                    placeholder(R.drawable.ic_contact_24)
                    error(R.drawable.ic_contact_24)
                    transformations(CircleCropTransformation())
                }
            } else {
                binding.avatarImageView.setImageResource(R.drawable.ic_contact_24)
            }
            if (args.contactName != null) binding.nameTextView.setText(args.contactName)
            if (args.contactPhone != null) binding.phoneTextView.setText(args.contactPhone)
            if (args.contactEmail != null) binding.emailTextView.setText(args.contactEmail)
        }

        override fun onDestroy() {
            super.onDestroy()
            _binding = null
        }
    }