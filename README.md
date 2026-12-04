# BU Advanced Timetable Management System

## Project Overview

The **BU Advanced Timetable Management System** is a Java-based desktop application developed to help manage and organize the university timetable.

The system provides a simple graphical interface for viewing, adding, editing, deleting, searching, and managing timetable schedules. It also helps identify scheduling conflicts involving lecturers, venues, and time periods.

The application is developed using Java Swing.

## Project Objectives

The main objectives of this project are to:

- Make timetable management easier and more organized.
- Allow users to add, edit, and delete timetable schedules.
- Display timetable information in a structured table.
- Search and filter timetable records.
- Detect scheduling conflicts.
- Save timetable records locally.
- Export timetable data into a CSV file that can be opened with Microsoft Excel.
- Allow users to print the timetable or save it as a PDF through the available system print options.

## Technologies Used

- **Programming Language:** Java
- **Graphical User Interface:** Java Swing
- **Development Environment:** Notepad++ / Java Development Kit (JDK)
- **Data Storage:** Local file storage
- **Export Format:** CSV (Excel-compatible)
- **Printing:** Java Print API

## Main Features

### 1. Dashboard
Displays an overview of the timetable system and provides access to its main functions.

### 2. Timetable Management
Allows users to:
- View timetable schedules.
- Add new timetable records.
- Edit existing records.
- Delete unwanted records.

### 3. Scheduling Conflict Detection
Checks for timetable clashes when a new or edited schedule is submitted. It helps prevent conflicts involving lecturers, venues, and overlapping time periods.

### 4. Search and Filtering
Allows users to search for timetable records and filter information to make schedules easier to find.

### 5. Data Storage
The system saves timetable records locally in a file named `bu_timetable_data.dat`. This allows saved records to remain available when the application is reopened.

### 6. Excel-Compatible Export
Users can export timetable information into CSV format, which can be opened and viewed using Microsoft Excel.

### 7. Printing and PDF
Users can print the timetable using the system print dialog. If a PDF printer is available, such as Microsoft Print to PDF, the timetable can be saved as a PDF document.

## Project Structure

```text
BU-Advanced-Timetable/
│
├── BUAdvancedTimetable.java
├── bu_timetable_data.dat
└── README.md
```

**Note:** The `bu_timetable_data.dat` file is created automatically when the application saves timetable records.

## Requirements

To run this project, you need:

- Java Development Kit (JDK) installed.
- Notepad++ or another Java code editor.
- A computer running Windows, Linux, or macOS with a graphical desktop environment.

## How to Install and Run

### Step 1: Install Java

Install the Java Development Kit (JDK) on your computer.

### Step 2: Open the Project

Open `BUAdvancedTimetable.java` using Notepad++.

### Step 3: Open Command Prompt

Navigate to the folder where you saved the Java file.

Example:

```bash
cd Desktop/BU-Advanced-Timetable
```

### Step 4: Compile the Program

Enter the following command:

```bash
javac BUAdvancedTimetable.java
```

### Step 5: Run the Application

After successful compilation, enter:

```bash
java BUAdvancedTimetable
```

The timetable management application should open.

## How to Use the System

1. Launch the application.
2. Use the dashboard to access the timetable management features.
3. View the existing timetable records.
4. Add a new schedule by entering the required timetable information.
5. Select an existing record to edit or delete it.
6. Use the search and filtering options to locate specific schedules.
7. Export timetable records as a CSV file when required.
8. Use the print option to print the timetable or save it as a PDF.

## Data Management

The application uses local file storage to save timetable information.

The saved data is stored in:

`bu_timetable_data.dat`

Keep this file in the application's working folder to retain previously saved timetable records.

## Limitations

- The current version uses local file storage rather than a MySQL database.
- Excel export produces a CSV file rather than a native `.xlsx` workbook.
- PDF output depends on the available system printing options.
- The application is designed as a desktop application and requires a graphical environment.

## Future Improvements

Possible future improvements include:

- Connecting the system to a MySQL database.
- Adding user login and administrator access.
- Generating native Excel and PDF reports.
- Adding more advanced timetable conflict detection.
- Supporting multiple departments and academic sessions.
- Improving timetable visualization and reporting.

## Conclusion

The BU Advanced Timetable Management System provides a computerized approach to organizing and managing university timetable schedules. It reduces the difficulty of handling timetable records manually and provides useful features for schedule management, searching, conflict checking, data storage, and exporting.

The project demonstrates the use of Java programming and graphical user interface development to solve a practical timetable scheduling problem.
