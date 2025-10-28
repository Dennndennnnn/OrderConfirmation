package com.example.orderconfirmationapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import java.text.NumberFormat
import java.util.Locale

class OrderedItemsAdapter(
    private val items: List<OrderItem>
) : RecyclerView.Adapter<OrderedItemsAdapter.VH>() {

    class VH(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgItem: ImageView = itemView.findViewById(R.id.imgItem)
        val tvName: TextView = itemView.findViewById(R.id.tvItemName)
        val tvPrice: TextView = itemView.findViewById(R.id.tvItemPrice)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_order, parent, false)
        return VH(v)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = items[position]
        holder.tvName.text = item.name

        // Format as Philippine Peso (₱)
        val nf = NumberFormat.getCurrencyInstance(Locale("en", "PH"))
        holder.tvPrice.text = nf.format(item.price)

        // Optionally set image tint or placeholder (drawable defined in layout)
        holder.imgItem.setImageResource(R.drawable.shopping_cart)
    }

    override fun getItemCount(): Int = items.size
}
