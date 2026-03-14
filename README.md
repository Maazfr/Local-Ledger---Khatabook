# KhataBook Local – Offline Ledger Management System

## Overview

KhataBook Local is a **desktop-based ledger management application** built using **Java AWT and Swing**. It allows users to record and manage **credit and debit transactions locally on their computer**, providing a simple digital alternative to traditional paper-based account books.

The application is designed for individuals and small businesses who want to keep track of financial transactions **without relying on cloud services or internet connectivity**. All data is stored locally, ensuring privacy and quick access to records.

---

## Features

* **Add Transactions** – Record credit or debit entries easily.
* **Edit Entries** – Modify existing transaction details when needed.
* **Delete Transactions** – Remove incorrect or unwanted records.
* **Real-Time Net Balance Calculation** – Automatically updates the total balance based on all transactions.
* **Search Functionality** – Quickly find specific entries in the ledger.
* **User-Friendly Interface** – Built with Java Swing to provide a clean and simple desktop GUI.
* **Local Data Storage** – All data remains on the user’s system for privacy and offline access.

---

## Technologies Used

* **Java**
* **Java AWT**
* **Java Swing**
* **Event-driven programming**

---

## Application Interface

The application provides a dashboard that displays:

* Net balance summary
* Transaction table with details such as ID, Name, Amount, Type, and Date
* A transaction management panel for adding, editing, and deleting records

---

## How It Works

1. Enter the **customer name and transaction amount**.
2. Select the **transaction type** (Credit or Debit).
3. Click **Add Entry** to save the transaction.
4. The ledger table updates automatically and recalculates the **net balance**.
5. Use the **search bar** to quickly locate transactions.

---

## Getting Started

### Prerequisites

* Java JDK 8 or higher
* A Java IDE such as IntelliJ IDEA, Eclipse, or VS Code

### Running the Application

1. Clone the repository

```bash
git clone https://github.com/yourusername/khatabook-local.git
```

2. Open the project in your preferred Java IDE.

3. Compile and run the main Java file to start the application.

---

## Future Improvements

* Customer-wise ledger management
* Data persistence using SQLite or a local database
* Export ledger data to CSV
* Backup and restore functionality
* Graphical financial reports

---

## Author

**Maaz Khan**
B.Tech CSE Student | Java Developer

---

## License

This project is open-source and available for educational and personal use.
