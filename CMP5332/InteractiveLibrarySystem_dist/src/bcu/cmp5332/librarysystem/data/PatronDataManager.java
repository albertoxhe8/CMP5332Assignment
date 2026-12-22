package bcu.cmp5332.librarysystem.data;

import bcu.cmp5332.librarysystem.main.LibraryException;
import bcu.cmp5332.librarysystem.model.Library;
import bcu.cmp5332.librarysystem.model.Patron;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class PatronDataManager implements DataManager {

    // Location of the file that stores all patrons
    private final String RESOURCE = "./resources/data/patrons.txt";

    @Override
    public void loadData(Library library) throws IOException, LibraryException {

        // Open patrons.txt and read it line by line
        try (Scanner sc = new Scanner(new File(RESOURCE))) {

            int lineIndex = 1;

            while (sc.hasNextLine()) {

                // Example line: 1::John Smith::07123456789::
                String line = sc.nextLine();

                // Split the line using :: as the separator
                String[] properties = line.split(SEPARATOR, -1);

                try {
                    // Read the individual patron values from the line
                    int id = Integer.parseInt(properties[0]);
                    String name = properties[1];
                    String phone = properties[2];

                    // Create a Patron object and add it to the library
                    Patron patron = new Patron(id, name, phone);
                    library.addPatron(patron);

                } catch (NumberFormatException ex) {
                    // Display an understandable error if the ID is not a number
                    throw new LibraryException(
                        "Unable to read patron ID on line " + lineIndex
                    );
                }

                lineIndex++;
            }
        }
    }

    @Override
    public void storeData(Library library) throws IOException {

        // Open patrons.txt and overwrite it with the current patron data
        try (PrintWriter out = new PrintWriter(new FileWriter(RESOURCE))) {

            // Go through every patron in the library
            for (Patron patron : library.getPatrons()) {

                // Save one patron per line
                out.print(patron.getId() + SEPARATOR);
                out.print(patron.getName() + SEPARATOR);
                out.print(patron.getPhone() + SEPARATOR);
                out.println();
            }
        }
    }
}