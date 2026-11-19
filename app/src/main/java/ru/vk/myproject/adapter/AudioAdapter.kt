package ru.vk.myproject.adapter

import android.net.Uri
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import ru.vk.myproject.databinding.ItemAudioBinding
import ru.vk.myproject.dto.AudioFile

class AudioAdapter(private val onAudioClick: (Uri) -> Unit) :
    ListAdapter<AudioFile, AudioViewHolder>(AudioDiffCallback()) {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): AudioViewHolder {
        val binding =
            ItemAudioBinding.inflate(
                LayoutInflater.from(parent.context),
                parent, false
            )
        return AudioViewHolder(
            binding = binding,
            onAudioClick = onAudioClick
        )
    }

    override fun onBindViewHolder(
        holder: AudioViewHolder,
        position: Int
    ) {
        val audio = getItem(position)
        holder.bind(audio)
    }
}

class AudioViewHolder(
    private val binding: ItemAudioBinding,
    private val onAudioClick: (Uri) -> Unit
) : RecyclerView.ViewHolder(binding.root) {
    fun bind(audio: AudioFile) {
        binding.apply {
            nameAudioTextView.text = audio.title
            durationTextView.text = audio.duration.toString()
            root.setOnClickListener {
                onAudioClick(audio.uri)
            }
        }
    }
}

class AudioDiffCallback : DiffUtil.ItemCallback<AudioFile>() {
    override fun areItemsTheSame(oldItem: AudioFile, newItem: AudioFile): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(oldItem: AudioFile, newItem: AudioFile): Boolean {
        return oldItem == newItem
    }
}
