package ru.vk.myproject.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.net.toUri
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import coil.load
import coil.transform.CircleCropTransformation
import ru.vk.myproject.R
import ru.vk.myproject.databinding.ItemRvForContactsBinding
import ru.vk.myproject.dto.ContactItem


class ContactsAdapter(private val onItemClick: (String) -> Unit) :
    ListAdapter<ContactItem, ContactsViewHolder>(ContactsDiffCallback()) {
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
    fun bind(contact: ContactItem) {
        binding.apply {
            nameTextView.text = contact.name

            if(contact.photoUri != null){
            binding.avatarImageView.load(contact.photoUri.toUri()) {
                crossfade(true)
                placeholder(R.drawable.ic_contact_24)
                error(R.drawable.ic_contact_24)
                transformations(CircleCropTransformation())
            }}else{
                binding.avatarImageView.setImageResource(R.drawable.ic_contact_24)
                }}

            binding.root.setOnClickListener {
                onItemClick(contact.id)
            }
        }
    }


class ContactsDiffCallback : DiffUtil.ItemCallback<ContactItem>() {
    override fun areItemsTheSame(oldItem: ContactItem, newItem: ContactItem): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(oldItem: ContactItem, newItem: ContactItem): Boolean {
        return oldItem == newItem
    }
}