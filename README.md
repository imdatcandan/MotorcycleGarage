# Motorcycle Garage App

A modern Android application for managing a collection of favorite motorcycles.

## 🚀 Features
- **Inventory Management**: Add, view, and delete motorcycles from your collection.
- **Smart Sorting**: Automatic sorting by manufacturer and model (ascending order).
- **Detailed Insights**: View comprehensive bike details, including calculated age and other motorcycles from the same manufacturer.
- **Offline Support**: Persistent local storage using Room database.
- **Modern UI**: Vibrant Material 3 design with full edge-to-edge support and adaptive icon.

## 🛠 Tech Stack
- **Language**: Kotlin
- **UI Framework**: Jetpack Compose with Material 3
- **Dependency Injection**: Hilt
- **Database**: Room with KSP
- **Asynchrony**: Coroutines and Flow
- **Navigation**: Compose Navigation
- **Testing**:
    - **Unit Testing**: JUnit 4, MockK, Turbine
    - **UI Testing**: Compose Test Rule, Hilt Test Runner, In-memory Room database

## 🏗 Architecture
The project follows **Clean Architecture** principles and **MVVM** pattern:
- **UI Layer**: Jetpack Compose screens and ViewModels. Uses UI-specific models (`MotorcycleUi`, `MotorcycleDetailUi`) and mappers.
- **Domain Layer**: Contains business logic, Use Cases, and plain Kotlin domain models. It is independent of Android-specific components.
- **Data Layer**: Handles data persistence using Room. Includes entities, DAOs, repository implementations, and mappers to convert between data and domain models.

## 🧪 Testing Strategy
- **Unit Tests**: Thoroughly test Use Cases, ViewModels, and Repository logic using MockK for dependency mocking and Turbine for Flow verification.
- **UI Tests**: Instrumented tests cover all primary user flows (Dashboard, Add, Detail) using a dedicated Hilt test environment and in-memory storage to ensure isolation and reliability.
