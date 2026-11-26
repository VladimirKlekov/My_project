package ru.vk.myproject.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import ru.vk.myproject.databinding.ItemRvForUsersKtorBinding
import ru.vk.myproject.dto.UserKtor

class UsersKtorAdapter(private val deleteUserOnClick: (Int) -> Unit) :
    ListAdapter<UserKtor, UserKtorHolder>(UserKtorDiffCallback()) {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): UserKtorHolder {
        val binding =
            ItemRvForUsersKtorBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return UserKtorHolder(
            binding = binding,
            deleteUserOnClick = deleteUserOnClick
        )
    }

    override fun onBindViewHolder(
        holder: UserKtorHolder,
        position: Int
    ) {
        val user = getItem(position)
        holder.bind(user)
    }
}

class UserKtorHolder(
    private val binding: ItemRvForUsersKtorBinding,
    private val deleteUserOnClick: (Int) -> Unit
) : RecyclerView.ViewHolder(binding.root) {
    fun bind(user: UserKtor) {
        binding.idTextView.text = user.id.toString()
        binding.loginTextView.text = user.login
        binding.passwordTextView.text = user.password
        binding.tokenTextView.text = user.token
        binding.root.setOnClickListener {
            deleteUserOnClick(user.id)

        }
    }
}

class UserKtorDiffCallback : DiffUtil.ItemCallback<UserKtor>() {
    override fun areItemsTheSame(oldItem: UserKtor, newItem: UserKtor): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(oldItem: UserKtor, newItem: UserKtor): Boolean {
        return oldItem == newItem
    }
}