# hospital-management-system

A desktop app for managing hospital patient records, written in Java with Swing. A member of staff signs in, then adds, looks up, updates and deletes patient records.

Course project for the software engineering module of my Computers and Information Technology degree, 2026.
[CONFIRM] Exact course name and semester, and whether this was an individual or a team project.

## Screens

| Screen | What it does |
| --- | --- |
| Login | Checks the username and password against the `user1` table |
| Sign up | Creates a new account in `user1` |
| Add patient | Inserts a patient: id, first name, last name, room number, age |
| Patients list | Reads the whole `patient` table into a table view |
| Update patient | Finds a patient by id and edits the record |
| Delete patient | Removes a patient by id |

## Input validation

Names must be letters only, the room number must be exactly four digits, the age must be between 1 and 99, and the id must be digits. The rules sit in `checkInput()` on each screen, and the JUnit tests call them directly.

## Tech

- Java and Swing, with the screens built in the NetBeans form designer: each screen is a `.java` file with a matching `.form`
- SQL Server Express through the Microsoft JDBC driver (`mssql-jdbc` 12.10)
- Plain JDBC: `DriverManager`, `Statement`, `ResultSet`
- Ant build, as a NetBeans project
- JUnit tests for the validation methods

## Running it

1. Install SQL Server Express, and download the Microsoft JDBC driver jar.
2. Create a database with two tables: `user1` (username, password) and `patient` (id, firstname, lastname, roomnumber, age).
   [CONFIRM] The exact column types, and a `schema.sql` with the two CREATE TABLE statements would make this repo runnable in one step. Worth adding.
3. Copy `config.example.properties` to `config.properties`, then fill in `db.url`, `db.user` and `db.password`. The file is in `.gitignore`, so your own password never lands in the repository.
4. Open the project in NetBeans, check that the driver jar is listed under Libraries, then Run. Main class: `projectswe1.Projectswe1`.

One thing to know before building on another machine: `nbproject/project.properties` refers to the driver jar through an absolute path from the PC this was built on. Point that reference at your own copy of the jar first.

## Known limitations

- SQL is assembled by string concatenation, for example the INSERT in `Addpage.java` and the login query. That means the app is open to SQL injection, and the fix is `PreparedStatement` with parameters. I left the queries as they were written and am naming it here rather than hiding it.
- Passwords are stored in `user1` in plain text and compared in the query. A real system would store a hash.
- The JUnit tests cover the validation methods only. Several of them are NetBeans template stubs, and they construct the Swing frames, so they need a display to run.
  [CONFIRM] Anything else she knows is unfinished or mocked.

## What I built

[CONFIRM] Her own part, in her words: which screens, which logic, and what she did not write if it was a team project.
