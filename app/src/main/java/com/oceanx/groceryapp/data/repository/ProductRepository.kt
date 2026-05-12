package com.oceanx.groceryapp.data.repository

import com.oceanx.groceryapp.data.local.ProductDataSource
import com.oceanx.groceryapp.data.model.Category
import com.oceanx.groceryapp.data.model.Product
import com.oceanx.groceryapp.data.model.PromoBanner

class ProductRepository {

    fun getCategories(): List<Category> = ProductDataSource.getCategories()

    fun getAllProducts(): List<Product> = ProductDataSource.getAllProducts()

    fun getProductsByCategory(category: String): List<Product> =
        ProductDataSource.getProductsByCategory(category)

    fun searchProducts(query: String): List<Product> =
        ProductDataSource.searchProducts(query)

    fun getPromoBanners(): List<PromoBanner> =
        ProductDataSource.getPromoBanners()
}
