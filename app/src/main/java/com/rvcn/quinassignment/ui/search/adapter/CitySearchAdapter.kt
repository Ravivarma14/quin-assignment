package com.rvcn.quinassignment.ui.search.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.rvcn.quinassignment.data.model.CityItem
import com.rvcn.quinassignment.databinding.ItemCitySearchBinding

class CitySearchAdapter(
    private val onItemClick: (CityItem) -> Unit
) : ListAdapter<CityItem, CitySearchAdapter.ViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemCitySearchBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class ViewHolder(
        private val binding: ItemCitySearchBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: CityItem) {
            binding.tvCityName.text = item.city
            binding.tvCountry.text = item.country

            binding.root.setOnClickListener {
                onItemClick(item)
            }
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<CityItem>() {
        override fun areItemsTheSame(old: CityItem, new: CityItem) =
            old.id == new.id

        override fun areContentsTheSame(old: CityItem, new: CityItem) =
            old == new
    }
}