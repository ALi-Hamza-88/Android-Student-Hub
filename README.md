# Android Student Hub

An Android Student Management application developed as part of an Open-Ended Mobile Application Development Lab. The project demonstrates RecyclerView implementation, SQLite database integration, CRUD operations, student search functionality, and Light/Dark theme support.

## Project Overview

Student Hub is a simple Android application that allows users to manage student records through an organized and user-friendly interface. The application displays student information using RecyclerView and stores records locally using the native Android SQLite database.

## Features

- **Student Listing:** Display all student records using RecyclerView.
- **Add Student:** Add new student records.
- **Edit Student:** Update existing student information.
- **Delete Student:** Remove student records.
- **Search Students:** Search and find students from the list.
- **Light Theme:** Clean white interface.
- **Dark Theme:** Dark interface for comfortable viewing.
- **Local Database:** Store student records using SQLite.
- **Data Persistence:** Maintain student records locally between application sessions.

## Technologies Used

- Android Studio
- Java
- XML Layouts
- RecyclerView
- RecyclerView Adapter
- ViewHolder Pattern
- SQLite Database
- SQLiteOpenHelper
- SharedPreferences (for theme preference, if implemented)

## Backend & Storage Overview

The application uses the native Android SQLite database for local data storage and management.

| Component | Implementation |
|---|---|
| Database Engine | Native Android SQLite |
| Database Helper | SQLiteOpenHelper |
| Database File | `StudentHub.db` |
| Database Version | 2 |
| Database Class | `DatabaseHelper.java` |
| Storage Type | Local Device Storage |

### Database Management

The `DatabaseHelper.java` class manages database creation, database versioning, and student record operations using SQLiteOpenHelper.

## App Screenshots

### Light Theme

![Student Hub Light Theme](screenshots/light-theme.jpeg)

### Dark Theme

![Student Hub Dark Theme](screenshots/dark-theme.jpeg)

### Add Student

![Add Student](screenshots/add-student.jpeg)

### Edit Student

![Edit Student](screenshots/edit-student.jpeg)

### Search Student

![Search Student](screenshots/search-student.jpeg)

## Main Concepts Demonstrated

1. Implementing RecyclerView in Android.
2. Creating and using RecyclerView Adapter.
3. Understanding the ViewHolder Pattern.
4. Performing CRUD operations.
5. Integrating SQLite database with Android.
6. Managing local application data.
7. Implementing Light and Dark themes.
8. Creating user-friendly XML layouts.
9. Implementing student search functionality.

## Project Purpose

The main purpose of this project is to gain practical experience with RecyclerView and understand how dynamic lists work in Android applications. It also provides hands-on experience with local database management, student record operations, and UI theme customization.

## Project Type

**Open-Ended Lab – Mobile Application Development**
