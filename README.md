# 🏥 Hospital Management System — Java OOP Assessment

## Overview
In this assessment you will design and implement a hospital management system in Java. The system manages two distinct branches — **Patients** and **Staff** — through a shared class hierarchy rooted at `Person`.

This assessment introduces **interfaces** as an additional tool alongside the four core OOP principles.

| Principle / Concept | Where you'll apply it |
|---|---|
| Encapsulation | Private fields, controlled getters/setters, immutable fields |
| Inheritance | Two-level hierarchy: `Person → Patient/Staff → concrete types` |
| Polymorphism | `role()`, `dailyRate()`, `monthlySalary()` behave differently per type |
| Abstraction | `Person`, `Patient`, and `Staff` are abstract |
| **Interfaces** | `Schedulable` — implemented by both `Doctor` and `Nurse` |

---

## Assessment Structure

| Component | Weight | Recommended Time |
|---|---|---|
| Implementation | 50% | 2 hours |
| Comprehensive Long Question | 50% | 1 hour |

---

## Class Hierarchy

```
Person  (abstract)
├── Patient  (abstract)
│   ├── GeneralPatient
│   ├── PrivatePatient
│   └── EmergencyPatient
└── Staff  (abstract)
    ├── Doctor   (implements Schedulable)
    └── Nurse    (implements Schedulable)

Schedulable  (interface)
```

---

## Project Structure

```
we-hospital/
  pom.xml
  src/
    main/java/za/co/wethinkcode/
      Main.java
      model/
        Person.java
        Schedulable.java
        Patient.java
        GeneralPatient.java
        PrivatePatient.java
        EmergencyPatient.java
        Staff.java
        Doctor.java
        Nurse.java
      service/
        HospitalManager.java
    test/java/za/co/wethinkcode/
      PersonTest.java
      PatientTest.java
      StaffTest.java
      SchedulableTest.java
      HospitalManagerTest.java
```

> Do **NOT** modify any test files or `Main.java`. All your work goes in `model` and `service`.

---

## Implementation Steps

### Step 1 — Implement `Person` (Abstract)

Same structure as previous assessments.

#### Fields
| Field | Type | Details |
|---|---|---|
| `firstName` | String | Private and immutable |
| `lastName` | String | Private and immutable |
| `email` | String | Private |
| `phoneNumber` | String | Private |

#### Methods
| Method | Details |
|---|---|
| `firstName()` / `lastName()` | Getters — no setters |
| `email()` / `addEmail(String)` | Getter and setter |
| `phoneNumber()` / `addPhoneNumber(String)` | Getter and setter |
| `fullName()` | Returns `firstName + " " + lastName` |
| `toString()` | Summary including full name and email |
| `role()` | Abstract |

---

### Step 2 — Implement `Schedulable` (Interface)

**File:** `src/main/java/za/co/wethinkcode/model/Schedulable.java`

This interface represents any staff member who can be assigned to shifts or appointments.

```java
public interface Schedulable {
    String getSchedule();
    void updateSchedule(String schedule);
}
```

---

### Step 3 — Implement `Patient` (Abstract)

#### Additional Fields
| Field | Type | Details |
|---|---|---|
| `patientId` | String | Private and immutable |
| `admitted` | boolean | Private; defaults to `true` |

#### Constructor
Accepts `firstName`, `lastName`, `email`, `phoneNumber`, `patientId`. Sets `admitted` to `true`.

#### Methods
| Method | Details |
|---|---|
| `patientId()` | Returns patient ID. No setter |
| `isAdmitted()` / `setAdmitted(boolean)` | Getter and setter |
| `toString()` | Extends parent with `patientId` and admission status |
| `dailyRate()` | Abstract. Returns the cost per day of stay in Rands |
| `wardType()` | Abstract. Returns a description of the ward this patient is assigned to |

---

### Step 4 — Implement `GeneralPatient`, `PrivatePatient`, `EmergencyPatient`

Use `@Override` on every overridden method.

#### GeneralPatient
| Detail | Value |
|---|---|
| `DAILY_RATE` | `public static final double DAILY_RATE = 1_500.00` |
| `dailyRate()` | Returns `DAILY_RATE` |
| `wardType()` | Returns `"General ward"` |
| `role()` | Returns `"General Patient"` |
| `toString()` | Includes `"General Patient"` and parent summary |

#### PrivatePatient
| Detail | Value |
|---|---|
| Extra field | `medicalAidProvider` (String) — mutable. Getter `medicalAidProvider()`, setter `updateMedicalAidProvider(String)` |
| `DAILY_RATE` | `public static final double DAILY_RATE = 4_500.00` |
| `dailyRate()` | Returns `DAILY_RATE` |
| `wardType()` | Returns `"Private ward"` |
| `role()` | Returns `"Private Patient"` |
| `toString()` | Includes `"Private Patient"` and medical aid provider |

#### EmergencyPatient
| Detail | Value |
|---|---|
| Extra field | `triageLevel` (int) — mutable (1 = critical, 5 = minor). Getter `triageLevel()`, setter `updateTriageLevel(int)`. Setter throws `IllegalArgumentException` if value is not between 1 and 5 inclusive |
| `DAILY_RATE` | `public static final double DAILY_RATE = 6_000.00` |
| `dailyRate()` | Returns `DAILY_RATE` |
| `wardType()` | Returns `"Emergency ward"` |
| `role()` | Returns `"Emergency Patient (Triage " + triageLevel + ")"` |
| `toString()` | Includes `"Emergency Patient"` and triage level |

---

### Step 5 — Implement `Staff` (Abstract)

Same structure as previous assessments.

#### Additional Fields
| Field | Type | Details |
|---|---|---|
| `employeeId` | String | Private and immutable |
| `yearsOfService` | int | Private |

#### Methods
| Method | Details |
|---|---|
| `employeeId()` | Returns ID. No setter |
| `yearsOfService()` / `updateYearsOfService(int)` | Getter and setter. Throws `IllegalArgumentException` if negative |
| `toString()` | Extends parent with `employeeId` and `yearsOfService` |
| `monthlySalary()` | Abstract |
| `duties()` | Abstract |

---

### Step 6 — Implement `Doctor` and `Nurse`

Both extend `Staff` **and** implement `Schedulable`.

#### Doctor
| Detail | Value |
|---|---|
| Extra fields | `specialisation` (String) — mutable. `medicalLicenseNumber` (String) — immutable |
| `schedule` (String) — private, mutable — from `Schedulable` | |
| `BASE_SALARY` | `public static final double BASE_SALARY = 55_000.00` |
| `SALARY_PER_YEAR` | `public static final double SALARY_PER_YEAR = 1_200.00` |
| `monthlySalary()` | Returns `BASE_SALARY + (yearsOfService × SALARY_PER_YEAR)` |
| `duties()` | Returns `"Patient diagnosis, treatment, and ward rounds"` |
| `role()` | Returns `"Doctor (" + specialisation + ")"` |
| `getSchedule()` | Returns current schedule string |
| `updateSchedule(String)` | Updates schedule |
| `toString()` | Includes specialisation, license number, and schedule |

#### Nurse
| Detail | Value |
|---|---|
| Extra field | `ward` (String) — mutable |
| `schedule` (String) — private, mutable — from `Schedulable` | |
| `BASE_SALARY` | `public static final double BASE_SALARY = 28_000.00` |
| `SALARY_PER_YEAR` | `public static final double SALARY_PER_YEAR = 700.00` |
| `monthlySalary()` | Returns `BASE_SALARY + (yearsOfService × SALARY_PER_YEAR)` |
| `duties()` | Returns `"Patient care, medication administration, and vital monitoring"` |
| `role()` | Returns `"Nurse (" + ward + " ward)"` |
| `getSchedule()` | Returns current schedule string |
| `updateSchedule(String)` | Updates schedule |
| `toString()` | Includes ward and schedule |

---

### Step 7 — Implement `HospitalManager`

#### Fields
| Field | Type | Details |
|---|---|---|
| `hospitalName` | String | Private and immutable |
| `patients` | `List<Patient>` | Private |
| `staffList` | `List<Staff>` | Private |

#### Constructor
Accepts `hospitalName`. Initialises both lists as empty `ArrayList`s.

#### Methods
| Method | Details |
|---|---|
| `addPatient(Patient)` | Adds a patient |
| `removePatient(String patientId)` | Removes by ID. Throws `IllegalArgumentException` if not found |
| `findPatient(String patientId)` | Returns the `Patient` or `null` |
| `patients()` | Returns `Collections.unmodifiableList(patients)` |
| `admittedPatients()` | Returns a new list of patients where `isAdmitted()` is `true` |
| `addStaff(Staff)` | Adds a staff member |
| `findStaff(String employeeId)` | Returns the `Staff` or `null` |
| `staffList()` | Returns `Collections.unmodifiableList(staffList)` |
| `totalDailyPatientRevenue()` | Sums `dailyRate()` for all admitted patients. Returns `0.0` if none |
| `totalMonthlyStaffCost()` | Sums `monthlySalary()` for all staff. Returns `0.0` if none |
| `printAllRoles()` | Calls `role()` on every `Person` and prints each to `System.out` |
| `hospitalName()` | Returns the hospital name |

---

## Comprehension Questions

Answer all five questions in the `answers.txt` file.

**Question 1 — Object-Oriented Programming (10 marks)**
Your team lead is reviewing your code and asks you to walk them through the four core OOP principles — Encapsulation, Abstraction, Inheritance, and Polymorphism. For each principle, explain what it is, how you would identify it when reading through a codebase, and what it is used for.

**Question 2 — Problem Statements (10 marks)**
You have just joined a development team and been handed a vague brief for a new feature. A senior developer tells you to write a problem statement before writing a single line of code. Explain what a problem statement is, what it should contain, and why it is important to define it clearly before development begins.

**Question 3 — Test-Driven Development (10 marks)**
A junior developer on your team has never heard of TDD and asks you to explain it. Describe the process and the cycle that governs it, what happens at each stage, why tests are written before the implementation, and what effect this has on the quality and design of the code produced.

**Question 4 — The Super Constructor (10 marks)**
A classmate is getting a compilation error they cannot explain — their subclass constructor is failing and they do not understand why. Explain what the super constructor is, why it exists, and how it is used. Use a short code example to support your explanation.

**Question 5 — Technical Reflection (10 marks)**
Reflect on a project you have worked on during this programme. Describe it from a technical perspective, addressing the architecture, how OOP principles were applied, how components communicated, and how correctness was ensured through testing.

---

Stay healthy! 💉
