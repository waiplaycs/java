import java.util.Scanner;

/**
 * Main class with a simple command-line interface to interact with the catalog.
 * It also includes a basic testing method for the catalog and LibraryItem class.
 */
public class Main {
    public static void main(String[] args) {
        // Create a catalog where the item ID is a String.
        Catalog<String, LibraryItem<String>> catalog = new Catalog<>();
        Scanner scanner = new Scanner(System.in);
        boolean exit = false;
        
        while (!exit) {
            System.out.println("\nLibrary Catalog Menu:");
            System.out.println("1. Add Library Item");
            System.out.println("2. Remove Library Item");
            System.out.println("3. View Catalog");
            System.out.println("4. Run Tests");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline
            
            switch (choice) {
                case 1:
                    System.out.print("Enter item title: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter item author: ");
                    String author = scanner.nextLine();
                    System.out.print("Enter item ID: ");
                    String id = scanner.nextLine();
                    
                    LibraryItem<String> item = new LibraryItem<>(title, author, id);
                    catalog.addItem(item);
                    break;
                case 2:
                    System.out.print("Enter item ID to remove: ");
                    String removeId = scanner.nextLine();
                    try {
                        catalog.removeItem(removeId);
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case 3:
                    catalog.displayCatalog();
                    break;
                case 4:
                    runTests();
                    break;
                case 5:
                    exit = true;
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
        scanner.close();
    }
    
    /**
     * A simple testing method that verifies adding and removing items,
     * as well as error handling when removing a non-existent item.
     */
    private static void runTests() {
        System.out.println("\nRunning tests...");
        Catalog<String, LibraryItem<String>> testCatalog = new Catalog<>();
        
        // Test: Adding an item
        LibraryItem<String> testItem = new LibraryItem<>("Test Title", "Test Author", "T001");
        testCatalog.addItem(testItem);
        if (testCatalog.getItem("T001") == null) {
            System.out.println("Test failed: Item was not added.");
            return;
        }
        
        // Test: Removing the item
        try {
            testCatalog.removeItem("T001");
        } catch (Exception e) {
            System.out.println("Test failed: " + e.getMessage());
            return;
        }
        if (testCatalog.getItem("T001") != null) {
            System.out.println("Test failed: Item was not removed.");
            return;
        }
        
        // Test: Removing non-existent item should throw exception
        try {
            testCatalog.removeItem("T002");
            System.out.println("Test failed: No exception thrown for non-existent item.");
            return;
        } catch (Exception e) {
            System.out.println("Caught expected exception: " + e.getMessage());
        }
        
        System.out.println("All tests passed successfully.");
    }
}
