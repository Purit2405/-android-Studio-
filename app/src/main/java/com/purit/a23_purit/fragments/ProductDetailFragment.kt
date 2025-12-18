package com.purit.a23_purit.fragments

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.purit.a23_purit.R
import com.purit.a23_purit.models.Product

class ProductDetailFragment : Fragment(R.layout.fragment_product_detail) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        val product = arguments?.getSerializable("product") as Product

        view.findViewById<TextView>(R.id.tvName).text = product.name
        view.findViewById<TextView>(R.id.tvPrice).text = product.price
        view.findViewById<ImageView>(R.id.imgProduct)
            .setImageResource(product.imageResId)
    }
}
