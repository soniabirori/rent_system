#  RentEase Management System

RentEase is a Java-based desktop application designed to streamline rental property management. Built using **Java Swing** for the user interface and **MySQL** for backend data storage, the system allows administrators to manage tenants, rental durations, property locations, and payment tracking with ease.

##  Tech Stack
- **Language**: Java  
- **UI Framework**: Swing (NetBeans 8 IDE)  
- **Database**: MySQL  
- **Libraries**: JDBC, JCalendar, javax.mail (optional for notifications)

##  Features
- Record tenant details: name, rental duration, property location, and rent amount  
- Admin dashboard displaying:
  - Total revenue
  - Registered employees
  - Active rentals  
- CRUD operations for tenants and properties  
- Calendar integration for rental dates  
- Clean, intuitive desktop UI built with Swing

##  Folder Structure
- `RentMgtSystemClient26072/` – Client-side UI and logic  
- `RentMgtSystemServer26072/` – Server-side database operations  
- `mysql-connector-java` – JDBC driver for MySQL connectivity  
- `jcalendar-1.4.jar` – Calendar picker for date inputs  
- `javax.mail.jar` – Optional email functionality

##  Setup Instructions
1. Import the project into **NetBeans 8**  
2. Ensure MySQL is running and database schema is configured  
3. Add required `.jar` files to your project libraries  
4. Run the application from `RentMgtSystemClient26072`

##  Status
Project is functional and ready for enhancements such as:
- Authentication system  
- Monthly revenue reports  
- Email notifications for rent due dates
