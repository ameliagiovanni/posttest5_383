package com.amel.pmob383

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class StatusAdapter(private val statusList: List<Status>) :
    RecyclerView.Adapter<StatusAdapter.StatusViewHolder>() {

    class StatusViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val statusProfile: ImageView = view.findViewById(R.id.iv_status_profile)
        val statusName: TextView = view.findViewById(R.id.tv_status_name)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StatusViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_status, parent, false)
        return StatusViewHolder(view)
    }

    override fun onBindViewHolder(holder: StatusViewHolder, position: Int) {
        val status = statusList[position]
        holder.statusName.text = status.name
        Glide.with(holder.itemView.context)
            .load(status.imageResId)
            .circleCrop()
            .into(holder.statusProfile)
    }

    override fun getItemCount() = statusList.size
}