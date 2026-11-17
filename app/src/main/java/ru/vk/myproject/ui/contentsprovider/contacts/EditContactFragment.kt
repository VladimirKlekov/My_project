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
import androidx.navigation.fragment.navArgs
import coil.load
import coil.transform.CircleCropTransformation
import contacts.core.util.nameList
import contacts.core.util.phoneList
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import ru.vk.myproject.R
import ru.vk.myproject.databinding.FragmentEditContactBinding
import ru.vk.myproject.viewmodel.contentsprovider.contacts.EditContactViewModel

@AndroidEntryPoint
class EditContactFragment : Fragment() {
    private var _binding: FragmentEditContactBinding? = null
    private val binding get() = _binding!!

    private val viewModel: EditContactViewModel by viewModels()
    private val args: EditContactFragmentArgs by navArgs()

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
        _binding = FragmentEditContactBinding.inflate(inflater, container, false)
        insertDataForEdit()

        viewModel.messageContactChanged.observe(viewLifecycleOwner) {
            if (it == true)
                Toast.makeText(requireContext(), R.string.contact_changed, Toast.LENGTH_SHORT)
                    .show()
        }

        return binding.root
    }

    @SuppressLint("IntentReset")
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.exitButton.setOnClickListener {
            findNavController().navigate(
                EditContactFragmentDirections.actionEditContactFragmentToContactFragment(args.contactId)
            )
        }

        binding.editPhotoButton.setOnClickListener {
            val intent =
                Intent(Intent.ACTION_PICK, MediaStore.Images.Media.INTERNAL_CONTENT_URI)
            intent.type = "image/*" // Лучше явно указать тип
            changeImage.launch(intent)

        }
        binding.saveButton.setOnClickListener {
            viewLifecycleOwner.lifecycleScope.launch {
                val contact = viewModel.getContact(args.contactId)
                if (contact != null) {
                    val contactIdFr = contact.id
                    val newGivenName = binding.givenNameEditText.text.toString()
                    val newFamilyName = binding.familyNameEditTextView.text.toString()
                    val newPhone = binding.phoneTextView.text.toString()
                    val drawable = binding.avatarImageView.drawable
                    if (drawable != null) {
                        val newPhoto = (drawable as? BitmapDrawable)?.bitmap ?: drawable.toBitmap()

                        viewModel.updateContact(
                            contactId = contactIdFr,
                            giveName = newGivenName,
                            familyName = newFamilyName,
                            phone = newPhone,
                            photo = newPhoto
                        )

                        findNavController().navigate(
                            EditContactFragmentDirections.actionEditContactFragmentToContactFragment(
                                args.contactId
                            )
                        )
                    }
                }
            }
        }

    }


    private fun insertDataForEdit() {
        viewLifecycleOwner.lifecycleScope.launch {
            val contact = viewModel.getContact(args.contactId)
            if (contact?.photoUri != null)
                binding.avatarImageView.load(contact.photoUri) {
                    crossfade(true)
                    placeholder(R.drawable.ic_contact_24)
                    error(R.drawable.ic_contact_24)
                    transformations(CircleCropTransformation())
                } else {
                binding.avatarImageView.setImageResource(R.drawable.ic_contact_24)
            }

            contact?.nameList()?.map { binding.givenNameEditText.setText(it.givenName) }
            contact?.nameList()?.map { binding.familyNameEditTextView.setText(it.familyName) }
            contact?.phoneList()?.forEach {
                if (it.number == null) {
                    binding.phoneTextView.setText(it.normalizedNumber)
                } else {
                    binding.phoneTextView.setText(it.number)
                }

            }

        }
    }


    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}