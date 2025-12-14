package com.rvcn.quinassignment.ui.search

import android.os.Bundle
import android.util.Log
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.rvcn.quinassignment.R
import com.rvcn.quinassignment.databinding.FragmentSearchBinding
import com.rvcn.quinassignment.ui.search.adapter.CitySearchAdapter
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class SearchFragment : Fragment(R.layout.fragment_search) {

    private var _binding: FragmentSearchBinding? = null
    private val binding get() = _binding!!

    private val viewModel: SearchViewModel by viewModels()
    private lateinit var adapter: CitySearchAdapter

    var query= ""

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentSearchBinding.bind(view)

        query = arguments?.getString("cityName") ?: return
        Log.d("TAG", "onViewCreated: query: $query")

        setupRecyclerView()
        observeCities()

        viewModel.searchCities(query)
    }

    private fun setupRecyclerView() {
        adapter = CitySearchAdapter { city ->
            viewModel.saveSearchResult(
                query = query,
                city = city
            )

            val bundle = Bundle().apply {
                putDouble("lat", city.latitude)
                putDouble("lon", city.longitude)
                putString("cityName", city.city)
            }

            findNavController().navigate(
                R.id.weatherFragment,
                bundle
            )

        }


        binding.rvCityResults.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = this@SearchFragment.adapter
        }

        binding.btnRetry.setOnClickListener {
            viewModel.searchCities(query = query)
        }
    }

    private fun observeCities() {

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.uiState.collect { state ->
                when (state) {
                    is UiState.Loading -> showLoading()
                    is UiState.Success -> {
                        showContent()
                        adapter.submitList(state.data)
                    }
                    is UiState.Error -> showError(state.message)
                    else -> Unit
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    private fun showLoading() {
        binding.progressBar.visibility = View.VISIBLE
        binding.rvCityResults.visibility = View.GONE
        binding.errorContainer.visibility = View.GONE
    }

    private fun showContent() {
        binding.progressBar.visibility = View.GONE
        binding.rvCityResults.visibility = View.VISIBLE
        binding.errorContainer.visibility = View.GONE
    }

    private fun showError(message: String) {
        binding.progressBar.visibility = View.GONE
        binding.rvCityResults.visibility = View.GONE
        binding.errorContainer.visibility = View.VISIBLE
        binding.tvError.text = message
    }
}