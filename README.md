# Contact Management System (Core Java)

[![Java CI](https://github.com/vikasmishra47/Contact-Management-System/actions/workflows/ci.yml/badge.svg)](https://github.com/vikasmishra47/Contact-Management-System/actions/workflows/ci.yml)
[![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?logo=openjdk&logoColor=white)](https://adoptium.net/)
[![OOP](https://img.shields.io/badge/Design-OOP%20%26%20Collections-007396?logo=java&logoColor=white)](https://docs.oracle.com/en/java/)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)

A **console-based Contact Management System** built using **Core Java and Object-Oriented Programming (OOP)** principles. It supports adding, searching (by name or phone), deleting, and viewing contacts with case-insensitive duplicate prevention.

---

## Class Diagram

```mermaid
classDiagram
    class Main {
        +main(String[] args) void
    }
    class ContactManager {
        -ArrayList~Contact~ contacts
        +addContact(Contact contact) void
        +searchByName(String name) void
        +searchByPhone(String phone) void
        +deleteContact(String name) void
        +viewContacts() void
    }
    class Contact {
        -String name
        -String phone
        -String email
        +Contact(String name, String phone, String email)
        +getName() String
        +getPhone() String
        +displayContact() void
    }

    Main --> ContactManager : invokes menu actions
    ContactManager "1" *-- "0..*" Contact : manages
```

## Application Flow

```mermaid
flowchart LR
    START(["Main Menu Loop"]) --> CHOICE{"User Choice (1-6)"}
    CHOICE -->|"1. Add"| DUP{"Duplicate Name<br/>or Phone?"}
    DUP -->|"Yes"| ERR["Reject & Warn User"]
    DUP -->|"No"| SAVE["Add to ArrayList"]
    CHOICE -->|"2. Search Name"| S1["Case-Insensitive Match"]
    CHOICE -->|"3. Search Phone"| S2["Exact Phone Match"]
    CHOICE -->|"4. Delete"| DEL["Remove Matching Contact"]
    CHOICE -->|"5. View All"| LIST["Print All Contacts"]
    CHOICE -->|"6. Exit"| EXIT(["Close Scanner & Exit"])
```

---

## Features

- Add new contacts with name, phone number, and email
- Duplicate prevention across both contact name (case-insensitive) and phone number
- Search contacts by **name** or **phone number**
- Delete contacts by name
- View all stored contacts in formatted console output

---

## Technologies Used

- **Java (Core Java 17+)**
- **OOP Principles:** Encapsulation (`Contact` model) and separation of concerns (`Main` UI vs `ContactManager` service)
- **Java Collections:** `ArrayList<Contact>` with `removeIf` predicate filtering
- **`java.util.Scanner`** for interactive CLI input

---

## Project Structure

```text
Contact-Management-System/
├── .github/workflows/ci.yml
├── Contact-Management-System-main/
│   ├── Contact.java          # Contact entity & display formatting
│   ├── ContactManager.java   # CRUD & duplicate validation logic
│   └── Main.java             # Menu-driven CLI entry point
├── .gitignore
├── LICENSE
└── README.md
```

---

## How to Run

1. **Clone the repository**
   ```bash
   git clone https://github.com/vikasmishra47/Contact-Management-System.git
   cd Contact-Management-System/Contact-Management-System-main
   ```

2. **Compile the Java source files**
   ```bash
   javac *.java
   ```

3. **Run the application**
   ```bash
   java Main
   ```

---

## Sample CLI Menu

```text
--- Contact Management System ---
1. Add Contact
2. Search by Name
3. Search by Phone
4. Delete Contact
5. View All Contacts
6. Exit
Choose option:
```

---

## Future Enhancements

- Persist contacts to JSON/CSV or a relational database (PostgreSQL / MySQL via JDBC)
- Add contact update/edit capability and search by email
- Add JUnit 5 unit tests for `ContactManager` operations

---

## License

This project is licensed under the [MIT License](LICENSE).
