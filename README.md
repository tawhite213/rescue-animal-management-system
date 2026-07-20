# Rescue Animal Management System

A Java command-line application that manages dogs and monkeys used for search-and-rescue work. The program supports animal intake, approved monkey-species validation, reservations by animal type and service country, and formatted animal reports.

## Features

- Menu-driven command-line interface
- New dog intake with duplicate-name validation
- New monkey intake with duplicate-name and species validation
- Reservation of the first available matching animal
- Reports for all dogs, all monkeys, and available in-service animals
- Input validation for required values and boolean entries
- Object-oriented design using inheritance, encapsulation, accessors, and mutators

## Technologies and Concepts

- Java
- ArrayList
- Scanner
- Classes and objects
- Inheritance
- Encapsulation
- Conditional logic and loops
- Input validation

## Project Structure

```text
rescue-animal-management-system/
├── .gitignore
├── Driver.java
└── README.md
```

For easier portfolio review, `Driver.java` contains the `Driver`, `RescueAnimal`, `Dog`, and `Monkey` classes in one continuous source file. `Driver` is the only public class, allowing the complete project to compile from one file.

## Requirements

- Java Development Kit (JDK) 8 or newer
- A Java-compatible IDE or terminal

## Compile and Run

Open a terminal in the project folder and compile the program:

```bash
javac Driver.java
```

Run the program:

```bash
java Driver
```

Follow the menu prompts to intake, reserve, or display rescue animals.

## Menu Options

```text
[1] Intake a new dog
[2] Intake a new monkey
[3] Reserve an animal
[4] Print a list of all dogs
[5] Print a list of all monkeys
[6] Print all in-service animals that are available
[q] Quit application
```

## Skills Demonstrated

- Designing a menu-driven Java application
- Creating and managing objects with classes
- Applying inheritance and encapsulation
- Organizing data with ArrayLists
- Collecting input with Scanner
- Validating menu selections and user entries
- Preventing duplicate animal records
- Searching and updating objects in collections
- Using loops and conditional statements
- Compiling and testing a complete Java application

## Validation and Testing

The following workflows were tested:

- Displaying the starter dog records
- Rejecting invalid menu selections
- Adding a dog and preventing duplicate names
- Adding a monkey and validating approved species
- Reserving dogs and monkeys by in-service country
- Printing all dogs and monkeys
- Printing only animals marked `in service` and not reserved
- Handling cases where no matching animal is available

## Project Status

This project is complete and has been organized for inclusion in my software development portfolio.

## Author

**Tristan White**

Computer Science student focused on software development and artificial intelligence.

- [GitHub Profile](https://github.com/tawhite213)
- [Portfolio Website](https://tawhite213.github.io)
