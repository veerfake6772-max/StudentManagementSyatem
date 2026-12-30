# Student Management System

A Java-based Student Management System designed to manage student information using a MySQL database.

## 🚀 Project Overview

The Student Management System is a desktop/application project developed using Java and MySQL. It maintains student records and stores user account information in a database.

## 🛠️ Technologies Used

- **Programming Language:** Java
- **Database:** MySQL
- **IDE:** Eclipse
- **Database Management:** MySQL Workbench / phpMyAdmin

## 🗄️ Database Structure

The project uses a MySQL database with the following tables:

### 1. Students
Stores student information.

| Column | Description |
|---|---|
| student_id | Unique student ID |
| name | Student name |
| email | Student email |
| course | Enrolled course |
| phone | Contact number |
| enrollment_date | Enrollment date |

### 2. Users
Stores user account information.

| Column | Description |
|---|---|
| user_id | Unique user ID |
| username | Username |
| email | User email |
| password_hash | Hashed password |

## ⚙️ Installation & Setup

Follow these steps to run the project locally.

### 1. Clone the Repository

```bash
git clone https://github.com/veerfake6772-max/StudentManagementSyatem.git
```

### 2. Import into Eclipse

1. Open Eclipse IDE.
2. Select **File → Import**.
3. Choose **Existing Projects into Workspace**.
4. Browse to the cloned project folder.
5. Click Finish.

### 3. Configure the Database

1. Start your MySQL server.
2. Open MySQL Workbench or phpMyAdmin.
3. Create a database for the project.
4. Import the `student_management.sql` file.
5. Configure your database connection details in the Java source code if required.

### 4. Run the Project

1. Open the project in Eclipse.
2. Locate the Java class containing the `main()` method.
3. Right-click the class.
4. Select **Run As → Java Application**.

## 📂 Project Structure

```text
StudentManagementSyatem/
│
├── src/                    # Java source code
│
├── student_management.sql  # Database SQL file
│
├── .project                # Eclipse project configuration
├── .classpath              # Eclipse classpath configuration
└── README.md               # Project documentation
```

## 🎯 Project Objective

The objective of this project is to apply Java programming and database management concepts to develop a student information management application.

## 👨‍💻 Author

**Veeresh**

GitHub: https://github.com/veerfake6772-max

---

⭐ If you find this project useful, feel free to explore the repository!
