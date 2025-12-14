package com.rvcn.quinassignment.ui.savedcities

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.rvcn.quinassignment.R
import com.rvcn.quinassignment.databinding.FragmentSavedCitiesBinding
import com.rvcn.quinassignment.databinding.FragmentWeatherBinding
import com.rvcn.quinassignment.ui.savedcities.adapter.SavedCityAdapter
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class SavedCitiesFragment : Fragment(R.layout.fragment_saved_cities) {


    private var _binding: FragmentSavedCitiesBinding? = null
    private val binding get() = _binding!!

    private val viewModel: SavedCitiesViewModel by viewModels()
    private lateinit var adapter: SavedCityAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        _binding = FragmentSavedCitiesBinding.bind(view)

        adapter = SavedCityAdapter { city ->
            val bundle = Bundle().apply {
                putDouble("lat", city.lat)
                putDouble("lon", city.lon)
                putString("cityName", city.name)
            }
            findNavController().navigate(R.id.weatherFragment, bundle)
        }

        binding.rvSavedCities.layoutManager = LinearLayoutManager(requireContext())
        binding.rvSavedCities.adapter = adapter

        lifecycleScope.launch {
            viewModel.savedCities.collect { list ->

                if (list.isEmpty()) {
                    binding.tvEmptySaved.visibility = View.VISIBLE
                    binding.rvSavedCities.visibility = View.GONE
                } else {
                    binding.tvEmptySaved.visibility = View.GONE
                    binding.rvSavedCities.visibility = View.VISIBLE
                    adapter.submitList(list)
                }
            }
        }
    }
}