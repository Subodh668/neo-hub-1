# NEO-HUB — IoT Equipment & Project Marketplace

Nepal's #1 online marketplace for IoT components, Arduino boards,
sensors, modules and ready-made IoT project kits.

## Tech Stack
- **Java 17** — Servlet + JSP (Jakarta EE)
- **MySQL** — Database
- **Tomcat 10+** — Application Server
- **Maven** — Build Tool
- **Khalti API** — Online Payment
- **Chart.js** — Admin Dashboard Charts

## Project Structure
```
neo-hub/
├── sql/                          → Database schema & seed data
├── src/main/
│   ├── java/com/neospark/neohub/
│   │   ├── model/                → Data models
│   │   ├── dao/                  → Database access layer
│   │   ├── controller/           → Servlets
│   │   │   ├── auth/             → Login, Logout, Register
│   │   │   ├── user/             → User-facing servlets
│   │   │   └── admin/            → Admin panel servlets
│   │   ├── filter/               → Auth & security filters
│   │   └── utils/                → Helper utilities
│   └── webapp/
│       ├── WEB-INF/
│       │   ├── web.xml           → App config
│       │   └── views/            → JSP pages
│       │       ├── common/       → Shared layouts
│       │       ├── user/         → User pages
│       │       └── admin/        → Admin pages
│       └── static/               → CSS, JS, uploads
└── pom.xml                       → Maven config
```

## Setup
1. Run `sql/schema.sql` in MySQL
2. Update `DatabaseConnection.java` with your DB credentials
3. Add your Khalti secret key in `PaymentServlet.java`
4. Deploy to Tomcat 10+

## Default Admin Login
- **Email:** admin@neohub.com
- **Password:** admin123
