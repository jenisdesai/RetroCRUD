package com.example.retrocurd.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import com.example.retrocurd.databinding.FragmentAddProductBinding
import com.example.retrocurd.model.CreateProductRequest
import com.example.retrocurd.viewmodel.AddProductViewModel
import com.example.retrocurd.viewmodel.AddUiState
import com.google.android.material.snackbar.Snackbar
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class AddProductFragment : Fragment() {

    private var _binding: FragmentAddProductBinding? =null
    private val binding get() = _binding!!
    private val viewModel: AddProductViewModel by viewModels()



    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentAddProductBinding.inflate(inflater, container,false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED){
                viewModel.uiStateForAdd.collect { state ->

                    when (state) {
                        is AddUiState.Loading -> {
                            binding.layoutProgress.visibility = View.VISIBLE
                        }
                        is AddUiState.Success -> {
                            binding.layoutProgress.visibility = View.GONE
                            Snackbar.make(binding.root, "Product added successfully", Snackbar.LENGTH_SHORT).show()
                            findNavController().popBackStack()
                        }
                        is AddUiState.Error -> {
                            binding.layoutProgress.visibility = View.GONE

                            Snackbar.make(binding.root, "Error: ${state.message}", Snackbar.LENGTH_SHORT).show()
                        }
                        is AddUiState.Idle -> {
                            binding.layoutProgress.visibility = View.GONE
                        }

                    }
                }
            }
        }

        binding.btnAddProduct.setOnClickListener {
             addProduct()
        }

        binding.btnClear.setOnClickListener {
//            viewModel.resetState()
            binding.etTitle.text?.clear()
            binding.etDescription.text?.clear()
            binding.etCategory.text?.clear()
            binding.etPrice.text?.clear()
        }
    }
    private fun addProduct(){
        val title = binding.etTitle.text.toString().trim()
        val description = binding.etDescription.text.toString().trim()
        val category = binding.etCategory.text.toString().trim()
        val priceText = binding.etPrice.text.toString().trim()

        if (title.isEmpty() || priceText.isEmpty()) {
            Snackbar.make(binding.root, "Title and Price are required", Snackbar.LENGTH_SHORT).show()
            return
        }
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

        val price = priceText.toDoubleOrNull() ?: 0.0
        val request = CreateProductRequest(
            title = title,
            description = description,
            category = category,
            price = price
        )
        viewModel.addProduct(request)
    }


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
