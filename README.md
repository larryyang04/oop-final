# Insurance Form Management System

A Model-View-Controller (MVC) application for managing insurance forms and customer cases. This system allows insurance companies to create reusable form templates, manage customer cases, and handle dynamic form updates.

## Project Overview

This project implements a form creator system for an insurance business using MVC architecture. The system separates form templates (reusable blueprints) from form instances (specific customer forms) and tracks dynamic question additions through a revision system.

## Architecture

The project follows the **Model-View-Controller (MVC)** pattern:

- **Model**: Contains all business logic and data structures (6 core classes)
- **View**: Handles presentation and user interface
- **Controller**: Manages interactions between Model and View

## Core Classes (Model)

### 1. **DataStore** (Singleton)
- Manages persistence of `Case` and `FormTemplate` objects
- Provides query helpers for finding cases and templates
- Handles loading/saving to JSON storage

### 2. **FormTemplate**
- Reusable blueprint for forms
- Contains a collection of `QuestionTemplate` objects
- Examples: "Truck Insurance Application", "Auto Insurance Form"

### 3. **QuestionTemplate**
- Smallest template unit - defines individual questions
- Specifies question type, label, requirements, and options
- Examples: "What type of truck?", "Vehicle VIN number"

### 4. **Case**
- Represents a customer case
- Contains customer information (name, email, code)
- Has one associated `Form` instance
- Tracks status and last seen revision

### 5. **Form**
- Concrete instance of a form for a specific case
- Contains `QuestionInstance` objects (the actual answerable questions)
- Manages revision tracking for dynamic question addition
- Uses a `Set` to track most recent questions (cleared when new questions are added)

### 6. **QuestionInstance**
- Concrete, answerable question within a form
- Stores the user's answer
- Can be created from a `QuestionTemplate` or added dynamically

## Key Features

- **Template System**: Create reusable form templates with predefined questions
- **Dynamic Questions**: Add new questions to existing forms at any time
- **Revision Tracking**: Track when questions are added and identify new questions since last view
- **Case Management**: Manage customer cases with associated forms
- **Separation of Concerns**: Clean MVC architecture separating data, logic, and presentation

## Project Structure

```
src/main/java/com/insuranceform/
├── Main.java                    # Application entry point
├── model/
│   ├── enums/
│   │   ├── CaseStatus.java     # Enum for case statuses
│   │   └── QuestionType.java   # Enum for question types
│   ├── Case.java               # Customer case model
│   ├── DataStore.java          # Singleton data persistence
│   ├── Form.java               # Form instance model
│   ├── FormTemplate.java       # Form template model
│   ├── QuestionInstance.java   # Question instance model
│   └── QuestionTemplate.java   # Question template model
├── controller/
│   ├── CaseController.java     # Case business logic
│   ├── FormController.java     # Form business logic
│   └── QuestionController.java # Question business logic
└── view/
    ├── CaseView.java           # Case presentation
    └── FormView.java           # Form presentation
```

## Getting Started

### Prerequisites

- Java JDK 11 or higher
- A Java IDE (IntelliJ IDEA, Eclipse, or VS Code with Java extensions)

### Installation

1. Clone the repository:
```bash
git clone https://github.com/larryyang04/oop-final.git
cd oop-final
```

2. Compile the project:
```bash
./compile.sh
```

3. Run the application:
```bash
./run.sh
```

**Or manually:**
```bash
# Compile
mkdir -p target/classes
javac -d target/classes -sourcepath src/main/java $(find src/main/java -name "*.java")

# Run
java -cp target/classes com.insuranceform.Main
```

See [TESTING.md](TESTING.md) for detailed testing instructions.

## Usage Example

```java
// Create a form template
FormTemplate template = formController.createFormTemplate(1, "Truck Insurance");
formController.addQuestionToTemplate(template, "What type of truck?", 
    QuestionType.MULTIPLE_CHOICE, true, Arrays.asList("Pickup", "Semi-Truck"));

// Create a case and form
Case case1 = caseController.createCase(1, "CASE-001", "John", "Doe", "john@example.com");
Form form1 = formController.createFormFromTemplate(case1, template);

// Add dynamic questions
formController.addQuestionToForm(case1, "Annual mileage?", QuestionType.NUMBER, false, null);

// Answer questions
questionController.answerQuestion(case1, 1, "Pickup");
```

## Design Principles

- **MODEL Responsibilities**:
  - Holds all data
  - Enforces business rules
  - Loads/saves data via DataStore
  - Decoupled from UI concerns

- **Template vs Instance Pattern**:
  - `FormTemplate` + `QuestionTemplate` = Reusable blueprints
  - `Form` + `QuestionInstance` = Concrete customer-specific data

- **Revision System**:
  - Forms track `currentRevision`
  - Questions track `introducedRevision`
  - Cases track `lastSeenRevision` to identify new questions
  - `mostRecentQuestions` Set tracks questions in current revision

## Future Enhancements

- JSON persistence implementation for DataStore
- GUI implementation for Views
- Form validation and business rule enforcement
- Query and filtering capabilities
- User authentication and authorization

## Contributing

This is a coursework project. Contributions and suggestions are welcome.

## License

[Add license information here]

