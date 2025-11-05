package com.example.retrofit2

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private lateinit var productViewModel: ProductViewModel
    private lateinit var productAdapter: ProductAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val recyclerView: RecyclerView = findViewById(R.id.productRV)
        recyclerView.layoutManager = LinearLayoutManager(this)
        productAdapter = ProductAdapter(emptyList())
        recyclerView.adapter = productAdapter

        val refreshBtn: FloatingActionButton = findViewById(R.id.refreshBtn)

        productViewModel = ViewModelProvider(this).get(ProductViewModel::class.java)

        // Observe LiveData from ViewModel
        productViewModel.products.observe(this, Observer { products ->
            if (!products.isNullOrEmpty()) {
                productAdapter = ProductAdapter(products)
                recyclerView.adapter = productAdapter
            }
        })

        // Refresh button reloads data from API (without restarting Activity)
        refreshBtn.setOnClickListener {
            productViewModel.reloadProducts()
        }
    }
}
