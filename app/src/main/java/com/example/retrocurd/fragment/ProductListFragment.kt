package com.example.retrocurd.fragment

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.retrocurd.adapter.ProductAdapter
import com.example.retrocurd.R
import com.example.retrocurd.databinding.FragmentProductListBinding
import com.example.retrocurd.viewmodel.ProductListViewModel
import com.example.retrocurd.viewmodel.UiState
import com.google.android.material.snackbar.Snackbar
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class ProductListFragment : Fragment(R.layout.fragment_product_list) {

    private var _binding: FragmentProductListBinding? = null

    private val binding get() = _binding!!

    private val viewModel: ProductListViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentProductListBinding.inflate(inflater, container, false)
        return binding.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


        binding.resView.layoutManager = LinearLayoutManager(requireContext())

        viewLifecycleOwner.lifecycleScope.launch {

            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED){

                viewModel.resultState.collect { state ->
                    when(state){
                        is UiState.Loading -> {
                            binding.progressBar.visibility = View.VISIBLE
                        }
                        is UiState.Success -> {
                            Log.d("API_RETRO",state.data.toString())
                            binding.progressBar.visibility = View.GONE
                            val product = state.data.products

                            binding.resView.adapter = ProductAdapter(product) { selectedProduct ->
                                val bundle = Bundle()
                                bundle.putInt("id", selectedProduct.id)
                                findNavController().navigate(R.id.productDetailFragment,
                                    bundle)
                            }
                        }
                        is UiState.Error -> {
                            binding.progressBar.visibility = View.GONE
                            Snackbar.make(
                                binding.root,
                                state.message,
                                Snackbar.LENGTH_SHORT
                            ).show()
                        }
                    }


                }
            }
        }
        viewModel.getProduct()

        binding.btnAdd.setOnClickListener {
            findNavController().navigate(R.id.addProductFragment)
        }

    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
