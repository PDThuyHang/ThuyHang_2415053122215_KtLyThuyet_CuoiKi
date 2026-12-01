package com.example.thuyhang_ktlythuyet

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class DonHangAdapter (
    private val dsDon: List<DonHang>,
            private val onChonMaDon: (String) -> Unit
) : RecyclerView.Adapter<DonHangAdapter.DonHangViewHolder>(){
    class DonHangViewHolder (view: View) : RecyclerView.ViewHolder(view){
        val txtDongChinh: TextView = view.findViewById(R.id.txtDongChinh)
        val txtDongPhu: TextView= view.findViewById(R.id.txtDongPhu)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DonHangViewHolder {
        val view = layoutIntflater.from(parent.context)
            .inflate(R.layout.item_don_hang,parent,false)
        return DonHangViewHolder(view)
    }

    override fun onBindViewHolder(holder: DonHangViewHolder, position: Int) {
        val don=dsDon
    }
}