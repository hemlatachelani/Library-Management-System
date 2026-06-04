# Library Management System (Java)

A simple console-based Library Management System implemented in Java. It provides basic functionality to add, view, search, update, and delete books in an in-memory collection.

Source: [LibraryManangementSystem.java](LibraryManangementSystem.java)

## Features
- Add a book with ID, name, and author
- View all books
- Search a book by ID
- Update a book's name or author
- Delete a book by ID

## Requirements
- Java Development Kit (JDK) 8 or newer

## Build & Run
Open a terminal in the project directory (where `LibraryManangementSystem.java` is located) and run:

```bash
javac LibraryManangementSystem.java
java LibraryManangementSystem
```

Follow the on-screen menu to use the application.

## Menu Options
- `1` — Add Book: Enter ID, name, and author
- `2` — View Book: Lists all books currently in memory
- `3` — Search Book: Search by book ID
- `4` — Update Book: Modify name and/or author of an existing book
- `5` — Delete Book: Remove a book by ID
- `6` — Exit: Quit the program

## Notes & Limitations
- Data is stored in memory only (no persistence). Exiting the program clears all books.
- Maximum capacity is 100 books (array-backed). Consider switching to a `List` or a database for production use.
- IDs are treated as integers but are not validated for uniqueness on input — duplicate IDs may be added.

## Suggested Improvements
- Persist data to a file or database (JSON, SQLite, etc.).
- Validate IDs to prevent duplicates.
- Add search by title or author.
- Refactor to use collections (`ArrayList`) and encapsulate logic into separate classes.

## Contributing
Fork the repo, make changes, and open a PR. Keep changes focused and include tests when possible.

## License
This project is provided as-is; add a license if you plan to publish it on GitHub.
