# 📇 Contact Management System (Java)

A **console-based Contact Management System** built using **Core Java and OOP principles**.  
This project allows users to **add, search, delete, and view contacts**, with **duplicate prevention** and **search by phone number** support.

---

## 🚀 Features

- ➕ Add new contacts  
- 🔍 Search contacts by **name**
- 📱 Search contacts by **phone number**
- ❌ Delete contacts
- 📋 View all contacts
- 🚫 Prevent duplicate contacts (by name or phone)
- 🧠 Clean OOP-based design

---

## 🛠️ Technologies Used

- Java (Core Java)
- Object-Oriented Programming (OOP)
- ArrayList
- Scanner for user input

---

## 📂 Project Structure

```
Contact-Management-System/
│
├── Contact.java
├── ContactManager.java
├── Main.java
└── README.md
```

---

## 🧾 Class Description

### 🔹 Contact.java
- Stores contact details (name, phone, email)
- Getter methods for name and phone
- Displays contact information

### 🔹 ContactManager.java
- Manages contacts using `ArrayList`
- Prevents duplicate contacts
- Supports:
  - Add contact
  - Search by name
  - Search by phone
  - Delete contact
  - View all contacts

### 🔹 Main.java
- Menu-driven console application
- Handles user input
- Interacts with ContactManager

---

## 🧪 Sample Menu

```
--- Contact Management System ---

1. Add Contact
2. Search by Name
3. Search by Phone
4. Delete Contact
5. View All Contacts
6. Exit

```

---

## 🧠 What You’ve Learned (Interview Ready)

- Duplicate data handling
- Searching using multiple fields
- Working with ArrayList
- OOP principles (Encapsulation & Separation of Concerns)
- Real-world contact validation

---

## ▶️ How to Run

1. Clone the repository  
   ```bash
   git clone https://github.com/your-username/contact-management-system.git
   ```
2. Compile the Java files
  ```bash
  javac *.java
  ```

3. Run the program
```bash
  java Main
```
---

## 🌱 Future Enhancements

1. Store contacts in file or database
2. Update contact details
3. Search by email
