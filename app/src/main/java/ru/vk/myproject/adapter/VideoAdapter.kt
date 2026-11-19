package ru.vk.myproject.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import ru.vk.myproject.databinding.ItemGalleryDateHeaderBinding
import ru.vk.myproject.databinding.ItemVideoBinding
import ru.vk.myproject.interfeses.contentsprovider.mediafiles.GalleryItemVideo

class VideoAdapter(
    private val onVideoClick: (GalleryItemVideo.VideoItem) -> Unit
) :
    ListAdapter<GalleryItemVideo, RecyclerView.ViewHolder>(VideoDiffCallback()) {

    companion object {
        const val TYPE_HEADER_FOR_VIDEO = 0
        const val TYPE_VIDEO = 1
    }

    override fun getItemViewType(position: Int): Int {
        return when (getItem(position)) {
            is GalleryItemVideo.DateHeader -> TYPE_HEADER_FOR_VIDEO
            is GalleryItemVideo.VideoItem -> TYPE_VIDEO
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return when (viewType) {
            TYPE_HEADER_FOR_VIDEO -> {
                val binding = ItemGalleryDateHeaderBinding.inflate(inflater, parent, false)
                VideoHeaderViewHolder(binding)
            }

            TYPE_VIDEO -> {
                val binding = ItemVideoBinding.inflate(inflater, parent, false)
                VideoViewHolder(binding, onVideoClick)
            }

            else -> throw IllegalArgumentException("Неизвестный тип элемента: $viewType")
        }
    }

    override fun onBindViewHolder(
        holder: RecyclerView.ViewHolder,
        position: Int
    ) {
        when (val item = getItem(position)) {
            is GalleryItemVideo.DateHeader -> (holder as VideoHeaderViewHolder).bind(item)
            is GalleryItemVideo.VideoItem -> (holder as VideoViewHolder).bind(item)
        }
    }


    class VideoHeaderViewHolder(
        private val binding: ItemGalleryDateHeaderBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: GalleryItemVideo.DateHeader) {
            binding.dateAddedTextView.text = item.dateTitle
        }
    }

    class VideoViewHolder(
        private val binding: ItemVideoBinding,
        private val onVideoClick: (GalleryItemVideo.VideoItem) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: GalleryItemVideo.VideoItem) {

            Glide.with(binding.videoImageView.context)
                .load(item.uri)
                .centerCrop()
                .into(binding.videoImageView)

            binding.root.setOnClickListener {
                onVideoClick(item)
            }
        }
    }

}

class VideoDiffCallback : DiffUtil.ItemCallback<GalleryItemVideo>() {
    override fun areItemsTheSame(oldItem: GalleryItemVideo, newItem: GalleryItemVideo): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(oldItem: GalleryItemVideo, newItem: GalleryItemVideo): Boolean {
        return oldItem == newItem
    }
}