package bcu.cmp5332.librarysystem.data;

import bcu.cmp5332.librarysystem.main.LibraryException;
import bcu.cmp5332.librarysystem.model.Library;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class LibraryData {

    // List containing the classes responsible for loading and saving data
    private static final List<DataManager> dataManagers = new ArrayList<>();

    // This runs once when LibraryData is first used
    static {
        // Load books first
        dataManagers.add(new BookDataManager());

        // Load patrons second
        dataManagers.add(new PatronDataManager());

        // Load loans last, because loans need books and patrons
        dataManagers.add(new LoanDataManager());
    }

    // Create a library and load all data from the text files
    public static Library load() throws LibraryException, IOException {
        Library library = new Library();

        for (DataManager dm : dataManagers) {
            dm.loadData(library);
        }

        return library;
    }

    // Save all library data into the text files
    public static void store(Library library) throws IOException {
        for (DataManager dm : dataManagers) {
            dm.storeData(library);
        }
    }
}