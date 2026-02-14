# eHospital: Advanced Hospital Management System 🏥

![Platform](https://img.shields.io/badge/Platform-Android-green)
![Language](https://img.shields.io/badge/Language-Java-orange)
![Database](https://img.shields.io/badge/Database-SQLite-blue)
![Focus](https://img.shields.io/badge/Focus-UI%2FUX_Design-purple)

**eHospital** is a comprehensive native Android application designed to digitize complex hospital workflows. The project focuses on **Human-Computer Interaction (HCI)** principles, ensuring seamless role-based navigation and intuitive data visualization for Doctors, Patients, and Administrators.

> 🎓 **Academic Context:** Developed as a coursework project for the "Human-Computer Interaction" course (2nd Year Bachelor's). The primary goal was to design and implement complex user interfaces and logic scenarios.

---

##  EN Description

### 📱 Project Scope
The application simulates a full-cycle hospital ecosystem. Unlike simple CRUD apps, **eHospital** implements complex business logic constraints in the UI, such as referral validation before booking and real-time schedule conflict resolution. It uses a local SQLite database to store extensive data on patients, medical history, and shift schedules.

### ✨ Key Functionalities & UI Decisions

#### 👨‍⚕️ Doctor Module (Complex Data Management)
* **Interactive Weekly Schedule:**
    * Implemented using the `Android-Week-View` library.
    * **UI Logic:** Visual color coding for time slots (Free, Booked, Completed). Long-press interactions to manage appointment status.
* **Electronic Medical Records (EMR):**
    * **Dynamic UI:** Doctors can add multiple *Diagnoses*, *Symptoms*, and *Treatment Plans* dynamically within a single scrollable view (`MedrecordFragment`).
    * **Prescription Management:** System tracks the status of prescriptions ("Active" vs "Used").
* **Stationary & Operations:**
    * Dedicated interface for monitoring bedridden patients (`StationarFragment`).
    * Filtering patients by department and critical condition.

#### 👤 Patient Module (Smart Interaction)
* **Intelligent Booking System:**
    * **Validation Logic:** The UI prevents booking a specialist without a valid "Active" referral/prescription from a General Practitioner.
    * **Visual Feedback:** Time slots are rendered as a grid; unavailable slots are visually disabled.
* **Personal Health Dashboard:**
    * Access to personal medical history, analysis results, and active referrals.
    * Integration with a calendar to track upcoming visits.

#### 🛠 Admin Module (Visual Management)
* **Analytics Dashboard:**
    * Integration of `GraphView` for visualizing hospital load and doctor efficiency.
* **Staff Control:**
    * **Visual Feedback:** Deactivated doctor profiles are rendered in **Grayscale** (`ColorMatrixColorFilter`) to visually distinguish them from active staff without removing them from the list.
* **Global Timetable:** Managing shifts and department schedules.

### 🛠 Tech Stack
* **Language:** Java (Android SDK).
* **Architecture:** Single Activity (`MainActivity`) + Navigation Component + Fragment-based UI.
* **Database:** `SQLiteOpenHelper` (Complex relational schema: Users, Patients, Records, Prescriptions).
* **UI Components:**
    * `DrawerLayout` (Side Navigation).
    * Custom `BaseAdapter` for complex list items (e.g., lists with embedded action buttons).
    * `AlertDialog` for seamless data entry without leaving the context.
* **Libraries:**
    * 📊 **GraphView:** For statistical data visualization.
    * 📅 **Joda-Time:** For complex date/time manipulation.
    * 🗓 **Android-Week-View:** For the doctor's schedule interface.

---

## UA Опис

### 📱 Про проект
**eHospital** — це комплексний нативний Android-застосунок для автоматизації роботи лікарні. Проект розроблено з акцентом на принципи **Людино-машинної взаємодії (HCI)**, забезпечуючи зручну рольову навігацію та візуалізацію даних для лікарів, пацієнтів та адміністраторів.

> 🎓 **Контекст:** Курсовий проект з дисципліни "Людино-машинна взаємодія" (2-й курс бакалаврату). Головною метою була розробка та реалізація складних користувацьких інтерфейсів та сценаріїв використання.

### ✨ Ключовий функціонал та UI-рішення

#### 👨‍⚕️ Модуль Лікаря (Робота зі складними даними)
* **Інтерактивний тижневий розклад:**
    * Реалізовано на базі бібліотеки `Android-Week-View`.
    * **UI Логіка:** Кольорове кодування слотів (Вільний, Заброньований, Завершений). Взаємодія через довге натискання для зміни статусу прийому.
* **Електронна медична картка (EMR):**
    * **Динамічний UI:** Лікар може додавати необмежену кількість *Діагнозів*, *Симптомів* та *Схем лікування* в межах одного екрану (`MedrecordFragment`).
    * **Управління рецептами:** Система відстежує статус направлень ("Активний" / "Використаний").
* **Стаціонар:**
    * Окремий інтерфейс для моніторингу пацієнтів у стаціонарі (`StationarFragment`).
    * Фільтрація за відділеннями та станом здоров'я.

#### 👤 Модуль Пацієнта (Розумна взаємодія)
* **Інтелектуальна система запису:**
    * **Логіка валідації:** Інтерфейс блокує спробу запису до вузького спеціаліста, якщо у пацієнта немає "Активного" електронного направлення від терапевта.
    * **Візуальний відгук:** Часові слоти відображаються сіткою; недоступний час візуально заблоковано.
* **Особистий кабінет:**
    * Доступ до історії хвороби, результатів аналізів та активних рецептів.
    * Календар для відстеження майбутніх візитів.

#### 🛠 Модуль Адміністратора (Візуальне управління)
* **Панель аналітики:**
    * Використання `GraphView` для побудови графіків навантаження на лікарню.
* **Управління персоналом:**
    * **Візуальний фідбек:** Профілі звільнених/деактивованих лікарів стають **чорно-білими** (використано `ColorMatrixColorFilter`), щоб візуально відрізняти їх у списку, не видаляючи з бази.
* **Глобальний розклад:** Налаштування змін роботи відділень.

### 🛠 Технологічний стек
* **Мова:** Java (Android SDK).
* **Архітектура:** Single Activity (`MainActivity`) + Navigation Component + Fragment-based UI.
* **База даних:** `SQLiteOpenHelper` (Реляційна схема: Користувачі, Пацієнти, Записи, Рецепти).
* **UI Компоненти:**
    * `DrawerLayout` (Бокове меню).
    * Кастомні адаптери (`BaseAdapter`) для складних списків (елементи з кнопками дій).
    * Діалогові вікна (`AlertDialog`) для введення даних без втрати контексту.
* **Бібліотеки:**
    * 📊 **GraphView:** Для візуалізації статистики.
    * 📅 **Joda-Time:** Для складних операцій з часом.
    * 🗓 **Android-Week-View:** Для відображення календаря лікаря.

### 📂 Документація
Повний пакет документації до проекту знаходиться в папці `/docs`:
* 📄 **Інструкція користувача** — детальний опис сценаріїв роботи з додатком та скріншоти.
* 📄 **Функціональні вимоги** — опис технічних вимог та бізнес-логіки системи.
* 📄 **Глосарій** — словник термінів предметної області.
---

## 📸 Interface Gallery / Галерея Інтерфейсу

*The interface was designed to minimize clicks and maximize information density. / Інтерфейс спроектовано для мінімізації кліків та максимізації інформативності.*

## 📸 Interface Gallery / Галерея Інтерфейсу
 
### 🔐 1. Auth & Onboarding (Авторизація)
|               Login Screen                |                   Registration                    |
|:-----------------------------------------:|:-------------------------------------------------:|
| ![Login Screen](./screenshots/image1.png) | ![Registration Screen](./screenshots/image59.png) |

### 👨‍⚕️ 2. Doctor Workspace (Робоче місце лікаря)
|                                       Weekly Schedule                                       |                                Patient MedCard (Editor)                                |                                 Stationary List                                  |
|:-------------------------------------------------------------------------------------------:|:--------------------------------------------------------------------------------------:|:--------------------------------------------------------------------------------:|
| ![Doctor Schedule](./screenshots/image16.png) ![Doctor Schedule](./screenshots/image18.png) | ![Med Card Edit](./screenshots/image22.png)![Med Card Edit](./screenshots/image42.png) | ![Stationary](./screenshots/image48.png)![Stationary](./screenshots/image57.png) |
|                                   *Managing appointments*                                   |                           *Adding Diagnoses & Prescriptions*                           |                              *Inpatient monitoring*                              |

### 👤 3. Patient Journey (Шлях пацієнта)
|                              Personal History                               |                                     Booking Search                                      |                                  Slot Selection                                  |
|:---------------------------------------------------------------------------:|:---------------------------------------------------------------------------------------:|:--------------------------------------------------------------------------------:|
| ![History](./screenshots/image60.png) ![History](./screenshots/image61.png) | ![Search Doctor](./screenshots/image62.png) ![Search Doctor](./screenshots/image63.png) | ![Booking Grid](./screenshots/image65.png) ![Booking](./screenshots/image67.png) |
|                             *Filtering doctors*                             |                                 *Validating referrals*                                  |                              *Viewing past records*                              |

### 🛠 4. Admin Tools (Адміністрування)
|                              Analytics Dashboard                               |                                Staff Management                                 |                               Timetable Editing                               |
|:------------------------------------------------------------------------------:|:-------------------------------------------------------------------------------:|:-----------------------------------------------------------------------------:|
| ![Analytics](./screenshots/image2.png) ![Analytics](./screenshots/image13.png) | ![Staff List](./screenshots/image5.png) ![Staff List](./screenshots/image6.png) | ![Timetable](./screenshots/image8.png) ![Timetable](./screenshots/image9.png) |
|                             *Hospital statistics*                              |                           *Active vs Inactive staff*                            |                           *Global shift management*                           |


---

### 🚀 How to Run
1.  **Clone the repository.**
2.  **Open in Android Studio.**
3.  **Sync Gradle** to download dependencies (GraphView, Joda-Time).
4.  **Run** on an Emulator (Pixel Device recommended).

### 🔑 Demo Credentials (Дані для входу)
The app has a pre-populated database with 3 roles. You can use these credentials to test different interfaces:

*В додатку вже є база даних з 3 ролями. Використовуйте ці дані для тестування:*

| Role / Роль | Login (Email)      | Password                  |
|:------------|:-------------------|:--------------------------|
| **Admin**   | `admin@mail.com`   | `1234567` (any > 6 chars) |
| **Doctor**  | `doctor@mail.com`  | `1234567` (any > 6 chars) |
| **Patient** | `patient@mail.com` | `1234567` (any > 6 chars) |

> *Note: You can also register a new Patient account via the "Registration" button.*
---

### 👤 Author
**Dmytro Cheshenko**

Student of Oles Honchar Dnipro National University

Faculty of Applied Mathematics and Information Technologies
