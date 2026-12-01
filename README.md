# RCPP Study Resources 📚

RCPP Study Resources is an Android application developed to help students of R. C. Polytechnic College access and manage academic study materials in one place.

The application provides a structured way to explore resources based on engineering branches, semesters, subjects, and study-material categories.

## ✨ Features

- **Student Login & Registration:** Login and sign-up screens for students.
- **Branch-wise Resources:** Organized academic resources for CO, CE, ME, and EE branches.
- **Semester-wise Navigation:** Browse subjects according to semesters.
- **Study Material Categories:** Access syllabus, lab manuals, notes, previous question papers, and video lectures.
- **PDF Viewer:** Open and view PDF study materials within the application.
- **File Upload:** Upload study materials to Firebase Storage.
- **Downloads:** Access the downloads section.
- **Notifications:** Receive application notifications.
- **Additional Sections:** About Us, Contact Us, and Help.

## 🛠️ Technologies Used

- Java
- XML
- Android Studio
- Firebase Authentication
- Firebase Realtime Database
- Firebase Cloud Firestore
- Firebase Storage
- Firebase Cloud Messaging
- Picasso
- AndroidX

## 📱 Application Screenshots

### Login Screen
login-screen.png
![Login Screen](screenshots/login page.png)

## ⚙️ Requirements

- Android Studio
- Android SDK
- JDK compatible with the project configuration
- Firebase project
- Android device or emulator running Android 7.0 (API 24) or above

## 🚀 How to Run the Project

1. Clone this repository:

   ```bash
   git clone YOUR_REPOSITORY_URL
   ```

2. Open the project in Android Studio.

3. Create or select a Firebase project in the Firebase Console.

4. Register your Android application in Firebase using the package name:

   `com.example.rcppstudyresources`

5. Download your Firebase configuration file (`google-services.json`) and place it inside the `app` folder.

6. Enable and configure the Firebase services required by the application.

7. Sync the project with Gradle.

8. Run the application on an Android device or emulator.

## 📂 Project Structure

```text
RCPPStudyResources/
│
├── app/
│   └── src/
│       └── main/
│           ├── java/
│           ├── res/
│           └── AndroidManifest.xml
│
├── gradle/
├── screenshots/
├── .gitignore
├── build.gradle
├── gradle.properties
├── gradlew
├── gradlew.bat
└── settings.gradle
```

## 🔐 Firebase Configuration

The Firebase configuration file is intentionally excluded from this repository.

To run the project, configure your own Firebase project and add its `google-services.json` file inside the `app` directory.

Make sure your Firebase Authentication, Database, Firestore, and Storage services are configured according to the application's requirements. Review Firebase security rules before using the application with real users.


## 📱 Application Screenshots

### Login & Sign Up
![Login Screen](<screenshots/login page.png>)
![Sign Up Screen](<screenshots/sign up page.png>)

### Home & Navigation
![Home Screen](<screenshots/home page.png>)
![More Screen](<screenshots/more .png>)

### Other Features
![Upload Screen](<screenshots/upload page.png>)
![About Us Screen](<screenshots/about us page.png>)

## 🎯 Project Objective

The main objective of RCPP Study Resources is to make academic study materials easier for students to find and access through a simple Android application.

---

**Developed as an academic Android application for R. C. Polytechnic College.**