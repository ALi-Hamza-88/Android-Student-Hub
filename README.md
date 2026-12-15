# Android Student Hub

An Android application developed as part of an Open-Ended Mobile App Development Lab to demonstrate RecyclerView implementation, local database management, and Android UI customization.

## Features

- **Student Listing:** Display student records using RecyclerView.
- **Add Students:** Add new student records.
- **Edit Students:** Update existing student information.
- **Delete Students:** Remove student records.
- **Search Students:** Find students from the list.
- **Light & Dark Themes:** Switch between white (light) and dark interfaces.
- **Local Database:** Store and manage student records using SQLite.

## Technologies Used

- Android Studio
- Java
- XML Layouts
- RecyclerView
- RecyclerView Adapter
- ViewHolder Pattern
- SQLite Database
- SQLiteOpenHelper
- SharedPreferences (if used for theme preference)

## Backend & Storage Overview

| Component | Implementation |
|---|---|
| Database Engine | Native Android SQLite |
| Database Helper | SQLiteOpenHelper |
| Database File | `StudentHub.db` |
| Database Version | 2 |
| Database Class | `DatabaseHelper.java` |

The application uses SQLiteOpenHelper to create, manage, and maintain the local StudentHub database.

## Main Concepts Demonstrated

- RecyclerView implementation
- RecyclerView Adapter and ViewHolder
- CRUD operations (Create, Read, Update, Delete)
- SQLite database integration
- Student search functionality
- Light and Dark theme implementation
- Android activity and XML layout management

## Project Purpose

The purpose of this project is to gain practical experience with RecyclerView, displaying dynamic lists, managing student records through a local SQLite database, and implementing different UI themes in Android applications.

## Project Type

Open-Ended Lab – Mobile App Development
