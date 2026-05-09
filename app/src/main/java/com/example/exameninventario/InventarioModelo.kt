package com.example.exameninventario

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import java.util.UUID

data class Product(
    val id: UUID = UUID.randomUUID(),
    val name: String,
    val sku: String,
    val category: String,
    val salePrice: Double,
    val costPrice: Double,
    val currentStock: Int,
    val minStock: Int
)

// Logica de datos y configuracion global
class InventoryViewModel : ViewModel() {
    val products = mutableStateListOf<Product>()

    init {

    }

    fun addProduct(product: Product) {
        products.add(product)
    }

    fun increaseStock(productId: UUID) {
        val index = products.indexOfFirst { it.id == productId }
        if (index != -1) {
            val product = products[index]
            products[index] = product.copy(currentStock = product.currentStock + 1)
        }
    }

    fun decreaseStock(productId: UUID) {
        val index = products.indexOfFirst { it.id == productId }
        if (index != -1) {
            val product = products[index]
            if (product.currentStock > 0) {
                products[index] = product.copy(currentStock = product.currentStock - 1)
            }
        }
    }
}