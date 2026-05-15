# TelcoForce-Frontend

This template should help get you started developing with Vue 3 in Vite.

## Recommended IDE Setup

[VS Code](https://code.visualstudio.com/) + [Vue (Official)](https://marketplace.visualstudio.com/items?itemName=Vue.volar) (and disable Vetur).

## Recommended Browser Setup

- Chromium-based browsers (Chrome, Edge, Brave, etc.):
  - [Vue.js devtools](https://chromewebstore.google.com/detail/vuejs-devtools/nhdogjmejiglipccpnnnanhbledajbpd)
  - [Turn on Custom Object Formatter in Chrome DevTools](http://bit.ly/object-formatters)
- Firefox:
  - [Vue.js devtools](https://addons.mozilla.org/en-US/firefox/addon/vue-js-devtools/)
  - [Turn on Custom Object Formatter in Firefox DevTools](https://fxdx.dev/firefox-devtools-custom-object-formatters/)

## Customize configuration

See [Vite Configuration Reference](https://vite.dev/config/).

## Project Setup

```sh
npm install
```

### Compile and Hot-Reload for Development

```sh
npm run dev
```

### Compile and Minify for Production

```sh
npm run build
```
# 🚀 TelcoForce - Enterprise Telecom Management System

TelcoForce is a **Full-Stack, Event-Driven** telecommunication simulation project. It is heavily focused on software architecture, built to demonstrate advanced Object-Oriented Programming (OOP) concepts and the real-world application of **GoF (Gang of Four) Design Patterns** in a Spring Boot environment.

## 🏗️ Project Architecture (Monorepo)
The project is structured as a monorepo containing both the backend and frontend:
* **`telcoforce-backend/`** : Java, Spring Boot, Hibernate (JPA), MySQL
* **`telcoforce-frontend/`** : Vue.js 3, Pinia, Axios, Bootstrap/Tailwind

## 🧩 Implemented Design Patterns
This project goes beyond simple CRUD operations. It implements robust, scalable software architecture using the following patterns:

* ✅ **Strategy Pattern:** Dynamic calculation of different billing logic (Postpaid vs. Prepaid strategies).
* ✅ **Observer Pattern:** Real-time data usage tracking. It listens to traffic simulations and triggers automatic SMS notifications via the **Twilio API** when quota thresholds (80% & 100%) are reached.
* ✅ **Decorator Pattern:** Run-time attachment of additional data/voice packages (e.g., Spotify Addon, Gamer Package) to base tariffs without modifying the core tariff classes.
* ✅ **Command Pattern:** Centralized admin operations (e.g., Suspend/Activate Line). Commands are stored in a `CommandManager` stack, allowing a flawless **Undo (Geri Al)** capability for system administrators.
* ✅ **State Pattern:** Secure, core-level access control. If a subscriber's state transitions to `SuspendedState`, their ability to use internet or make calls is inherently blocked by the object itself, eliminating deep `if-else` chains.
* ✅ **Singleton Pattern:** Application-wide management structures (e.g., CommandManager and Database Pooling).

## ⚙️ How to Run Locally

### 1. Database Setup
* Ensure MySQL is running on your machine.
* Create an empty database named `telcoforce_db`.
* *Note: No SQL dump is required. Hibernate (`ddl-auto=update`) will automatically generate all necessary tables upon application startup.*

### 2. Backend (Spring Boot)
1. Navigate to the `telcoforce-backend` directory.
2. Locate the `src/main/resources/application-example.properties` file.
3. Rename it to `application.properties`.
4. Fill in your own MySQL credentials and Twilio API keys (Account SID, Auth Token, Phone Number).
5. Run the application via your IDE or using Maven: `mvn spring-boot:run`. (Runs on port 8081).

### 3. Frontend (Vue.js)
1. Navigate to the `telcoforce-frontend` directory.
2. Install dependencies:
   ```bash
   npm install
3. Start the development server
   npm run dev
