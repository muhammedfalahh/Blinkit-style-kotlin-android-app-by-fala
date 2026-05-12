# Blinit-style Kotlin Android App - By Fala

A premium-quality grocery delivery Android application inspired by modern quick-commerce apps like Blinkit, built with Kotlin + XML + MVVM architecture.

![Android](https://img.shields.io/badge/Platform-Android-green)
![Kotlin](https://img.shields.io/badge/Language-Kotlin-blue)
![Architecture](https://img.shields.io/badge/Architecture-MVVM-orange)

## 🌟 Features

- **Simulated Authentication** — Login with phone number + OTP (fake OTP: `1234`)
- **Product Catalog** — 32+ products across 8 categories with search & filter
- **Premium UI** — Large rounded corners, soft shadows, clean typography
- **Smooth Animations** — Morph-to-selector, shimmer loading, staggered fade-in, success check animation
- **Cart Persistence** — Room Database stores cart locally, survives app restarts
- **Dark Mode** — Full dark mode support with curated color palette
- **Empty States** — Polished empty cart & no search results states
- **Shimmer Loading** — Facebook Shimmer effect on home screen

## 🛠 Tech Stack

| Component | Technology |
|-----------|-----------|
| Language | Kotlin |
| UI | XML Layouts (no Compose) |
| Architecture | MVVM |
| Navigation | Jetpack Navigation Component |
| State | ViewModel + LiveData + MediatorLiveData |
| Database | Room (cart persistence) |
| Animations | Custom ObjectAnimator, AnimatorSet, ViewPropertyAnimator |
| Loading | Facebook Shimmer |
| Design | Material Design 3 Components |
| DI | Manual (ViewModelFactory) |

## 🏗 Architecture

```
com.oceanx.groceryapp
├── data
│   ├── model          # Product, Category, CartItem, Order
│   ├── local          # Room DB, DAO, ProductDataSource
│   └── repository     # ProductRepository, CartRepository
├── ui
│   ├── login          # Login screen
│   ├── otp            # OTP verification
│   ├── home           # Home with categories + products
│   ├── cart            # Cart with bill summary
│   ├── checkout        # Address + payment + order
│   └── success         # Order confirmation
├── viewmodel          # AuthVM, HomeVM, CartVM, CheckoutVM
├── adapter            # Category, Product, Cart adapters
├── animation          # AnimUtils (touch scale, morph, etc.)
└── utils              # Constants, Extensions, ViewModelFactory
```

## 🎨 Animation System

| Animation | Where Used |
|-----------|-----------|
| Scale-on-touch | All buttons |
| Morph to quantity selector | Product ADD button |
| Pulse on quantity change | Quantity text |
| Cart badge bounce | Cart icon badge |
| Shimmer loading | Home screen initial load |
| Staggered fade-in | Product & category lists |
| Slide transitions | Screen navigation |
| Success check (scale+rotate) | Order confirmation |
| Shake on error | OTP error text |

## 🚀 How to Run

1. Clone the repository
2. Open in Android Studio (Hedgehog or later)
3. Sync Gradle dependencies
4. Run on emulator or physical device (API 24+)

## 📱 Screens

1. **Login** — Phone input with country code
2. **OTP** — 4-digit verification (use `1234`)
3. **Home** — Categories, products, search, shimmer
4. **Cart** — Items, quantities, bill summary
5. **Checkout** — Address, payment, place order
6. **Success** — Animated confirmation with order details

## ⚙️ Build

```bash
./gradlew assembleDebug
```

## 📄 License

This project is for educational/demonstration purposes.
