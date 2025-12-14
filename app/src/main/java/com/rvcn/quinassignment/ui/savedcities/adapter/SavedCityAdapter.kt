package com.rvcn.quinassignment.ui.savedcities.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.rvcn.quinassignment.data.room.entities.SavedCityEntity
import com.rvcn.quinassignment.databinding.ItemSavedCityBinding

class SavedCityAdapter(
    private val onItemClick: (SavedCityEntity) -> Unit
) : ListAdapter<SavedCityEntity, SavedCityAdapter.ViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = ItemSavedCityBinding.inflate(inflater, parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
        holder.bind(getItem(position))
    }

    inner class ViewHolder(
        private val binding: ItemSavedCityBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(city: SavedCityEntity) {
            binding.tvCityName.text = city.name

            binding.root.setOnClickListener {
                onItemClick(city)
            }
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<SavedCityEntity>() {

        override fun areItemsTheSame(
            oldItem: SavedCityEntity,
            newItem: SavedCityEntity
        ): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(
            oldItem: SavedCityEntity,
            newItem: SavedCityEntity
        ): Boolean {
            return oldItem == newItem
        }
    }
}