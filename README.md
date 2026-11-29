Inventory Flow — Shipment Management Portal

A three-tier distributed web application designed to manage suppliers, parts, jobs, and shipment records through a centralized relational database. Built using Java Servlets, JSP, JDBC, Apache Tomcat, and MySQL, the application provides role-based authentication, database management, automated business logic, and stored-procedure-driven reporting.

Overview

Inventory Flow is a web-based database management system that allows users with different access levels to interact with a centralized inventory and shipment database.

The application follows a three-tier architecture, separating the presentation layer, application logic, and database storage. Users authenticate through a centralized login system and are redirected to role-specific interfaces based on their assigned permissions.

Tech Stack
Category	Technologies
Programming Language	Java
Frontend	HTML, JSP
Backend	Java Servlets
Database	MySQL
Database Connectivity	JDBC
Application Server	Apache Tomcat 10.1.18+
Database Tools	MySQL Workbench
SQL Interfaces	Statement, PreparedStatement, CallableStatement
System Architecture

The application implements a three-tier distributed architecture.

text
                 Client Browser
                       |
                       v
              Presentation Layer
                  HTML / JSP
                       |
                       v
              Application Layer
               Apache Tomcat
                 Java Servlets
                       |
                       v
                JDBC Connectivity
                       |
                       v
                 Database Layer
                  MySQL Server
                  /          \
                 v            v
            project4DB   credentialsDB
                 |
          Stored Procedures

1. Presentation Layer
HTML-based authentication interface.
JSP interfaces for root, client, data-entry, and accountant users.
Dynamic display of SQL query results, database errors, and reports.
2. Application Layer
Java Servlets process user requests and communicate with MySQL.
Authentication and role-specific request handling.
Server-side business logic for shipment-related supplier status updates.
JDBC interfaces for executing SQL statements and stored procedures.
3. Database Layer
MySQL relational database for persistent data storage.
Foreign key constraints to enforce referential integrity.
Dedicated credentials database for user authentication.
Stored procedures for accountant reporting operations.
Key Features
1. Role-Based Authentication and Authorization

Implemented centralized user authentication using Java Servlets and a dedicated MySQL credentials database.

The application supports four user roles:

User Role	Access and Functionality
Root User	Executes SQL commands with administrative database privileges
Client User	Executes SQL commands with restricted, read-only database privileges
Data Entry User	Inserts and updates records through structured web forms
Accountant User	Executes predefined reports through MySQL stored procedures

Users are authenticated against the usercredentials table in credentialsDB and redirected to the appropriate JSP interface.

Database permissions are enforced through MySQL user accounts and privileges.

2. SQL Command Execution

Developed dedicated SQL execution interfaces for root and client users.

Features include:

Execution of SQL queries and supported modification commands.
Dynamic display of database query results.
Handling and display of MySQL execution errors.
Database-level access control based on user privileges.
Interactive command execution through JSP forms.
3. Structured Data Entry

Developed dedicated JSP forms for entering records into four relational database tables:

Suppliers: Supplier identification, name, status, and location.
Parts: Part identification, name, color, weight, and location.
Jobs: Job identification, name, worker count, and location.
Shipments: Supplier, part, job, and shipment quantity relationships.

Implemented Java Servlets using JDBC PreparedStatement to process form submissions and execute parameterized SQL statements.

MySQL foreign key constraints enforce referential integrity and prevent shipment records from referencing nonexistent suppliers, parts, or jobs.

4. Automated Business Logic

Implemented server-side business logic within Java Servlets to automatically update supplier statuses based on shipment quantities.

Detects shipment insertions and qualifying quantity updates.
Increments supplier status by 5 when the specified shipment quantity conditions are satisfied.
Evaluates shipment records to identify qualifying suppliers.
Implements business logic in the application tier rather than relying on database triggers.
5. Stored Procedure-Based Reporting

Developed an accountant interface that allows users to select and execute predefined database reports.

Created and integrated MySQL stored procedures.
Used JDBC CallableStatement to invoke remote database procedures.
Retrieved and displayed report results through JSP interfaces.
Configured accountant database privileges to restrict access to stored procedure execution.
Database Design

The primary application database, project4, contains four relational tables.

Table	Description
suppliers	Stores supplier information, including name, status, and city
parts	Stores part information, including name, color, weight, and city
jobs	Stores job information, including name, worker count, and city
shipments	Tracks supplier-to-part-to-job relationships and shipment quantities
Database Relationships

The shipments table uses a composite primary key consisting of three foreign keys:

snum references suppliers(snum).
pnum references parts(pnum).
jnum references jobs(jnum).

These relationships enforce referential integrity across the application database.

A separate credentialsDB database maintains user authentication credentials.

JDBC Implementation

The application uses different JDBC interfaces depending on the operation:

JDBC Interface	Purpose
Statement	Executes user-submitted SQL commands
PreparedStatement	Executes parameterized data-entry operations
CallableStatement	Executes MySQL stored procedures

This separation supports different application workflows while maintaining database-level access restrictions.

Project Structure

The application follows the standard Apache Tomcat web application directory structure.

text
Inventory-Flow-Shipment-Management-Portal/
│
├── README.md
│
├── authentication.html
├── errorpage.html
│
├── rootHome.jsp
├── clientHome.jsp
├── dataEntryHome.jsp
├── accountantHome.jsp
│
├── WEB-INF/
│   ├── web.xml
│   │
│   ├── classes/
│   │   └── Compiled Servlet Classes
│   │
│   └── lib/
│       ├── JDBC Driver
│       └── Database Properties Files
│
└── Java Servlet Source Files


Note: The exact file organization may vary depending on the deployment and development environment.

Setup and Installation
Prerequisites
Java Development Kit (JDK)
Apache Tomcat 10.1.18 or later
MySQL Server
MySQL Workbench
MySQL JDBC Driver
Database Configuration
Execute project4dbscript.sql to create and populate the application database.
Create the required MySQL user accounts.
Execute project4UserCredentialsScript.sql to populate authentication credentials.
Execute permissionsScriptProject4.sql to configure database privileges.
Configure database connection properties for each user role and the authentication servlet.
Application Deployment
Configure Apache Tomcat.
Add the MySQL JDBC driver to the application.
Configure the database properties files.
Deploy the Inventory-Flow-Shipment-Management-Portal web application to the Tomcat webapps directory.
Start the Tomcat server.
Open the application in a web browser.
Authenticate using a configured user account.
Skills Demonstrated
Java backend development
Three-tier distributed application architecture
Java Servlets and JSP
JDBC database connectivity
MySQL relational database management
SQL query execution and manipulation
Prepared statements and parameterized queries
Stored procedure integration
Role-based authentication and authorization
Database permissions and access control
Referential integrity and foreign key constraints
Server-side business logic
Apache Tomcat application deployment
Future Enhancements
Implement database connection pooling for improved connection management.
Introduce stronger password hashing and session management.
Develop RESTful APIs for external application integration.
Modernize the frontend with a responsive user interface.
Add automated unit and integration testing.
Improve application logging and error monitoring.

Project Name: Inventory Flow — Shipment Management Portal
Architecture: Three-Tier Distributed Web Application
Backend: Java Servlets, JSP, JDBC
Database: MySQL
Application Server: Apache Tomcat
