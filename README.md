# SIMATS Remote System

A high-fidelity prototype/demo application built with a **Native Android (Java/XML)** frontend and a **Python (Flask)** backend. This is a non-functional demonstration model that simulates IoT smart room interactions.

## Project Structure

- `/App frontend`: Native Android application (Java/XML).
- `/Backend`: Python Flask mock server.

## Setup Instructions

### 1. Python Backend Setup

The backend serves the mock JSON data for the rooms and handles fake command execution with realistic simulated delays.

1. Open a terminal and navigate to the `Backend` directory:
   ```bash
   cd Backend
   ```
2. Create and activate a virtual environment:
   ```bash
   python -m venv venv
   # Windows:
   .\venv\Scripts\activate
   # Mac/Linux:
   source venv/bin/activate
   ```
3. Install the dependencies:
   ```bash
   pip install -r requirements.txt
   ```
4. Run the server:
   ```bash
   python app.py
   ```
   The server will start on port 5000 (e.g., `http://0.0.0.0:5000`).

### 2. Android Frontend Setup

1. Open the `/App frontend` folder in **Android Studio**.
2. **CRITICAL CONFIGURATION**: To allow the Android app to connect to your local backend, you must update the IP address.
   - Find your laptop's local IPv4 address on your Wi-Fi network (e.g., `192.168.1.X`).
   - Open `App frontend/app/src/main/java/com/simats/smrnew/Constants.java`.
   - Update `BASE_URL` to match your IP address:
     ```java
     public static final String BASE_URL = "http://192.168.1.X:5000";
     ```
   - *(Note: If you are testing strictly on the Android Emulator, you can use `http://10.0.2.2:5000`)*
3. Sync the project with Gradle files.
4. Run the app on a physical device or emulator.

## Features Included

- **SQLite Database**: Full local database handling for User Registration and Login.
- **Dynamic Profile**: User data populates directly from the DB.
- **Mock IoT Control**: Smooth UI transitions between TV and AC remotes with micro-animations and haptic feedback.
- **Dynamic Dashboard**: Pulls available rooms asynchronously from the Flask backend.
