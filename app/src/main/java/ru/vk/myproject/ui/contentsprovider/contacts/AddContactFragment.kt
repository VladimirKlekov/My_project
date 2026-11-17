package ru.vk.myproject.ui.contentsprovider.contacts

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Intent
import android.graphics.drawable.BitmapDrawable
import android.os.Bundle
import android.provider.MediaStore
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.graphics.drawable.toBitmap
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import ru.vk.myproject.R
import ru.vk.myproject.databinding.FragmentAddContactBinding
import ru.vk.myproject.viewmodel.contentsprovider.contacts.AddContactViewModel

@AndroidEntryPoint
class AddContactFragment : Fragment() {
    private var _binding: FragmentAddContactBinding? = null
    private val binding get() = _binding!!

    private val viewModel: AddContactViewModel by viewModels()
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

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAddContactBinding.inflate(inflater, container, false)

        return binding.root
    }

    @SuppressLint("IntentReset")
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.exitButton.setOnClickListener {
            findNavController().navigate(R.id.action_addContactFragment_to_contactsFragment)
        }

        binding.editPhotoButton.setOnClickListener {
            val intent =
                Intent(Intent.ACTION_PICK, MediaStore.Images.Media.INTERNAL_CONTENT_URI)
            intent.type = "image/*"
            changeImage.launch(intent)

        }

        binding.saveButton.setOnClickListener {
            viewLifecycleOwner.lifecycleScope.launch {
                if (
                    binding.givenNameEditText.text.isNotEmpty() &&
                    binding.familyNameEditTextView.text.isNotEmpty() &&
                    binding.phoneTextView.text.isNotEmpty() &&
                    binding.avatarImageView.drawable != null
                ) {
                    val newGivenName = binding.givenNameEditText.text.toString()
                    val newFamilyName = binding.familyNameEditTextView.text.toString()
                    val newPhone = binding.phoneTextView.text.toString()
                    val drawable = binding.avatarImageView.drawable
                    val newPhoto = (drawable as? BitmapDrawable)?.bitmap ?: drawable.toBitmap()

                    if (viewModel.addContact(
                            givenName = newGivenName,
                            familyName = newFamilyName,
                            phone = newPhone,
                            photo = newPhoto
                        )
                    ) {
                        Toast.makeText(requireContext(), R.string.contact_added, Toast.LENGTH_SHORT)
                            .show()
                        findNavController().navigate(R.id.action_addContactFragment_to_contactsFragment)
                    } else {
                        Toast.makeText(
                            requireContext(),
                            R.string.error_adding_contact,
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                } else {
                    Toast.makeText(requireContext(), R.string.fill_all_fields, Toast.LENGTH_SHORT)
                        .show()
                }

            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}