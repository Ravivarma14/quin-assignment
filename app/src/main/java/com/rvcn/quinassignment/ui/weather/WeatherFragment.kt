package com.rvcn.quinassignment.ui.weather

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import com.rvcn.quinassignment.R
import com.rvcn.quinassignment.databinding.FragmentWeatherBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class WeatherFragment : Fragment(R.layout.fragment_weather) {

    private var _binding: FragmentWeatherBinding? = null
    private val binding get() = _binding!!

    var lat: Double = 0.0
    var lon: Double = 0.0
    var cityName =""

    private val viewModel: WeatherViewModel by viewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentWeatherBinding.bind(view)

        lat = requireArguments().getDouble("lat")
        lon = requireArguments().getDouble("lon")
        cityName = requireArguments().getString("cityName").orEmpty()

        binding.tvCityName.text = cityName

        observeUiState()
        viewModel.loadWeather(lat, lon)
        setupListeners()

        viewModel.checkIfCitySaved(lat, lon)

        observeSaveState(cityName, lat, lon)
    }

    private fun observeSaveState(
        cityName: String,
        lat: Double,
        lon: Double
    ) {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.isSaved.collect { saved ->
                updateSaveButton(saved)

                binding.saveBtn.setOnClickListener {
                    if (!saved) {
                        viewModel.saveCity(cityName, lat, lon)
                        Toast.makeText(
                            requireContext(),
                            "City saved",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }
            }
        }
    }

    private fun updateSaveButton(isSaved: Boolean) {
        if (isSaved) {
            binding.saveBtn.apply {
                text = "Saved"
                isEnabled = false
                setCompoundDrawablesWithIntrinsicBounds(
                    R.drawable.ic_save,
                    0,
                    0,
                    0
                )
            }
        } else {
            binding.saveBtn.apply {
                text = "Save"
                isEnabled = true
                setCompoundDrawablesWithIntrinsicBounds(
                    R.drawable.save_outline,
                    0,
                    0,
                    0
                )
            }
        }
    }

    private fun setupListeners(){
        binding.saveBtn.setOnClickListener {
            viewModel.saveCity(
                cityName = cityName,
                lat = lat,
                lon = lon
            )
            Toast.makeText(requireContext(), "City saved", Toast.LENGTH_SHORT).show()
            binding.saveBtn.text= "saved"
        }
    }

    private fun observeUiState() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.uiState.collect { state ->
                when (state) {
                    is WeatherUiState.Loading -> {
                        binding.progressBar.visibility = View.VISIBLE
                    }
                    is WeatherUiState.Success -> {
                        binding.progressBar.visibility = View.GONE
                        val weather = state.data

                        binding.tvCityName.text = weather.name
                        binding.tvTemperature.text = "${weather.main.temp.toInt()}°C"
                        binding.tvCondition.text = weather.weather.firstOrNull()?.main.orEmpty()
                        binding.tvFeelsLike.text =
                            "Feels like ${weather.main.feels_like.toInt()}°"
                        binding.tvHumidity.text =
                            "Humidity ${weather.main.humidity}%"
                    }
                    is WeatherUiState.Error -> {
                        binding.progressBar.visibility = View.GONE
                        Toast.makeText(
                            requireContext(),
                            state.message,
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}