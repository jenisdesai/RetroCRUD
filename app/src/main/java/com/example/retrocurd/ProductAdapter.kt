package com.example.retrocurd

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.retrocurd.databinding.ItemProductBinding
import com.example.retrocurd.model.Product

class ProductAdapter(private val list: List<Product>
                    ,private val onClick: (Product) -> Unit)
    : RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val binding = ItemProductBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ProductViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val product = list[position]
        holder.binding.apply {
            txtTitle.text = product.title
            txtPrice.text = product.price.toString()

            Glide.with(holder.binding.root.context)
                .load(product.thumbnail)
                .into(imgProduct)
        }
        holder.itemView.setOnClickListener {
            onClick(product)
        }
    }

    override fun getItemCount(): Int = list.size

    class ProductViewHolder(val binding: ItemProductBinding) : RecyclerView.ViewHolder(binding.root)
}
