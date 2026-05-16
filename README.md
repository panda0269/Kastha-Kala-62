# Kasth Kala — Digital Design Catalog for Carpenters

**Kasth Kala** is a professional Android app empowering local carpenters and furniture makers with modern tools.

---

## Features

| Feature | Description |
|---------|-------------|
| 🪑 **Design Catalog** | 20 pre-loaded modern furniture designs across 5 categories with search & favorites |
| 📐 **Material Estimator** | Input dimensions → calculates sq ft, panel count, and wood cost instantly |
| 💰 **Price Quote** | Professional quote calculator with material, labor, polish, hardware costs + margin |
| 📷 **My Portfolio** | Carpenter's own work gallery with camera/gallery photo picker |

---

## Tech Stack

- **Language:** Kotlin
- **UI:** Jetpack Compose + Material 3
- **Architecture:** MVVM + Repository
- **Database:** Room DB (quotes, portfolio)
- **Image Loading:** Coil
- **Preferences:** DataStore (favorites)
- **Navigation:** Compose Navigation

---

## Setup & Run

### Prerequisites
- Android Studio Panda or later
- Android SDK 35 (compileSdk)
- Android device with **USB debugging enabled** (minSdk 26 / Android 8.0+)

### Steps

1. **Clone the repo:**
   ```bash
   git clone https://github.com/YOUR_USERNAME/KasthKala.git
   cd KasthKala
   ```

2. **Open in Android Studio:**
   - File → Open → Select the `KasthKala` folder
   - Wait for Gradle sync to complete

3. **Enable USB Debugging on your phone:**
   - Settings → About Phone → Tap "Build Number" 7 times
   - Settings → Developer Options → Enable USB Debugging

4. **Run on device:**
   - Connect phone via USB
   - Select your device in Android Studio
   - Click ▶️ Run

---

## Project Structure

```
app/src/main/
├── java/com/kasthkala/app/
│   ├── MainActivity.kt
│   ├── navigation/AppNavigation.kt
│   ├── data/
│   │   ├── model/        ← FurnitureDesign, WoodType
│   │   ├── local/        ← Room DB, DAOs, Entities
│   │   └── repository/   ← Data access layer
│   ├── ui/
│   │   ├── theme/        ← Colors, Typography, Theme
│   │   ├── catalog/      ← Design grid + detail
│   │   ├── estimator/    ← Material calculator
│   │   ├── quote/        ← Price quote + saved quotes
│   │   └── portfolio/    ← Photo gallery
│   └── utils/EstimationUtils.kt
└── res/
    ├── values/strings.xml     ← English
    └── values-kn/strings.xml  ← ಕನ್ನಡ
```

---

## Wood Types Supported

| Wood | ₹/sq ft |
|------|---------|
| Teak (Sagwan) | ₹280 |
| Sheesham (Rosewood) | ₹200 |
| Pine | ₹90 |
| Plywood (BWR) | ₹65 |
| MDF Board | ₹55 |
| Neem Wood | ₹110 |

---

## Impact

- **Micro-Business Tech** — Giving local artisans tools to compete with large brands
- **Resource Efficiency** — Accurate estimation reduces wood wastage  
- **Customer Trust** — Professional quotes & design options build better relationships

---

## Languages

- English
- ಕನ್ನಡ (Kannada)

---

*Built with ❤️ for local artisans*
