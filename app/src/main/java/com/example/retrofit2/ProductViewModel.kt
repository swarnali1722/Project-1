package com.example.retrofit2

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class ProductViewModel : ViewModel() {
    private val _products = MutableLiveData<List<Product>>()
    val products: LiveData<List<Product>> get() = _products

    init {
        fetchProducts()
    }

    private fun fetchProducts() {
        viewModelScope.launch {
            try {
                val response = ApiClient.apiService.getProducts()
                _products.postValue(response)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun reloadProducts() {
        fetchProducts()
    }
}
