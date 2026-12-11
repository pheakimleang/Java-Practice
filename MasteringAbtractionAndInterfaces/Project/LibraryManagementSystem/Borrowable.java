package MasteringAbtractionAndInterfaces.Project.LibraryManagementSystem;

import java.util.ArrayList;

public interface Borrowable {
    void borrowItem();
    void returnItem();
    boolean isAvailable();
}
