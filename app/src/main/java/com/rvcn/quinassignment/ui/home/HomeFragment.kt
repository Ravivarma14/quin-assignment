package com.rvcn.quinassignment.ui.home

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.EditorInfo
import android.widget.Toast
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.rvcn.quinassignment.R
import com.rvcn.quinassignment.databinding.FragmentHomeBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private val viewModel: HomeViewModel by viewModels()

    private lateinit var recentSearchAdapter: RecentSearchAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        setupSearchClick()
        observeRecentSearches()
        observeSearchResult()
        observeErrors()
        setupSavedCities()
    }

    private fun setupSavedCities(){
        binding.fabSavedCities.setOnClickListener {
            findNavController().navigate(R.id.savedCitiesFragment)
        }
    }

    private fun setupRecyclerView() {
        binding.rvRecentSearches.apply {
            layoutManager = LinearLayoutManager(requireContext())
            setHasFixedSize(true)
        }

        recentSearchAdapter = RecentSearchAdapter { search ->
            navigateToSearchResults(
                cityName = search.cityName
            )
        }

        binding.rvRecentSearches.adapter = recentSearchAdapter

    }

    private fun setupSearchClick() {

        binding.etSearch.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                val query = binding.etSearch.text.toString().trim()
                if (query.isNotEmpty()) {
                    viewModel.onSearchSubmitted(query)
                }
                else {
                    Toast.makeText(
                        requireContext(),
                        "Please enter a city name",
                        Toast.LENGTH_SHORT
                    ).show()
                }
                true
            } else {
                false
            }
        }
    }

    /* -----------------------------
       OBSERVERS
     ----------------------------- */

    private fun observeRecentSearches() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.recentSearches.collect { list ->

                if (list.isEmpty()) {
                    binding.tvRecent.visibility = View.GONE
                    binding.rvRecentSearches.visibility = View.GONE
                } else {
                    binding.tvRecent.visibility = View.VISIBLE
                    binding.rvRecentSearches.visibility = View.VISIBLE
                    recentSearchAdapter.submitList(list)
                }
            }
        }
    }

    private fun observeSearchResult() {
        viewModel.searchResult.observe(viewLifecycleOwner) { city ->
            if(city!=null) {

                Log.d("TAG", "observeSearchResult: city: " + city)

                navigateToSearchResults(
                    cityName = binding.etSearch.text.toString()
                )

                binding.etSearch.text?.clear()
                viewModel.clearSearchResult()
            }
        }
    }

    private fun observeErrors() {
        viewModel.error.observe(viewLifecycleOwner) { message ->
            Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
        }
    }

    /* -----------------------------
       NAVIGATION
     ----------------------------- */

    private fun navigateToSearchResults(
        cityName: String
    ) {
        val direction =
            HomeFragmentDirections.actionHomeToSearchResults(
                cityName = cityName
            )
        findNavController().navigate(direction)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}