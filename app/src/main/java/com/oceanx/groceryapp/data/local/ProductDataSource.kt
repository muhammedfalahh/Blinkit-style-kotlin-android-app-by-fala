package com.oceanx.groceryapp.data.local

import com.oceanx.groceryapp.R
import com.oceanx.groceryapp.data.model.*

object ProductDataSource {

    fun getCategories(): List<Category> = listOf(
        Category(1, "Fruits", R.drawable.ic_cat_fruits, R.color.cat_fruits, R.color.cat_fruits_bg),
        Category(2, "Vegetables", R.drawable.ic_cat_vegetables, R.color.cat_vegetables, R.color.cat_vegetables_bg),
        Category(3, "Dairy & Eggs", R.drawable.ic_cat_dairy, R.color.cat_dairy, R.color.cat_dairy_bg),
        Category(4, "Snacks", R.drawable.ic_cat_snacks, R.color.cat_snacks, R.color.cat_snacks_bg),
        Category(5, "Beverages", R.drawable.ic_cat_beverages, R.color.cat_beverages, R.color.cat_beverages_bg),
        Category(6, "Bakery", R.drawable.ic_cat_bakery, R.color.cat_bakery, R.color.cat_bakery_bg),
        Category(7, "Meat & Fish", R.drawable.ic_cat_meat, R.color.cat_meat, R.color.cat_meat_bg),
        Category(8, "Household", R.drawable.ic_cat_household, R.color.cat_household, R.color.cat_household_bg)
    )

    fun getAllProducts(): List<Product> = listOf(
        // ═══ Fruits ═══
        Product(1, "Fresh Bananas", "Fruits", 40.00, R.drawable.ic_cat_fruits, "1 dozen", "Farm-fresh yellow bananas",
            imageUrl = "https://images.unsplash.com/photo-1571771894821-ce9b6c11b08e?w=400"),
        Product(2, "Red Apples", "Fruits", 120.00, R.drawable.ic_cat_fruits, "1 kg", "Crispy Shimla apples",
            imageUrl = "https://images.unsplash.com/photo-1560806887-1e4cd0b6cbd6?w=400",
            originalPrice = 160.00, discount = 25),
        Product(3, "Mangoes", "Fruits", 120.00, R.drawable.ic_cat_fruits, "1 kg", "Alphonso mangoes",
            imageUrl = "https://images.unsplash.com/photo-1553279768-865429fa0078?w=400"),
        Product(4, "Oranges", "Fruits", 65.00, R.drawable.ic_cat_fruits, "1 kg", "Juicy Nagpur oranges",
            imageUrl = "https://images.unsplash.com/photo-1547514701-42782101795e?w=400",
            originalPrice = 80.00, discount = 19),

        // ═══ Vegetables ═══
        Product(5, "Fresh Tomatoes", "Vegetables", 30.00, R.drawable.ic_cat_vegetables, "1 kg", "Firm red tomatoes",
            imageUrl = "https://images.unsplash.com/photo-1546470427-0d4db154ceb8?w=400"),
        Product(6, "Onions", "Vegetables", 35.00, R.drawable.ic_cat_vegetables, "1 kg", "Fresh onions",
            imageUrl = "https://images.unsplash.com/photo-1618512496248-a07fe83aa8cb?w=400"),
        Product(7, "Potatoes", "Vegetables", 28.00, R.drawable.ic_cat_vegetables, "1 kg", "Farm potatoes",
            imageUrl = "https://images.unsplash.com/photo-1518977676601-b53f82ber630?w=400"),
        Product(8, "Green Capsicum", "Vegetables", 45.00, R.drawable.ic_cat_vegetables, "500 g", "Fresh bell peppers",
            imageUrl = "https://images.unsplash.com/photo-1563565375-f3fdfdbefa83?w=400"),
        Product(9, "Spinach", "Vegetables", 20.00, R.drawable.ic_cat_vegetables, "1 bunch", "Organic spinach",
            imageUrl = "https://images.unsplash.com/photo-1576045057995-568f588f82fb?w=400",
            originalPrice = 25.00, discount = 20),

        // ═══ Dairy & Eggs ═══
        Product(10, "Amul Toned Milk", "Dairy & Eggs", 29.00, R.drawable.ic_cat_dairy, "500 ml", "Pasteurized toned milk",
            imageUrl = "https://images.unsplash.com/photo-1563636619-e9143da7973b?w=400"),
        Product(11, "Farm Eggs", "Dairy & Eggs", 60.00, R.drawable.ic_cat_dairy, "6 pcs", "Free-range eggs",
            imageUrl = "https://images.unsplash.com/photo-1582722872445-44dc5f7e3c8f?w=400",
            originalPrice = 75.00, discount = 20),
        Product(12, "Amul Butter", "Dairy & Eggs", 56.00, R.drawable.ic_cat_dairy, "100 g", "Salted butter",
            imageUrl = "https://images.unsplash.com/photo-1589985270826-4b7bb135bc9d?w=400"),
        Product(13, "Greek Yogurt", "Dairy & Eggs", 45.00, R.drawable.ic_cat_dairy, "200 g", "Thick creamy yogurt",
            imageUrl = "https://images.unsplash.com/photo-1488477181946-6428a0291777?w=400"),
        Product(14, "Paneer", "Dairy & Eggs", 90.00, R.drawable.ic_cat_dairy, "200 g", "Fresh cottage cheese",
            imageUrl = "https://images.unsplash.com/photo-1631452180519-c014fe946bc7?w=400"),

        // ═══ Snacks ═══
        Product(15, "Lays Classic", "Snacks", 20.00, R.drawable.ic_cat_snacks, "52 g", "Classic salted chips",
            imageUrl = "https://images.unsplash.com/photo-1566478989037-eec170784d0b?w=400"),
        Product(16, "Kurkure", "Snacks", 20.00, R.drawable.ic_cat_snacks, "75 g", "Masala munch",
            imageUrl = "https://images.unsplash.com/photo-1621447504864-d8686e12698c?w=400"),
        Product(17, "Dark Fantasy", "Snacks", 30.00, R.drawable.ic_cat_snacks, "75 g", "Choco-filled cookies",
            imageUrl = "https://images.unsplash.com/photo-1558961363-fa8fdf82db35?w=400",
            originalPrice = 40.00, discount = 25),
        Product(18, "Haldiram Namkeen", "Snacks", 55.00, R.drawable.ic_cat_snacks, "200 g", "Aloo bhujia",
            imageUrl = "https://images.unsplash.com/photo-1599490659213-e2b9527bd087?w=400"),

        // ═══ Beverages ═══
        Product(19, "Coca-Cola", "Beverages", 35.00, R.drawable.ic_cat_beverages, "750 ml", "Chilled cola",
            imageUrl = "https://images.unsplash.com/photo-1554866585-cd94860890b7?w=400",
            originalPrice = 40.00, discount = 12),
        Product(20, "Mango Juice", "Beverages", 79.00, R.drawable.ic_cat_beverages, "1 L", "100% mango juice",
            imageUrl = "https://images.unsplash.com/photo-1546173159-315724a31696?w=400",
            originalPrice = 99.00, discount = 20),
        Product(21, "Mineral Water", "Beverages", 20.00, R.drawable.ic_cat_beverages, "1 L", "Purified water",
            imageUrl = "https://images.unsplash.com/photo-1548839140-29a749e1cf4d?w=400"),
        Product(22, "Premium Tea", "Beverages", 150.00, R.drawable.ic_cat_beverages, "250 g", "Premium tea leaves",
            imageUrl = "https://images.unsplash.com/photo-1556679343-c7306c1976bc?w=400",
            originalPrice = 180.00, discount = 17),

        // ═══ Bakery ═══
        Product(23, "White Bread", "Bakery", 40.00, R.drawable.ic_cat_bakery, "400 g", "Soft sliced bread",
            imageUrl = "https://images.unsplash.com/photo-1549931319-a545753467c8?w=400"),
        Product(24, "Pav Buns", "Bakery", 30.00, R.drawable.ic_cat_bakery, "6 pcs", "Fresh pav bread",
            imageUrl = "https://images.unsplash.com/photo-1509440159596-0249088772ff?w=400"),
        Product(25, "Chocolate Cake", "Bakery", 280.00, R.drawable.ic_cat_bakery, "500 g", "Rich chocolate cake",
            imageUrl = "https://images.unsplash.com/photo-1578985545062-69928b1d9587?w=400",
            originalPrice = 350.00, discount = 20),

        // ═══ Meat & Fish ═══
        Product(26, "Chicken Breast", "Meat & Fish", 220.00, R.drawable.ic_cat_meat, "500 g", "Boneless chicken",
            imageUrl = "https://images.unsplash.com/photo-1604503468506-a8da13d82791?w=400"),
        Product(27, "Fresh Prawns", "Meat & Fish", 350.00, R.drawable.ic_cat_meat, "500 g", "Medium-sized prawns",
            imageUrl = "https://images.unsplash.com/photo-1565680018093-ebb6b9ab5460?w=400",
            originalPrice = 380.00, discount = 8),
        Product(28, "Mutton Curry Cut", "Meat & Fish", 650.00, R.drawable.ic_cat_meat, "500 g", "Fresh goat meat",
            imageUrl = "https://images.unsplash.com/photo-1602470520998-f4a52199a3d6?w=400"),

        // ═══ Household ═══
        Product(29, "Vim Dishwash", "Household", 85.00, R.drawable.ic_cat_household, "500 ml", "Lemon dish gel",
            imageUrl = "https://images.unsplash.com/photo-1585421514738-01798e348b17?w=400",
            originalPrice = 99.00, discount = 14),
        Product(30, "Surf Excel", "Household", 135.00, R.drawable.ic_cat_household, "1 kg", "Washing powder",
            imageUrl = "https://images.unsplash.com/photo-1610557892470-55d9e80c0eb7?w=400"),
        Product(31, "Harpic", "Household", 85.00, R.drawable.ic_cat_household, "500 ml", "Toilet cleaner",
            imageUrl = "https://images.unsplash.com/photo-1563453392212-326f5e854473?w=400"),
        Product(32, "Kitchen Towel", "Household", 65.00, R.drawable.ic_cat_household, "2 rolls", "Absorbent paper",
            imageUrl = "https://images.unsplash.com/photo-1583845112239-97ef1341b271?w=400")
    )

    fun getPromoBanners(): List<PromoBanner> = listOf(
        PromoBanner(1, "Summer Special", "Up to 40% off on cold drinks & juices",
            "https://images.unsplash.com/photo-1544145945-f90425340c7e?w=600",
            R.drawable.bg_promo_gradient_1, "Shop Now", "Beverages"),
        PromoBanner(2, "Farm Fresh", "Organic vegetables at best prices",
            "https://images.unsplash.com/photo-1540420773420-3366772f4999?w=600",
            R.drawable.bg_promo_gradient_2, "Explore", "Vegetables"),
        PromoBanner(3, "Snack Attack", "Buy 2 get 1 free on all snacks",
            "https://images.unsplash.com/photo-1621939514649-280e2ee25f60?w=600",
            R.drawable.bg_promo_gradient_3, "Grab Now", "Snacks"),
        PromoBanner(4, "Dairy Deals", "Fresh dairy essentials up to 30% off",
            "https://images.unsplash.com/photo-1628088062854-d1870b4553da?w=600",
            R.drawable.bg_promo_gradient_4, "Save Now", "Dairy & Eggs")
    )

    fun getUserProfile(): UserProfile = UserProfile(
        name = "Arjun Sharma",
        email = "arjun.sharma@email.com",
        phone = "+91 98765 43210",
        imageUrl = "https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?w=200",
        memberSince = "Member since Jan 2024",
        addresses = listOf(
            SavedAddress("Home", "123, Green Valley Apartments, Sector 18, Noida", R.drawable.ic_home),
            SavedAddress("Work", "Tower B, Floor 5, Cyber Hub, Gurugram", R.drawable.ic_store)
        )
    )

    fun getPastOrders(): List<PastOrder> = listOf(
        PastOrder("OX7842", "May 10, 2026", 485.00, 6, "Delivered",
            listOf(
                PastOrderItem("Fresh Bananas", "https://images.unsplash.com/photo-1571771894821-ce9b6c11b08e?w=100"),
                PastOrderItem("Red Apples", "https://images.unsplash.com/photo-1560806887-1e4cd0b6cbd6?w=100"),
                PastOrderItem("Amul Milk", "https://images.unsplash.com/photo-1563636619-e9143da7973b?w=100")
            )),
        PastOrder("OX7635", "May 8, 2026", 320.00, 4, "Delivered",
            listOf(
                PastOrderItem("Coca-Cola", "https://images.unsplash.com/photo-1554866585-cd94860890b7?w=100"),
                PastOrderItem("Lays Classic", "https://images.unsplash.com/photo-1566478989037-eec170784d0b?w=100")
            )),
        PastOrder("OX7401", "May 5, 2026", 890.00, 8, "Delivered",
            listOf(
                PastOrderItem("Chicken Breast", "https://images.unsplash.com/photo-1604503468506-a8da13d82791?w=100"),
                PastOrderItem("Fresh Tomatoes", "https://images.unsplash.com/photo-1546470427-0d4db154ceb8?w=100"),
                PastOrderItem("Onions", "https://images.unsplash.com/photo-1618512496248-a07fe83aa8cb?w=100")
            ))
    )

    fun getProductsByCategory(category: String): List<Product> {
        return getAllProducts().filter { it.category == category }
    }

    fun searchProducts(query: String): List<Product> {
        val lowercaseQuery = query.lowercase()
        return getAllProducts().filter {
            it.name.lowercase().contains(lowercaseQuery) ||
            it.category.lowercase().contains(lowercaseQuery) ||
            it.description.lowercase().contains(lowercaseQuery)
        }
    }
}
