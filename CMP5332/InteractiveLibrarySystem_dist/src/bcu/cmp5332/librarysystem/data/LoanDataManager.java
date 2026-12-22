package bcu.cmp5332.librarysystem.data;

import bcu.cmp5332.librarysystem.main.LibraryException;
import bcu.cmp5332.librarysystem.model.Book;
import bcu.cmp5332.librarysystem.model.Library;
import bcu.cmp5332.librarysystem.model.Loan;
import bcu.cmp5332.librarysystem.model.Patron;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.util.Scanner;

public class LoanDataManager implements DataManager {

    // Location of the file that stores all active loans
    public final String RESOURCE = "./resources/data/loans.txt";

    @Override
    public void loadData(Library library) throws IOException, LibraryException {

        // Open loans.txt and read every saved loan
        try (Scanner sc = new Scanner(new File(RESOURCE))) {

            int lineIndex = 1;

            while (sc.hasNextLine()) {

                // Example line: 15::1::2026-12-19::2026-12-26::
                String line = sc.nextLine();

                // Split the line using :: as the separator
                String[] properties = line.split(SEPARATOR, -1);

                try {
                    int bookId = Integer.parseInt(properties[0]);
                    int patronId = Integer.parseInt(properties[1]);

                    LocalDate startDate = LocalDate.parse(properties[2]);
                    LocalDate dueDate = LocalDate.parse(properties[3]);

                    // Find the existing book and patron objects
                    Book book = library.getBookByID(bookId);
                    Patron patron = library.getPatronByID(patronId);

                    // Re-create the loan relationship after loading the files
                    Loan loan = new Loan(patron, book, startDate, dueDate);
                    book.setLoan(loan);
                    patron.addBook(book);

                } catch (NumberFormatException ex) {
                    throw new LibraryException(
                        "Unable to read loan data on line " + lineIndex
                    );
                }

                lineIndex++;
            }
        }
    }

    @Override
    public void storeData(Library library) throws IOException {

        // Open loans.txt and overwrite it with all current loans
        try (PrintWriter out = new PrintWriter(new FileWriter(RESOURCE))) {

            // Check every book in the library
            for (Book book : library.getBooks()) {

                // Save only books that are currently on loan
                if (book.isOnLoan()) {

                    Loan loan = book.getLoan();

                    // Save: book ID :: patron ID :: start date :: due date
                    out.print(book.getId() + SEPARATOR);
                    out.print(loan.getPatron().getId() + SEPARATOR);
                    out.print(loan.getStartDate() + SEPARATOR);
                    out.print(loan.getDueDate() + SEPARATOR);
                    out.println();
                }
            }
        }
    }
}