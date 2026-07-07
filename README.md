# Study Tracker Web

This project modernizes the console-based Java study tracker into a full-stack web app:

- Java backend with JDBC and MySQL
- React dashboard for students
- CSV export, summary cards, editable logs, and responsive charts

## Project Layout

- `backend/` - Java HTTP API and MySQL integration
- `frontend/` - React UI built with Vite

## Backend Setup

1. Create the database and table using the SQL from your original project:

```sql
CREATE DATABASE StudyTrackerDB;

USE StudyTrackerDB;

CREATE TABLE StudyLogs (
    id INT AUTO_INCREMENT PRIMARY KEY,
    log_date DATE,
    subject VARCHAR(255),
    duration DOUBLE,
    description TEXT
);
```

2. Update the connection variables if needed:

- `STUDYTRACKER_DB_URL`
- `STUDYTRACKER_DB_USER`
- `STUDYTRACKER_DB_PASS`

3. Start the API:

```bash
cd backend
./run.sh
```

The API runs on `http://localhost:8080`.

The backend is verified with a plain `javac` flow and the bundled MySQL connector jar in `backend/lib/`, so you do not need Maven installed.

## Frontend Setup

```bash
cd frontend
npm install
npm run dev
```

The dashboard runs on `http://localhost:5173` and talks to the Java API through a Vite proxy.

To create a production build:

```bash
npm run build
```

## Features

- Add, edit, and delete study logs
- View total hours, top subject, and activity trends
- Export all records to CSV
- Search and sort the log table
- Dark jewel-tone interface optimized for students
