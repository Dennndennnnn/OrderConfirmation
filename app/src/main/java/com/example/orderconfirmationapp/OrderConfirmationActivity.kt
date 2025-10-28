package com.example.orderconfirmationapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.orderconfirmationapp.databinding.ActivityOrderConfirmationBinding
import java.text.NumberFormat
import java.util.Locale

class OrderConfirmationActivity : AppCompatActivity() {
    private lateinit var binding: ActivityOrderConfirmationBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityOrderConfirmationBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Mock data — replace with real data or intent extras
        val username = "John Deniell"
        val orderedItems = listOf(
            OrderItem("Wireless Mouse", 450.0),
            OrderItem("Notebook", 120.0),
            OrderItem("Coffee Mug", 200.0),
            OrderItem("USB Cable", 80.0)
        )

        // Show username
        binding.tvUsername.text = "Hello, $username!"

        // Set up RecyclerView
        binding.rvOrderedItems.layoutManager = LinearLayoutManager(this)
        binding.rvOrderedItems.adapter = OrderedItemsAdapter(orderedItems)

        // Compute total
        val total = orderedItems.sumOf { it.price }
        val nf = NumberFormat.getCurrencyInstance(Locale("en", "PH"))
        binding.tvTotal.text = "Total: ${nf.format(total)}"

        // Payment status (mock)
        val paymentStatus = "Paid" // or "Pending", "Failed"
        binding.tvPaymentStatus.text = "Payment Status: $paymentStatus"

        // Done button closes activity
        binding.btnDone.setOnClickListener {
            finish()
        }
    }
}
