package com.rvcn.quinassignment.ui.home

import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.rvcn.quinassignment.data.room.entities.SearchHistoryEntity
import com.rvcn.quinassignment.databinding.ItemRecentSearchBinding

class RecentSearchAdapter(
    private val onItemClick: (SearchHistoryEntity) -> Unit
) : ListAdapter<SearchHistoryEntity, RecentSearchAdapter.ViewHolder>(
    DiffCallback()
) {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding =
            ItemRecentSearchBinding.inflate(inflater, parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
        holder.bind(getItem(position))
    }

    inner class ViewHolder(
        private val binding: ItemRecentSearchBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: SearchHistoryEntity) {
            Log.d("TAG", "bind: item: ${item.cityName}")
            binding.tvQuery.text = item.cityName

            binding.root.setOnClickListener {
                onItemClick(item)
            }
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<SearchHistoryEntity>() {

        override fun areItemsTheSame(
            oldItem: SearchHistoryEntity,
            newItem: SearchHistoryEntity
        ): Boolean = oldItem.id == newItem.id

        override fun areContentsTheSame(
            oldItem: SearchHistoryEntity,
            newItem: SearchHistoryEntity
        ): Boolean = oldItem == newItem
    }
}