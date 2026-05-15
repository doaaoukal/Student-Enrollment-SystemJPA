# Student Enrollment System 🎓

A Java desktop application for managing students, courses, and enrollments using JavaFX and JPA.

---

# 📌 Project Overview

The Student Enrollment System is designed to help manage:
- Students
- Courses
- Enrollments

The project was originally built using JDBC and later converted to JPA (Jakarta Persistence API) to simplify database operations and improve code structure.

---

# 🛠 Technologies Used

- Java
- JavaFX
- JPA (Jakarta Persistence API)
- EclipseLink
- MySQL
- Scene Builder

---

# 📂 Project Structure

```bash
StudentEnrollmentSystemJPA
│
├── META-INF
│   └── persistence.xml
│
├── app
│   └── Main.java
│
├── config
│   └── JPAUtil.java
│
├── controllers
│   └── EnrollmentController.java
│
├── dao
│   ├── studentDAO.java
│   ├── coursesDAO.java
│   └── enrollDAO.java
│
├── models
│   ├── student.java
│   ├── courses.java
│   └── enroll.java
│
├── views
│   └── Enrollment.fxml
│
└── styles
    └── EnrollmentStyle.css
```

---

# ⚙️ Features

✅ Add new students  
✅ Update student information  
✅ Delete students  
✅ Manage courses  
✅ Manage enrollments  
✅ JavaFX graphical interface  
✅ Database integration using JPA  

---

# 🗄 Database Configuration

The project uses MySQL database with JPA and EclipseLink provider.

Database settings are configured inside:

```bash
META-INF/persistence.xml
```

---

# 🚀 How to Run

1. Open the project in NetBeans or IntelliJ IDEA.
2. Create a MySQL database.
3. Update database username and password in:

```bash
persistence.xml
```

4. Run:

```bash
Main.java
```

5. The JavaFX interface will open.

---

# 🔄 Why JPA?

The project was converted from JDBC to JPA because JPA:

- Reduces SQL code
- Simplifies CRUD operations
- Improves code organization
- Makes maintenance easier
- Supports object-relational mapping (ORM)

---

# 👩‍💻 Developed By

Doaa Ayman
