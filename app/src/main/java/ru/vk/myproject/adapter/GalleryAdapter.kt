package ru.vk.myproject.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import ru.vk.myproject.databinding.ItemGalleryDateHeaderBinding
import ru.vk.myproject.databinding.ItemGalleryPhotoBinding
import ru.vk.myproject.interfeses.contentsprovider.mediafiles.GalleryItemPhoto


class GalleryAdapter(
    private val onPhotoClick: (GalleryItemPhoto.PhotoItem) -> Unit
) : ListAdapter<GalleryItemPhoto, RecyclerView.ViewHolder>(PhotoDiffCallback()) {

    companion object {
        const val TYPE_HEADER = 0
        const val TYPE_PHOTO = 1
    }

    override fun getItemViewType(position: Int): Int {
        return when (getItem(position)) {
            is GalleryItemPhoto.DateHeader -> TYPE_HEADER
            is GalleryItemPhoto.PhotoItem -> TYPE_PHOTO
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return when (viewType) {
            TYPE_HEADER -> {
                val binding = ItemGalleryDateHeaderBinding.inflate(inflater, parent, false)
                HeaderViewHolder(binding)
            }

            TYPE_PHOTO -> {
                val binding = ItemGalleryPhotoBinding.inflate(inflater, parent, false)
                PhotoViewHolder(binding, onPhotoClick)
            }

            else -> throw IllegalArgumentException("Неизвестный тип элемента: $viewType")
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when (val item = getItem(position)) {
            is GalleryItemPhoto.DateHeader -> (holder as HeaderViewHolder).bind(item)
            is GalleryItemPhoto.PhotoItem -> (holder as PhotoViewHolder).bind(item)
        }
    }

    class HeaderViewHolder(
        private val binding: ItemGalleryDateHeaderBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: GalleryItemPhoto.DateHeader) {
            binding.dateAddedTextView.text = item.dateTitle
        }
    }

    class PhotoViewHolder(
        private val binding: ItemGalleryPhotoBinding,
        private val onClick: (GalleryItemPhoto.PhotoItem) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: GalleryItemPhoto.PhotoItem) {
            Glide.with(binding.photoImageView.context)
                .load(item.uri)
                .centerCrop()
                .into(binding.photoImageView)

            binding.root.setOnClickListener {
                onClick(item)
            }
        }
    }

    class PhotoDiffCallback : DiffUtil.ItemCallback<GalleryItemPhoto>() {
        override fun areItemsTheSame(oldItem: GalleryItemPhoto, newItem: GalleryItemPhoto): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: GalleryItemPhoto, newItem: GalleryItemPhoto): Boolean {
            return oldItem == newItem
        }
    }
}