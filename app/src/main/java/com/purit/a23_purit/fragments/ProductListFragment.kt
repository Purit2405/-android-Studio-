package com.purit.a23_purit.fragments

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.purit.a23_purit.R
import com.purit.a23_purit.adapters.ProductAdapter
import com.purit.a23_purit.models.Product

class   ProductListFragment : Fragment(R.layout.fragment_product) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerView)

        val products = listOf(
            Product("อเมริกาโน่ร้อน", "50 บาท", R.drawable.hot_americano),
            Product("คาปูชิโน่ร้อน", "60 บาท", R.drawable.hot_cappuccino),
            Product("โกโก้ร้อน", "55 บาท", R.drawable.hot_coacoa),
            Product("ลาเต้ร้อน", "60 บาท", R.drawable.hot_latte),
            Product("มอคค่าร้อน", "65 บาท", R.drawable.hot_mocca)
        )

        recyclerView.layoutManager = GridLayoutManager(requireContext(), 2)
        recyclerView.adapter = ProductAdapter(products) { product ->

            val fragment = ProductDetailFragment().apply {
                arguments = Bundle().apply {
                    putSerializable("product", product)
                }
            }

            parentFragmentManager.beginTransaction()
                .replace(R.id.container, fragment)
                .addToBackStack(null)
                .commit()
        }
    }
}
