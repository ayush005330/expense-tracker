# Expense Tracker

A simple Java-based Expense Tracker application that helps users manage their daily expenses using SQLite.

## Features

- Add new expenses
- View all recorded expenses
- Update existing expenses
- Delete expenses
- Calculate total expenses
- Store expense records in an SQLite database

## Technologies Used

- Java
- JDBC
- SQLite
- Maven

## Project Structure

```text
expense-tracker/
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── expensetracker/
│                   ├── DBConnection.java
│                   ├── ExpenseDAO.java
│                   ├── ExpenseTable.java
│                   └── Main.java
├── pom.xml
└── .gitignore
```

## How to Run

1. Clone this repository.
2. Open the project in Eclipse or another Java IDE.
3. Make sure Java and Maven are installed.
4. Build the project using Maven.
5. Run `Main.java`.
6. Follow the console menu to manage expenses.

## Database

The application uses SQLite to store expense records. The database file is generated locally when the application runs.

## Author

**Ayush Jaunpurkar**

- GitHub: https://github.com/ayush005330
- LinkedIn: https://www.linkedin.com/in/ayush-jaunpurkar-11b59b372/
- Email: djaunpurkar@gmail.com
