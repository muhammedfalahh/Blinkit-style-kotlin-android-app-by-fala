package com.oceanx.groceryapp.viewmodel

import androidx.lifecycle.*
import com.oceanx.groceryapp.data.model.CartItem
import com.oceanx.groceryapp.data.model.Category
import com.oceanx.groceryapp.data.model.Product
import com.oceanx.groceryapp.data.model.PromoBanner
import com.oceanx.groceryapp.data.repository.CartRepository
import com.oceanx.groceryapp.data.repository.ProductRepository
import kotlinx.coroutines.launch

class HomeViewModel(
    private val productRepository: ProductRepository,
    private val cartRepository: CartRepository
) : ViewModel() {

    private val _categories = MutableLiveData<List<Category>>()
    val categories: LiveData<List<Category>> = _categories

    private val _selectedCategory = MutableLiveData<String?>(null)
    val selectedCategory: LiveData<String?> = _selectedCategory

    private val _searchQuery = MutableLiveData<String?>()
    val searchQuery: LiveData<String?> = _searchQuery

    private val _isLoading = MutableLiveData(true)
    val isLoading: LiveData<Boolean> = _isLoading

    private val _products = MutableLiveData<List<Product>>()

    private val _promoBanners = MutableLiveData<List<PromoBanner>>()
    val promoBanners: LiveData<List<PromoBanner>> = _promoBanners

    val cartItems: LiveData<List<CartItem>> = cartRepository.allCartItems
    val cartItemCount: LiveData<Int?> = cartRepository.cartItemCount

    // MediatorLiveData to combine category + search filters
    val filteredProducts: MediatorLiveData<List<Product>> = MediatorLiveData<List<Product>>().apply {
        addSource(_selectedCategory) { updateFilteredProducts() }
        addSource(_searchQuery) { updateFilteredProducts() }
        addSource(_products) { updateFilteredProducts() }
    }

    init {
        loadData()
    }

    private fun loadData() {
        _isLoading.value = true
        _categories.value = productRepository.getCategories()
        _products.value = productRepository.getAllProducts()
        _promoBanners.value = productRepository.getPromoBanners()

        // Simulate loading delay for shimmer effect
        viewModelScope.launch {
            kotlinx.coroutines.delay(com.oceanx.groceryapp.utils.Constants.SHIMMER_DELAY)
            _isLoading.value = false
        }
    }

    private fun updateFilteredProducts() {
        val category = _selectedCategory.value
        val query = _searchQuery.value
        val allProducts = _products.value ?: return

        var result = allProducts

        if (!category.isNullOrEmpty() && category != "All") {
            result = result.filter { it.category == category }
        }

        if (!query.isNullOrEmpty()) {
            val lowercaseQuery = query.lowercase()
            result = result.filter {
                it.name.lowercase().contains(lowercaseQuery) ||
                it.category.lowercase().contains(lowercaseQuery) ||
                it.description.lowercase().contains(lowercaseQuery)
            }
        }

        // Sync quantities from cart
        viewModelScope.launch {
            val cartItemsList = cartRepository.getAllItemsSync()
            val cartMap = cartItemsList.associateBy { it.productId }
            result = result.map { product ->
                product.copy(quantity = cartMap[product.id]?.quantity ?: 0)
            }
            filteredProducts.postValue(result)
        }
    }

    fun selectCategory(category: String?) {
        _selectedCategory.value = if (category == _selectedCategory.value) null else category
    }

    fun setSearchQuery(query: String?) {
        _searchQuery.value = query
    }

    fun addToCart(product: Product) {
        viewModelScope.launch {
            val existingItem = cartRepository.getCartItem(product.id)
            val newQuantity = (existingItem?.quantity ?: 0) + 1
            val cartItem = CartItem(
                productId = product.id,
                name = product.name,
                price = product.price,
                image = product.image,
                unit = product.unit,
                quantity = newQuantity,
                imageUrl = product.imageUrl
            )
            cartRepository.addOrUpdateItem(cartItem)
            updateFilteredProducts()
        }
    }

    fun updateProductQuantity(productId: Int, quantity: Int) {
        viewModelScope.launch {
            cartRepository.updateQuantity(productId, quantity)
            updateFilteredProducts()
        }
    }

    fun refreshProducts() {
        loadData()
    }
}
