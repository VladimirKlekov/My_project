package ru.vk.myproject.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import coil.load
import coil.transform.CircleCropTransformation
import contacts.core.entities.Contact
import ru.vk.myproject.R
import ru.vk.myproject.databinding.ItemRvForContactsBinding


class ContactsAdapter(private val onItemClick: (String) -> Unit) :
    ListAdapter<Contact, ContactsViewHolder>(ContactsDiffCallback()) {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ContactsViewHolder {
        val binding =
            ItemRvForContactsBinding.inflate(
                LayoutInflater.from(parent.context),
                parent, false
            )
        return ContactsViewHolder(
            binding = binding,
            onItemClick = onItemClick
        )
    }

    override fun onBindViewHolder(holder: ContactsViewHolder, position: Int) {
        val contact = getItem(position)
        holder.bind(contact)
    }
}

class ContactsViewHolder(
    private val binding: ItemRvForContactsBinding,
    private val onItemClick: (String) -> Unit
) : RecyclerView.ViewHolder(binding.root) {
    fun bind(contact: Contact) {
        binding.apply {
            nameTextView.text = contact.displayNamePrimary

            if (contact.photoUri != null) {
                binding.avatarImageView.load(contact.photoUri) {
                    crossfade(true)
                    placeholder(R.drawable.ic_contact_24)
                    error(R.drawable.ic_contact_24)
                    transformations(CircleCropTransformation())
                }
            } else {
                binding.avatarImageView.setImageResource(R.drawable.ic_contact_24)
            }
        }

        binding.root.setOnClickListener {
            if(contact.lookupKey != null){
            onItemClick(contact.lookupKey!!)
        }}
    }
}


class ContactsDiffCallback : DiffUtil.ItemCallback<Contact>() {
    override fun areItemsTheSame(oldItem: Contact, newItem: Contact): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(oldItem: Contact, newItem: Contact): Boolean {
        return oldItem == newItem
    }
}