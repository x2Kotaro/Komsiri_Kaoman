package com.komsiri.a13_komsiri

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.komsiri.a13_komsiri.R

class AddProductFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_add_product, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // แสดง Toast เมื่อเข้าหน้านี้
        Toast.makeText(requireContext(), "เพิ่มสินค้า", Toast.LENGTH_SHORT).show()
    }
}