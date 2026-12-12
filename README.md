# Library Management System

A console-based Java application for managing library items, members, and loans. Built as a practical project to strengthen object-oriented programming, collections, validation, exception handling, and automated testing skills.

## Features

- Add, list, search for, and remove books and magazines.
- Register, list, and remove library members.
- Borrow available items and return them using their loan IDs.
- Automatically assign a 14-day loan period.
- Prevent duplicate IDs, repeated returns, and borrowing unavailable items.
- Prevent removal of items and members associated with active loans.
- View active loans, complete loan history, and loans by member.
- Validate input and recover from invalid console entries.
- Automatically generate item, member, and loan IDs.

## Technologies

- Java 25 (compact source file for the console entry point)
- Java Collections Framework, `Optional`, and `java.time`
- JUnit 5 and parameterized tests
- IntelliJ IDEA

## Project structure

```text
src/
├── Main.java
├── factory/
│   ├── LibraryItemFactory.java
│   └── MemberFactory.java
├── model/
│   ├── LibraryItem.java
│   ├── Book.java
│   ├── Magazine.java
│   ├── Borrowable.java
│   ├── Member.java
│   └── Loan.java
├── service/
│   └── Library.java
└── util/
    └── Validator.java
test/
├── model/BookTest.java
├── service/LibraryTest.java
└── util/ValidatorTest.java
```

## Design

`LibraryItem` is an abstract base class for books and magazines. The `Borrowable` interface defines borrowing and returning behaviour. `Library` coordinates items, members, and loans and enforces business rules. Factories generate IDs, while `Validator` centralizes common input validation. The console entry point handles user interaction.

## Getting started

1. Clone or download the repository and open its root directory in IntelliJ IDEA.
2. Configure JDK 25 as the project SDK and Java 25 as the language level.
3. Mark `src` as Sources Root and `test` as Test Sources Root if necessary.
4. Add JUnit Jupiter 5, including the parameterized-test dependency (`junit-jupiter-params`), to the project libraries. Use matching JUnit versions.
5. Run `src/Main.java` using the IDE's Run action.

The application starts with two sample books and one magazine. Register a member before borrowing an item. Use the active-loans menu to find the loan ID when returning an item.

## Testing

Run the `test` directory in IntelliJ IDEA using JUnit.

| Test class | Test methods | Test cases | Focus |
| --- | ---: | ---: | --- |
| ValidatorTest | 8 | 25 | Input validation, boundary values, exception messages |
| BookTest | 7 | 7 | Availability, title updates, preservation of state |
| LibraryTest | 9 | 9 | Borrowing, returning, removal restrictions, loan history |
| Total | 24 | 41 | |

Tests use assertions, `@BeforeEach`, `@ParameterizedTest`, `@ValueSource`, `@CsvSource`, and `@NullAndEmptySource`.

## Limitations

- Data is stored in memory and is lost when the application exits.
- The application is single-user and console-based, without a database or graphical interface.
- ISBN and email validation checks for nonblank values rather than full format compliance.
- The project uses a plain IntelliJ Java setup rather than Maven or Gradle.

## Learning objectives

- Encapsulation, inheritance, abstraction, interfaces, and polymorphism
- Separation of models, services, factories, validation, and user interaction
- Collections, generics, and `Optional`
- Exception handling and input validation
- Unit testing, test isolation, parameterized tests, and business-rule testing
