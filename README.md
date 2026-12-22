# CMP5332 Library System

## Project Information

Module: CMP5332 Object-Oriented Programming  
Assessment: Interactive Library System  
Status: Work in progress  

## Team Tasks

### Student A - Patron and Membership Features

- Add new patrons
- Show patron details
- List all patrons
- Add patron email
- Patron GUI view
- Add patron GUI window
- Soft delete patrons
- Patron loan history

### Student B - Book and Loan Features

- Show book details
- Borrow books
- Return books
- Add book publisher
- Book and patron GUI popups
- Soft delete books
- GUI delete actions
- GUI return book

### Student C - Data, Tests and Quality

- Renew book loans
- Save and load patrons
- Save and load loans
- Unit tests
- Auto-save and rollback
- Borrow limit
- Javadoc comments
- GUI issue book
- GUI renew book

## Student C Progress

Completed:

- `PatronDataManager.java`
- `LoanDataManager.java`
- `LibraryData.java`

The data files are loaded in this order:

1. Books
2. Patrons
3. Loans

This order is important because a loan needs an existing book and patron.

## Data File Formats

### books.txt

```text
id::title::author::publicationYear::
