package com.komsiri.a13_komsiri

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.fragment.app.Fragment
import com.komsiri.a13_komsiri.R

class ProductsFragment : Fragment() {

    private lateinit var lvProducts: ListView

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_products, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        lvProducts = view.findViewById(R.id.lvProducts)

        // เตรียมข้อมูลสินค้า 5 รายการ
        val productList = arrayListOf(
            "1. โทรศัพท์มือถือ Samsung Galaxy - ราคา 15,000 บาท",
            "2. แล็ปท็อป ASUS VivoBook - ราคา 25,000 บาท",
            "3. หูฟังไร้สาย AirPods Pro - ราคา 8,500 บาท",
            "4. แท็บเล็ต iPad Air - ราคา 20,000 บาท",
            "5. นาฬิกาอัจฉริยะ Apple Watch - ราคา 12,000 บาท"
        )

        // สร้าง Adapter
        val adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_list_item_1,
            productList
        )
        lvProducts.adapter = adapter
    }
}