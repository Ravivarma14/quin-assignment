Quin Weather App – Android Technical Assignment

A modern Android weather application built using Kotlin, MVVM architecture, Retrofit, Room, and Hilt.
The app allows users to search cities, view current weather details, save favorite cities, and access recent searches with proper offline support.

- App Flow
1️ Home Screen

Search for a city by name

Displays Recent Searches (stored locally using Room)

If no recent searches exist, the section is hidden

Floating Action Button (FAB) to navigate to Saved Cities

2️ Search Results Screen

Fetches matching cities using Geo API

Displays list of cities

Handles loading, error, and rate-limit scenarios

On city selection:

Saves the search

Navigates to Weather Details screen

3️ Weather Details Screen

Fetches weather using latitude & longitude

Displays:

City name

Temperature (°C)

Weather condition

Feels like temperature

Humidity

Allows users to Save City

Button toggles between Save / Saved

Prevents duplicate saves

4 Saved Cities Screen

Displays all saved cities from local database

Shows empty state if no cities are saved

Clicking a city opens the Weather Details screen

- Architecture

The app follows MVVM (Model–View–ViewModel) architecture.

UI (Fragment)
↓
ViewModel
↓
Repository
↓
Data Sources (API / Room)

Why MVVM?

Clear separation of concerns

Lifecycle-aware

Easy to test and maintain

Recommended by Android guidelines

 Project Structure
app/
├── data/
│   ├── local/        → Room (DAO, Entities, Database)
│   ├── remote/       → Retrofit API services
│   ├── repository/   → Data abstraction layer
│
├── di/               → Hilt dependency injection modules
│
├── ui/
│   ├── home/
│   ├── search/
│   ├── weather/
│   ├── saved/
│
├── utils/
│
└── MainActivity.kt

 Libraries Used
Core

Kotlin

AndroidX

Material Components

Architecture

ViewModel

LiveData / StateFlow

Navigation Component

Networking

Retrofit

OkHttp

Gson

Local Storage

Room Database

Dependency Injection

Hilt

Asynchronous Programming

Kotlin Coroutines

- APIs Used

OpenWeather API

Fetches current weather data using latitude & longitude

GeoDB Cities API

Fetches city suggestions based on user input

API keys are configured via BuildConfig and kept out of source code.

- Error Handling & Edge Cases

Network errors

API rate-limit handling

Empty recent searches

Empty saved cities

Duplicate save prevention

Loading indicators for all API calls

-  How to Run the App

Clone the repository

Open the project in Android Studio

Add API keys:

OpenWeather API

GeoDB Cities API

Sync Gradle

Run the app on an emulator or physical device (Android 8.0+)

- Design Decisions

Single API call per screen to avoid duplication and rate-limit issues

Search logic owned by Search screen, not Home screen

Save city action only from Weather screen to avoid incorrect saves

FAB navigation for Saved Cities to keep Home screen uncluttered

Clean Material UI with elevated cards and clear visual hierarchy

- Possible Enhancements (Out of Scope)

Hourly / weekly forecast

Weather icons from API

Delete saved city

Dark mode

Map integration

- Conclusion

This project demonstrates:

Clean architecture

Proper API & DB handling

Real-world UX considerations

Scalable and maintainable Android code

Author: Android Developer
Experience: 3 years
Tech Stack: Kotlin, MVVM, Retrofit, Room, Hilt