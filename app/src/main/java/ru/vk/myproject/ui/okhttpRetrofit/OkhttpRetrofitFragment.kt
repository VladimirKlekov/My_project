package ru.vk.myproject.ui.okhttpRetrofit

import androidx.fragment.app.viewModels
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import ru.vk.myproject.R
import ru.vk.myproject.databinding.FragmentOkhttpRetrofitBinding
import ru.vk.myproject.viewmodel.okhttpRetrofit.OkhttpRetrofitViewModel

@AndroidEntryPoint
class OkhttpRetrofitFragment : Fragment() {
    private var _binding: FragmentOkhttpRetrofitBinding? = null
    private val binding get() = _binding!!

    private val viewModel: OkhttpRetrofitViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentOkhttpRetrofitBinding.inflate(inflater, container, false)

        binding.retrofitLinearLayout.visibility = View.GONE
        viewModel.loadData()

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.testData.collect { data ->
                if (data != null) {
                    binding.nameClientTextView.text = data.nameClient
                    binding.requestTextView.text = data.request
                    binding.headerAuthorizationTextView.text = data.headerAuthorization
                    binding.headerServerTextView.text = data.headerServer
                    binding.responseCodeTextView.text = data.responseCode
                    binding.responseMessageTextView.text = data.responseMessage
                    binding.responseBodyTextView.text = data.responseBody
                    binding.cacheResponseTextView.text = data.cacheResponse
                    binding.networkResponseTextView.text = data.networkResponse
                    binding.cacheHitCountTextView.text = data.cacheHitCount
                    binding.cacheSizeTextView.text = data.cacheSize
                    binding.cacheUrlTextView.text = data.cacheUrl
                }
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.retrofitData.collect { data ->
                binding.retrofitTextView.text = data
            }
        }

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.exitButton.setOnClickListener {
            findNavController().navigate(R.id.action_okhttpRetrofitFragment_to_mainFragment)
        }

        binding.retrofitButton.setOnClickListener {
            binding.idAddressLinearLayout.visibility = View.GONE
            binding.titleListUsersTextView.setText(R.string.retrofit)
            binding.retrofitLinearLayout.visibility = View.VISIBLE
            viewModel.loadDataRetrofit()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}