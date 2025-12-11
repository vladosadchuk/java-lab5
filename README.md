# Laboratory Work No. 5: Inheritance and Polymorphism

## 📝 Description

This repository contains the solution for Laboratory Work No. 5 on the topic **"Inheritance and Polymorphism in Java"**.
The goal is to design an object-oriented hierarchy, implement inheritance, use polymorphism to manage a collection of objects, and perform operations such as sorting and searching based on specific criteria.

## 👤 Student Info & Variant

* **Group List Number:** 15

### Variant Calculation

According to the task requirements, the variant is determined by the modulo operator:

* **$C_{13} = 15 \% 13 = 2$**
    * **Task:** Define a hierarchy of **Electrical Appliances**.
    * **Actions:**
        1. Plug some appliances into a socket.
        2. Calculate the current power consumption (of plugged-in devices).
        3. Sort the appliances in the apartment based on power consumption.
        4. Find an appliance corresponding to a specific range of **electromagnetic radiation**.

## 🏗 Architecture

The solution implements the following structure:

1.  **`ElectricalAppliance` (Abstract Class):** The base class defining common properties (`power`, `radiation`, `isPluggedIn`) and methods.
2.  **Concrete Classes:** `Kettle`, `Microwave`, `Television` extend the base class.
3.  **`Apartment`:** A manager class that holds a collection (List) of appliances and performs business logic (sorting, searching, calculating total power).

## 💻 How to Run

1.  Clone this repository:
    ```bash
    git clone https://github.com/vladosadchuk/java-lab5.git
    ```
2.  Open the project in your IDE.
3.  Run the `main` method in `src/org/example/Main.java`.