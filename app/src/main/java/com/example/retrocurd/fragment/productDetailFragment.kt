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
import com.example.retrocurd.R
import com.example.retrocurd.databinding.FragmentProductDetailBinding
import com.example.retrocurd.model.UpdateProductRequest
import com.example.retrocurd.viewmodel.ProductDetailViewModel
import com.example.retrocurd.viewmodel.UiStateDetail
import com.google.android.material.snackbar.Snackbar
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class productDetailFragment : Fragment() {
    private var _binding: FragmentProductDetailBinding? =null
    private val binding get() = _binding!!
    private val viewModel: ProductDetailViewModel by viewModels()
    private var productId = -1



    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        _binding = FragmentProductDetailBinding.inflate(inflater,container,false)

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        productId = arguments?.getInt("id") ?: -1

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED){
                viewModel.productState.collect { stateDetail ->
                    when(stateDetail){
                        is UiStateDetail.Loading ->{
                            binding.progressBar.visibility = View.VISIBLE
                        }
                        is UiStateDetail.Success -> {
                            binding.progressBar.visibility = View.GONE
                            val product = stateDetail.data
                            binding.etTitle.setText(product.title)
                            binding.etDescription.setText( product.description)
                            binding.etPrice.setText( product.price.toString())
                            binding.etCategory.setText(product.category)
                        }
                        is UiStateDetail.Error -> {
                            binding.progressBar.visibility = View.GONE
                            Snackbar.make(binding.root, stateDetail.message, Snackbar.LENGTH_LONG).show()
                        }
                        is UiStateDetail.Idle -> {
                            binding.progressBar.visibility = View.GONE
                        }
                    }
                }
            }
        }


        binding.move.setOnClickListener {
            findNavController().navigate(R.id.webFragment)
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED){
                viewModel.updateState.collect { state ->
                    when (state) {
                        is UiStateDetail.Loading -> {
                            binding.progressBar.visibility = View.VISIBLE
                        }
                        is UiStateDetail.Success -> {
                            binding.progressBar.visibility = View.GONE
                            Snackbar.make(binding.root, "Product updated successfully", Snackbar.LENGTH_SHORT).show()
                            Log.d("PUT_RESPONSE", state.data.toString())
                        }
                        is UiStateDetail.Error -> {
                            binding.progressBar.visibility = View.GONE
                            Snackbar.make(binding.root, state.message, Snackbar.LENGTH_LONG).show()
                        }
                        is UiStateDetail.Idle -> {
                            binding.progressBar.visibility = View.GONE
                        }
                    }
                }
            }
        }


        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED){
                viewModel.deleteState.collect { uiStateDetail->
                    when(uiStateDetail){
                        is UiStateDetail.Loading->{
                            binding.progressBar.visibility = View.VISIBLE
                        }

                        is UiStateDetail.Success->{
                            binding.progressBar.visibility = View.GONE
                            Snackbar.make(binding.root,  "Product deleted successfully", Snackbar.LENGTH_SHORT).show()
                            findNavController().popBackStack()
                            Log.d("DELETE_RESPONSE", uiStateDetail.data.toString())
                        }

                        is UiStateDetail.Error->{
                            binding.progressBar.visibility = View.GONE
                            Snackbar.make(binding.root, uiStateDetail.message, Snackbar.LENGTH_LONG).show()
                        }
                        is UiStateDetail.Idle -> {
                            binding.progressBar.visibility = View.GONE
                        }                    }

                }
            }
        }

        if (productId != -1) {
            viewModel.getProductById(productId)
        }

        binding.btnUpdate.setOnClickListener {
            btnUpdate()
        }

        binding.btnDelete.setOnClickListener {
            if (productId != -1) {
                viewModel.deleteProduct(productId)
            }
        }


    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
    private fun btnUpdate(){
        val title = binding.etTitle.text.toString()
        val description = binding.etDescription.text.toString()
        val category = binding.etCategory.text.toString()
        val price = binding.etPrice.text.toString().toDoubleOrNull() ?: 0.0

        if (title.isBlank()) {
            binding.etTitle.error = "Title is required"
            return
        }
        if (description.isBlank()) {
            binding.etDescription.error = "Description is required"
            return
        }
        if (category.isBlank()) {
            binding.etCategory.error = "Category is required"
            return
        }
        if (price <= 0.0) {
            binding.etPrice.error = "Enter a valid price"
            return
        }

        viewModel.updateProduct(productId, UpdateProductRequest(
            title = title,
            description = description,
            category = category,
            price = price
        )
        )
    }

}
