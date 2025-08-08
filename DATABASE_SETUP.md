# PostgreSQL Database Setup

## Prerequisites
- PostgreSQL 12+ installed and running
- Database administration tool (pgAdmin, DBeaver, or psql command line)

## Database Setup

### 1. Create Database and User

Connect to PostgreSQL as superuser and run:

\`\`\`sql
-- Create database
CREATE DATABASE salestax_db;

-- Create user
CREATE USER salestax WITH PASSWORD 'salestax';

-- Grant privileges
GRANT ALL PRIVILEGES ON DATABASE salestax_db TO salestax;

-- Connect to the database
\c salestax_db;

-- Grant schema privileges
GRANT ALL ON SCHEMA public TO salestax;
GRANT ALL PRIVILEGES ON ALL TABLES IN SCHEMA public TO salestax;
GRANT ALL PRIVILEGES ON ALL SEQUENCES IN SCHEMA public TO salestax;
\`\`\`

### 2. Database Configuration

The application is configured to connect to PostgreSQL with these settings:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/salestax_db
spring.datasource.username=salestax
spring.datasource.password=salestax
