# PlayerController API Test Automation Framework

Test automation framework for PlayerController REST API built with Java 17, TestNG, and RestAssured.

## Table of Contents

- [Overview](#overview)
- [Tech Stack](#tech-stack)
- [Project Structure](#project-structure)
- [Prerequisites](#prerequisites)
- [Setup](#setup)
- [Configuration](#configuration)
- [Running Tests](#running-tests)
- [Test Reports](#test-reports)

---

## Overview

This framework provides automated testing for the PlayerController REST API, covering:
- **CRUD Operations** - Create, Read, Update, Delete players
- **Authorization** - Editor-based access control
- **Role Management** - User and Admin roles
- **Input Validation** - Field validation and boundaries

---

## Tech Stack

| Technology | Version       | Purpose |
|------------|---------------|---------|
| **Java** | 17            | Programming language |
| **Maven** | 3.x           | Build automation |
| **TestNG** | 7.10.2        | Test framework |
| **RestAssured** | 5.5.0         | REST API testing |
| **Allure** | 2.29.0        | Test reporting |
| **SLF4J/Logback** | 2.0.16/1.5.12 | Logging |
| **JavaFaker** | 1.0.2         | Test data generation |

---

## Project Structure

```
playerController-api-tests/
├── src/
│   ├── main/java/com/playercontroller/api/
│   │   ├── builders/          # Builder patterns for test data
│   │   ├── client/            # REST client and request builders
│   │   ├── config/            # Configuration management
│   │   ├── constants/         # API constants and test users
│   │   ├── endpoints/         # Endpoint definitions
│   │   ├── models/            # Request/Response DTOs
│   │   ├── services/          # Service layer (Facade)
│   │   └── utils/             # Utilities (Random data generator)
│   │
│   └── test/java/com/playercontroller/api/
│       ├── base/              # Base test class and listeners
│       ├── dataproviders/     # TestNG data providers
│       ├── helpers/           # Test helpers and assertions
│       └── tests/             # Player CRUD tests
│
├── src/test/resources/
│   ├── config/                # Environment configurations
│   │   └── config.properties  # Default configuration
│   ├── testng/                # TestNG suite files
│   ├── allure.properties      # Allure configuration
│   ├── categories.json        # Allure failure categories
│   └── logback.xml            # Logging configuration
│
└── pom.xml                    # Maven configuration
```

---

## Prerequisites

- **Java JDK 17** or higher
- **Maven 3.6** or higher
- **Allure CLI** (optional, for local report viewing)
- **Git**

---

## Setup

### 1. Clone Repository

```bash
git clone <repository-url>
cd playerController-api-tests
```

### 2. Install Dependencies

```bash
mvn clean install -DskipTests
```

### 3. Verify Setup

```bash
mvn --version
java --version
```

---

## Configuration

### Environment Configuration

The framework uses configuration **config.properties** file that contains common defaults (timeouts, logging, thread count)

**Important:** config must define:
- `environment` - Environment name
- `base.url` - API base URL

---

## Running Tests

To run all tests, execute the next command from the root project directory:
   `mvn clean test -DsuiteXmlFile=testng.xml`

---

## Test Reports

To generate Allure report and start a web server with it, execute the next command from the root
project directory:
`mvn allure:serve`

### Report Location

- **Allure Results**: `target/allure-results/`
- **Allure Report**: `target/allure-report/`
- **Surefire Reports**: `target/surefire-reports/`
- **Logs**: `target/logs/`

---