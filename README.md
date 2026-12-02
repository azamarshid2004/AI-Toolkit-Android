AI Toolkit — Android Writing Assistant

A modern, production-style native Android application built with Kotlin and Jetpack Compose that provides four AI-powered writing utilities backed by Google Gemini API and Firebase.

Features

4 AI-Powered Writing Tools:

Email Generator: Drafts tailored professional and personal emails from brief prompts.

Cover Letter Generator: Creates structured, role-specific cover letters.

Grammar & Tone Fixer: Corrects grammatical errors and improves sentence clarity.

Text Summarizer: Condenses long articles or notes into concise summaries.

Authentication & Session Management:

Email/password sign-up, login, and password reset powered by Firebase Authentication.

Auth-gated navigation with persistent sessions and automatic logout after 30 days of inactivity.

Per-User Cloud History:

Automatically saves generated outputs per tool and per user in Cloud Firestore for easy retrieval.

Centralized Material 3 Design System:

Custom color palette, typography, shapes, gradients, and reusable Compose UI components across all screens.

Architecture & Tech Stack

This project follows Clean Architecture principles (domain, data, and presentation layers) combined with MVVM, Repository, and Use Case patterns to keep business logic decoupled, testable, and independent of specific AI providers.

Language: Kotlin

UI Framework: Jetpack Compose, Material 3, Navigation Compose

Architecture: MVVM + Clean Architecture (Domain / Data / Presentation)

Asynchronous Programming: Kotlin Coroutines & StateFlow

Networking: Retrofit, OkHttp, Gson

AI Integration: Google Gemini API

Backend & Cloud: Firebase Authentication, Cloud Firestore

Project Structure

app/src/main/java/com/azam/aiemailgenerator/
├── data/
│   ├── model/          # API request/response DTOs
│   ├── remote/         # Retrofit service interfaces & client setup
│   └── repository/     # Firebase Auth, Firestore history, and AI repository implementations
├── di/                 # Dependency injection / AppModule
├── domain/
│   ├── model/          # Domain models for history items
│   ├── repository/     # Repository interfaces
│   └── usecase/        # Business logic use cases (Email, Cover Letter, Grammar, Summary)
├── presentation/
│   ├── auth/           # Login, Signup, Forgot Password screens & ViewModels
│   ├── components/     # Reusable Compose UI components
│   ├── coverletter/    # Cover Letter screen & ViewModel
│   ├── dashboard/      # Main tool selection grid
│   ├── grammar/        # Grammar fixer screen & ViewModel
│   ├── home/           # Email generator screen & ViewModel
│   ├── navigation/     # NavGraph and route definitions
│   └── summarizer/     # Text summarizer screen & ViewModel
└── ui/theme/           # Material 3 colors, typography, shapes, and gradients


Setup & Installation

Clone the repository:

git clone https://github.com/azamarshid2004/AI-Toolkit-Android.git


Open in Android Studio:
Open the cloned directory in Android Studio (Ladybug or newer recommended) and let Gradle sync.

Configure Firebase:

Create a project in the Firebase Console.

Enable Authentication (Email/Password) and Cloud Firestore.

Register an Android app with package name com.azam.aiemailgenerator, download google-services.json, and place it inside the app/ directory.

Configure API Key:

Obtain an API key from Google AI Studio.

Add your key to local.properties in the root project directory:

GEMINI_API_KEY=your_api_key_here


Build & Run:
Select an emulator or physical Android device and click Run.
