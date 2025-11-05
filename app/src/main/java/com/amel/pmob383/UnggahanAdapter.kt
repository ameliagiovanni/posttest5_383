package com.amel.pmob383

import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.PopupMenu
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class UnggahanAdapter(
    private val onEdit: (Unggahan) -> Unit,
    private val onDelete: (Unggahan) -> Unit
) : ListAdapter<Unggahan, UnggahanAdapter.UnggahanViewHolder>(UNGGAHAN_COMPARATOR) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UnggahanViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_unggahan, parent, false)
        return UnggahanViewHolder(view)
    }

    override fun onBindViewHolder(holder: UnggahanViewHolder, position: Int) {
        val unggahan = getItem(position)
        holder.bind(unggahan, onEdit, onDelete)
    }

    class UnggahanViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val tvUsername: TextView = view.findViewById(R.id.tv_username)
        private val tvCaption: TextView = view.findViewById(R.id.tv_caption)
        private val ivPostImage: ImageView = view.findViewById(R.id.iv_post_image)
        private val ivMore: ImageView = view.findViewById(R.id.iv_more)

        fun bind(unggahan: Unggahan, onEdit: (Unggahan) -> Unit, onDelete: (Unggahan) -> Unit) {
            tvUsername.text = unggahan.username
            tvCaption.text = unggahan.caption

            val imageUri = Uri.parse(unggahan.imageUri)
            Glide.with(itemView.context)
                .load(imageUri)
                .into(ivPostImage)

            ivMore.setOnClickListener {
                showPopupMenu(it, unggahan, onEdit, onDelete)
            }
        }

        private fun showPopupMenu(
            view: View,
            unggahan: Unggahan,
            onEdit: (Unggahan) -> Unit,
            onDelete: (Unggahan) -> Unit
        ) {
            val popup = PopupMenu(view.context, view)
            popup.menuInflater.inflate(R.menu.unggah_menu, popup.menu)
            popup.setOnMenuItemClickListener {
                when (it.itemId) {
                    R.id.menu_edit -> {
                        onEdit(unggahan)
                        true
                    }
                    R.id.menu_delete -> {
                        onDelete(unggahan)
                        true
                    }
                    else -> false
                }
            }
            popup.show()
        }
    }

    fun setData(data: List<Unggahan>) {
        submitList(data)
    }

    companion object {
        private val UNGGAHAN_COMPARATOR = object : DiffUtil.ItemCallback<Unggahan>() {
            override fun areItemsTheSame(oldItem: Unggahan, newItem: Unggahan): Boolean {
                return oldItem.id == newItem.id
            }

            override fun areContentsTheSame(oldItem: Unggahan, newItem: Unggahan): Boolean {
                return oldItem == newItem
            }
        }
    }
}