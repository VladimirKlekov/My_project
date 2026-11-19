package ru.vk.myproject.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import android.text.format.Formatter
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import ru.vk.myproject.R
import ru.vk.myproject.databinding.ItemDowndloadFileBinding
import ru.vk.myproject.dto.DownloadItem

class DownloadFileAdapter(private val onFileClick: (DownloadItem) -> Unit) :
    ListAdapter<DownloadItem, DownloadViewHolder>(DownloadFileDiffCallback()) {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): DownloadViewHolder {

        val binding =
            ItemDowndloadFileBinding.inflate(
                LayoutInflater.from(parent.context),
                parent, false
            )
        return DownloadViewHolder(
            binding = binding,
            onFileClick = onFileClick
        )
    }

    override fun onBindViewHolder(
        holder: DownloadViewHolder,
        position: Int
    ) {
        val file = getItem(position)
        holder.bind(file)
    }
}

class DownloadViewHolder(
    private val binding: ItemDowndloadFileBinding,
    private val onFileClick: (DownloadItem) -> Unit
) : RecyclerView.ViewHolder(binding.root) {
    fun bind(item: DownloadItem) {
        binding.apply {
            nameFileTextView.text = item.name

            val context = itemView.context
            sizeTextView.text = if (item.size > 0) {
                Formatter.formatFileSize(context, item.size)
            } else {
                "Размер неизвестен"
            }
            mimeTypeTextView.text = item.mimeType
            root.setOnClickListener {
                onFileClick(item)
            }
        }

        if (item.mimeType != null) {
            val iconRes = getIconForMimeType(item.mimeType)
            if (item.mimeType.startsWith("image/") || item.mimeType.startsWith("video/")) {
                Glide.with(itemView.context)
                    .load(item.uri) // Ваш contentUri из DownloadItem
                    .placeholder(iconRes)
                    .error(iconRes)
                    .centerCrop()
                    .into(binding.avatarImageView)
            } else {
                Glide.with(itemView.context).clear(binding.avatarImageView)
                binding.avatarImageView.setImageResource(iconRes)
            }
        }
    }

    private fun getIconForMimeType(mimeType: String): Int {
        return when {
            mimeType.startsWith("image/") -> R.drawable.ic_image_24
            mimeType.startsWith("video/") -> R.drawable.ic_video_24
            mimeType.startsWith("audio/") -> R.drawable.ic_audio_24
            mimeType == "application/pdf" -> R.drawable.ic_pdf_24
            mimeType.contains("zip") || mimeType.contains("rar") || mimeType.contains("tar") -> R.drawable.ic_archive_24
            mimeType.startsWith("text/") || mimeType.contains("word") || mimeType.contains("document") -> R.drawable.ic_doc_24
            else -> R.drawable.ic_unknown_file_24
        }
    }

}

class DownloadFileDiffCallback : DiffUtil.ItemCallback<DownloadItem>() {
    override fun areItemsTheSame(oldItem: DownloadItem, newItem: DownloadItem): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(oldItem: DownloadItem, newItem: DownloadItem): Boolean {
        return oldItem == newItem
    }
}