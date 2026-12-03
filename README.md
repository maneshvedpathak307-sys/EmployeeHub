# 👨‍💼 EmployeeHub - Employee Management System

A modern full-stack **Employee Management System** that helps organizations manage employees, departments, designations, attendance, leave requests, payroll, notifications, reports, and analytics through a centralized web application.

The system provides separate modules for **Admin** and **Employee** users with secure JWT-based authentication and role-based access.

---

## 🌐 Live Project

[EmployeeHub](https://mv-employee.vercel.app)

---

## 🚀 Project Overview

The Employee Management System provides an easy-to-use platform for managing employee-related activities in an organization.

Administrators can manage employees, departments, designations, attendance, leave requests, payroll, notifications, reports, and analytics.

Employees can log in to their account, view their dashboard, manage their profile, mark attendance, apply for leave, view payroll information, and receive notifications.

The application follows a role-based architecture with separate **Admin** and **Employee** portals.

---

## ✨ Features

### 🔐 Authentication

- Admin Login
- Employee Login
- JWT Authentication
- Role-Based Authentication
- Forgot Password
- Password Reset
- Secure API Access
- Token-Based Authorization
- Logout

---

# 👨‍💼 Admin Module

The Admin module provides complete control over employee management and organizational operations.

## 📊 Admin Dashboard

- Total Employees
- Total Departments
- Total Designations
- Attendance Overview
- Leave Request Overview
- Payroll Overview
- Notifications
- Reports
- Analytics

---

## 👥 Employee Management

Admin can:

- Add Employee
- View Employees
- Search Employees
- Edit Employee
- Delete Employee
- View Employee Details
- Upload Employee Photo
- Crop Employee Photo
- Assign Department
- Assign Designation
- Manage Employee Status

---

## 🏢 Department Management

Admin can:

- Add Department
- View Departments
- Edit Department
- Delete Department
- Add Department Description

---

## 👔 Designation Management

Admin can:

- Add Designation
- View Designations
- Edit Designation
- Delete Designation
- Add Designation Description

---

## 📅 Attendance Management

Admin can:

- View Employee Attendance
- View Attendance Records
- Track Present Employees
- Track Absent Employees
- Manage Attendance Information

---

## 📋 Leave Management

Admin can:

- View Leave Requests
- View Employee Leave Applications
- Approve Leave Requests
- Reject Leave Requests
- Manage Leave Status

---

## 💰 Payroll Management

Admin can:

- Add Payroll
- View Payroll
- Edit Payroll
- Delete Payroll
- Manage Basic Salary
- Manage Allowances
- Manage Deductions
- Calculate Net Salary
- View Employee Payroll

---

## 🔔 Notification Management

Admin can:

- Create Notifications
- Send Notifications
- View Notifications
- Manage Employee Notifications

---

## 📄 Reports

Admin can:

- Generate Reports
- View Employee Reports
- View Attendance Reports
- View Leave Reports
- View Payroll Reports
- View Summary Information

---

## 📈 Analytics

Admin can view:

- Employee Analytics
- Attendance Analytics
- Leave Analytics
- Payroll Analytics
- Department Analytics
- Dashboard Statistics

---

# 👤 Employee Module

Employees have a separate employee portal to manage their own information and activities.

## 📊 Employee Dashboard

Employees can view:

- Today's Attendance
- Leave Balance
- Upcoming Holidays
- Latest Salary
- Notifications
- Profile Information

---

## 👤 Employee Profile

Employees can:

- View Profile
- View Personal Information
- View Department
- View Designation
- View Joining Date
- View Employee Status
- View Employee Photo

---

## 📅 Employee Attendance

Employees can:

- Mark Attendance
- View Today's Attendance
- View Attendance Information

---

## 📝 Leave Management

Employees can:

- Apply for Leave
- View Leave Requests
- View Leave Status
- View Leave Balance

---

## 💰 Employee Payroll

Employees can:

- View Salary Information
- View Basic Salary
- View Allowances
- View Deductions
- View Net Salary
- View Payroll History

---

## 🔔 Employee Notifications

Employees can:

- View Notifications
- Read Notifications
- View Important Announcements

---

# 🔄 Application Flow

The complete application flow is:

```text
Login Page
    ↓
Authentication
    ↓
Check User Role
    ↓
    ├── ADMIN
    │     ↓
    │   Admin Dashboard
    │     ↓
    │   ├── Employees
    │   ├── Departments
    │   ├── Designations
    │   ├── Attendance
    │   ├── Leave Requests
    │   ├── Payroll
    │   ├── Notifications
    │   ├── Reports
    │   └── Analytics
    │
    └── EMPLOYEE
          ↓
        Employee Dashboard
          ↓
        ├── Profile
        ├── Attendance
        ├── Apply Leave
        ├── My Leaves
        ├── Payroll
        └── Notifications
```

---

# 🏗️ Project Architecture

The Employee Management System is developed using a full-stack architecture.

```text
Employee Management System
│
├── Frontend
│   └── React JS
│
├── Backend
│   └── Spring Boot
│
└── Database
    └── MySQL
```

The application uses a REST API architecture for communication between the React frontend and Spring Boot backend.

---

# 🛠️ Technology Stack

## Frontend

- React JS
- JavaScript
- HTML5
- CSS3
- Bootstrap
- Axios
- React Router
- React Icons

## Backend

- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- Spring Security
- JWT Authentication
- Maven
- REST API

## Database

- MySQL

## Development Tools

- Visual Studio Code
- Eclipse / Spring Tool Suite
- Postman
- MySQL
- Git
- GitHub

---

# 📂 Project Structure

```text
Employee-Management-System/
│
├── backend/
│   ├── pom.xml
│   ├── mvnw
│   ├── mvnw.cmd
│   │
│   └── src/
│       ├── main/
│       │   ├── java/
│       │   │   └── com/ems/
│       │   │       ├── config/
│       │   │       ├── controller/
│       │   │       ├── dto/
│       │   │       ├── entity/
│       │   │       ├── repository/
│       │   │       ├── security/
│       │   │       ├── service/
│       │   │       └── service/impl/
│       │   │
│       │   └── resources/
│       │       └── application.properties
│       │
│       └── test/
│
├── frontend/
│   ├── public/
│   ├── src/
│   │   ├── components/
│   │   ├── pages/
│   │   ├── services/
│   │   └── ...
│   ├── package.json
│   └── package-lock.json
│
├── screenshots/
│   ├── 01-Login.jpeg
│   ├── 02-Forgot_Password.jpeg
│   ├── 03-admin_dashboard.jpeg
│   ├── 04-admin_employees.jpeg
│   ├── 05-admin_departments.jpeg
│   ├── 06-admin_designations.jpeg
│   ├── 07-admin_attendance.jpeg
│   ├── 08-admin_leavelist.jpeg
│   ├── 09-admin_payroll.jpeg
│   ├── 10-admin_notifications.jpeg
│   ├── 11-admin_reports.jpeg
│   ├── 12-admin_analytics.jpeg
│   ├── 13-employee_dashboard.jpeg
│   ├── 14-employee_profile.jpeg
│   ├── 15-employee_attendance.jpeg
│   ├── 16-employee_applyleave.jpeg
│   ├── 17-employee-myleave.jpeg
│   ├── 18-employee-payroll.jpeg
│   └── 19-employee_notifications.jpeg
│
├── .gitignore
└── README.md
```

---

# 🗄️ Database

The application uses **MySQL** to store employee and organization information.

## Main Tables

```text
users
roles
employees
departments
designations
attendance
leave_requests
payroll
salary_slips
notifications
```

## Database Relationship

```text
User
 │
 └── Role
      │
      └── Employee
            │
            ├── Department
            ├── Designation
            ├── Attendance
            ├── Leave Requests
            ├── Payroll
            ├── Salary Slips
            └── Notifications
```

---

# 🔌 Backend API

## Base URL

```text
http://localhost:8080/api
```

---

## 🔐 Authentication

```text
POST /auth/register
POST /auth/login
POST /auth/forgot-password
POST /auth/reset-password
```

---

## 👥 Employee Management

```text
GET    /admin/employees
GET    /admin/employees/{id}
POST   /admin/employees
PUT    /admin/employees/{id}
DELETE /admin/employees/{id}
POST   /admin/employees/{id}/upload-photo
```

---

## 🏢 Department Management

```text
GET    /admin/departments
GET    /admin/departments/{id}
POST   /admin/departments
PUT    /admin/departments/{id}
DELETE /admin/departments/{id}
```

---

## 👔 Designation Management

```text
GET    /admin/designations
GET    /admin/designations/{id}
POST   /admin/designations
PUT    /admin/designations/{id}
DELETE /admin/designations/{id}
```

---

## 📅 Attendance

```text
GET  /admin/attendance
POST /admin/attendance
PUT  /admin/attendance/{id}

GET  /employee/attendance/today/{employeeId}
POST /employee/attendance
```

---

## 📋 Leave Management

```text
GET  /admin/leaves
PUT  /admin/leaves/{id}/approve
PUT  /admin/leaves/{id}/reject

POST /employee/leaves
GET  /employee/leaves/{employeeId}
GET  /employee/leaves/balance/{employeeId}
```

---

## 💰 Payroll

```text
GET    /admin/payroll
GET    /admin/payroll/{id}
POST   /admin/payroll
PUT    /admin/payroll/{id}
DELETE /admin/payroll/{id}

GET    /employee/payroll/{employeeId}
```

---

## 🔔 Notifications

```text
POST /admin/notifications
GET  /admin/notifications

GET  /employee/notifications/{employeeId}
PUT  /employee/notifications/read/{id}
```

---

## 📄 Reports

```text
GET /admin/reports
GET /admin/reports/summary
```

---

## 📈 Analytics

```text
GET /admin/analytics
GET /admin/analytics/attendance
GET /admin/analytics/leave
GET /admin/analytics/payroll
GET /admin/analytics/department
```

> API endpoints may vary depending on the controller implementation and application configuration.

---

# 🔐 JWT Authentication Flow

The application uses JWT-based authentication for securing APIs.

```text
User Login
    ↓
Frontend Sends Username + Password
    ↓
Backend Validates Credentials
    ↓
Spring Security Authentication
    ↓
JWT Token Generated
    ↓
Frontend Receives JWT Token
    ↓
Token Stored in Frontend
    ↓
Token Added to API Requests
    ↓
JWT Authentication Filter
    ↓
Token Validated
    ↓
User Role Identified
    ↓
Protected API Access
```

---

# 👥 Role-Based Access

The system provides different access levels based on user roles.

## ADMIN

Admin can access:

```text
Dashboard
Employees
Departments
Designations
Attendance
Leave Requests
Payroll
Notifications
Reports
Analytics
```

## EMPLOYEE

Employee can access:

```text
Dashboard
Profile
Attendance
Apply Leave
My Leaves
Payroll
Notifications
```

---

# 💵 Payroll Calculation

The system calculates employee net salary using:

```text
Net Salary = Basic Salary + Allowances - Deductions
```

### Example

```text
Basic Salary = ₹40,000
Allowances   = ₹5,000
Deductions   = ₹2,000

Net Salary   = ₹43,000
```

---

# 📸 Employee Photo Management

The Admin can upload employee photos.

The system provides:

```text
Select Image
     ↓
Image Crop
     ↓
Preview Cropped Image
     ↓
Upload Image
     ↓
Employee Profile
```

---

# ▶️ How to Run the Project

## 1. Clone the Repository

```bash
git clone <your-github-repository-url>
cd Employee-Management-System
```

---

## 2. Configure MySQL

Create the database:

```sql
CREATE DATABASE employee_management_system;
```

Configure your MySQL username, password, and database details in:

```text
backend/src/main/resources/application.properties
```

Example:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/employee_management_system
spring.datasource.username=root
spring.datasource.password=your_password
```

---

## 3. Run Backend

Open a terminal in the project root:

```bash
cd backend
```

Run the Spring Boot application:

```bash
mvn spring-boot:run
```

The backend will run on:

```text
http://localhost:8080
```

---

## 4. Run Frontend

Open another terminal:

```bash
cd frontend
```

Install dependencies:

```bash
npm install
```

Start the React application:

```bash
npm start
```

The frontend will run on:

```text
http://localhost:3000
```

---

# 📸 Project Screenshots

## 1. Home Page

![Home Page](./screenshots/01-Home_Page.jpeg)

---

## 2. Login Page

![Login Page](./screenshots/02-Login_Page.jpeg)

---

## 3. Forgot Password

![Forgot Password](./screenshots/03-Forgot_Password.jpeg)

---

## 4. Admin Dashboard

![Admin Dashboard](./screenshots/04-Admin_Dashboard.jpeg)

---

## 5. Admin Employee Management

![Admin Employees](./screenshots/05-Admin_Employees.jpeg)

---

## 6. Admin Department Management

![Admin Departments](./screenshots/06-Admin_Departments.jpeg)

---

## 7. Admin Designation Management

![Admin Designations](./screenshots/07-Admin_Designations.jpeg)

---

## 8. Admin Attendance

![Admin Attendance](./screenshots/08-Admin_Attendance.jpeg)

---

## 9. Admin Leave Requests

![Admin Leave Requests](./screenshots/09-Admin_Leave-Request.jpeg)

---

## 10. Admin Payroll

![Admin Payroll](./screenshots/10-Admin_Payroll.jpeg)

---

## 11. Admin Salary Slip

![Admin Salary Slip](./screenshots/11-Admin_Salary-Slip.jpeg)

---

## 12. Admin Notifications

![Admin Notifications](./screenshots/12-Admin_Notifications.jpeg)

---

## 13. Admin Reports

![Admin Reports](./screenshots/13-Admin_Reports.jpeg)

---

## 14. Report PDF

![Report PDF](./screenshots/14-Report_Pdf.jpeg)

---

## 15. Admin Analytics

![Admin Analytics](./screenshots/15-Admin_Analytics.jpeg)

---

## 16. Employee Dashboard

![Employee Dashboard](./screenshots/16-Employee_Dashboard.jpeg)

---

## 17. Employee Profile

![Employee Profile](./screenshots/17-Employee_Profile.jpeg)

---

## 18. Employee Attendance

![Employee Attendance](./screenshots/18-Employee_Attendance.jpeg)

---

## 19. Employee Apply Leave

![Employee Apply Leave](./screenshots/19-Employee_Apply-Leave.jpeg)

---

## 20. Employee My Leaves

![Employee My Leaves](./screenshots/20-Employee_Leave.jpeg)

---

## 21. Employee Payroll

![Employee Payroll](./screenshots/21-Employee_Payroll.jpeg)

---

## 22. Employee Salary Slip

![Employee Salary Slip](./screenshots/22-Salary_Slip.jpeg)

---

## 23. Employee Notifications

![Employee Notifications](./screenshots/23-Employee_Notifications.jpeg)
---

# 🎯 Future Enhancements

- Employee Self-Service Portal Improvements
- Advanced Attendance Reports
- Monthly Payroll Automation
- Salary Slip PDF Generation
- Email Notifications
- Email-Based Password Reset
- Employee Performance Management
- Employee Document Management
- Advanced Search and Filtering
- Export Reports to Excel
- Export Reports to PDF
- Real-Time Notifications
- Organization Holiday Management
- Advanced Dashboard Analytics
- Cloud Deployment

---

# 👨‍💻 Author

**Manesh Vedpathak**

Full Stack Employee Management System

**React JS + Spring Boot + MySQL**

---

# ⭐ Project

If you find this project useful, consider giving it a star on GitHub.