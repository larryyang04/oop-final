# Testing Guide

This guide explains how to test and run the Insurance Form Management System.

## Quick Start

### Option 1: Using Scripts (Easiest)

1. **Compile the project:**
   ```bash
   ./compile.sh
   ```

2. **Run the application:**
   ```bash
   ./run.sh
   ```

The `run.sh` script will automatically compile if needed.

### Option 2: Manual Compilation

1. **Compile all Java files:**
   ```bash
   mkdir -p target/classes
   javac -d target/classes -sourcepath src/main/java $(find src/main/java -name "*.java")
   ```

2. **Run the application:**
   ```bash
   java -cp target/classes com.insuranceform.Main
   ```

## What the Test Does

The `Main.java` demonstrates the complete workflow:

1. **Creates a Form Template** - "Truck Insurance Application"
   - Adds question: "Ex Q #1?" (Multiple choice with options: w, x, y, z)
   - Adds question: "Ex open ended Q?" (Text input)

2. **Creates a Case** - CASE-1 for customer "James Hou"

3. **Creates a Form** from the template for the case

4. **Dynamically adds a new question** - "Ex Q #2?" (Number type)
   - This demonstrates the revision system working

5. **Answers all questions** - Shows how answers are stored

## Expected Output

When you run the application, you should see:

```
Insurance Trucking Mngmt System
================================

Loading data from disk...
=== Form Template ===
ID: 1
Name: Truck Insurance Application
Questions (2):
  [1] Ex Q #1? (MULTIPLE_CHOICE) *
  [2] Ex open ended Q? (TEXT) *
=== Case Information ===
Code: CASE-1
Customer: James Hou
Email: jh@gmail.com
Status: OPEN
Open: true
=== Form ===
Form ID: 1
Current Revision: 0
Questions:
  [1] Ex Q #1? *: (unanswered)
  [2] Ex open ended Q? *: (unanswered)
...
```

## Testing Individual Components

### Test Form Template Creation
Modify `Main.java` to test different question types:
- `QuestionType.TEXT` - Free text input
- `QuestionType.MULTIPLE_CHOICE` - Multiple choice with options
- `QuestionType.NUMBER` - Numeric input
- `QuestionType.BOOLEAN` - Yes/No
- `QuestionType.DATE` - Date input

### Test Revision System
The revision system tracks when new questions are added:
- Initial form has `currentRevision: 0`
- After adding a new question, revision increments to `1`
- The `mostRecentQuestions` Set tracks questions in the current revision

### Test Question Answering
- Answer questions using `questionController.answerQuestion(case, questionId, answer)`
- Check answers are stored correctly
- Test clearing answers with `questionController.clearAnswer(case, questionId)`

### Test Case Status
- Create cases with different statuses
- Use `caseController.updateCaseStatus(case, CaseStatus.CLOSED)` to change status

## Troubleshooting

### Compilation Errors
- **Missing imports**: Make sure `Main.java` imports all model classes it uses
- **Class not found**: Ensure all `.java` files are in the correct package structure
- **Java version**: Requires Java 11 or higher (check with `java -version`)

### Runtime Errors
- **NoClassDefFoundError**: Make sure compilation succeeded and `target/classes` exists
- **NullPointerException**: Check that objects are initialized before use

## Next Steps for Testing

Consider creating unit tests using JUnit:
- Test DataStore singleton pattern
- Test Form revision tracking
- Test QuestionInstance answer validation
- Test Case status transitions
- Test FormTemplate creation from QuestionTemplates

