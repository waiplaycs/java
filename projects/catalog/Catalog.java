import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/**
 * Generic Catalog class to store and manage library items.
 * E represents the type of the item identifier.
 * T is restricted to any LibraryItem with identifier type E.
 */
public class Catalog<E, T extends LibraryItem<E>> {
    private Map<E, T> items = new HashMap<>();
    
    /**
     * Adds a new item to the catalog.
     * 
     * @param item The LibraryItem to add.
     */
    public void addItem(T item) {
        items.put(item.getItemID(), item);
        System.out.println("Item added successfully.");
    }
    
    /**
     * Removes an item from the catalog.
     * Throws an exception if the item with the provided ID does not exist.
     * 
     * @param itemID The identifier of the item to remove.
     * @throws Exception if the item is not found.
     */
    public void removeItem(E itemID) throws Exception {
        if (!items.containsKey(itemID)) {
            throw new Exception("Item with ID " + itemID + " does not exist.");
        }
        items.remove(itemID);
        System.out.println("Item removed successfully.");
    }
    
    /**
     * Retrieves a single item by its ID.
     * 
     * @param itemID The identifier of the item.
     * @return The LibraryItem if found, or null otherwise.
     */
    public T getItem(E itemID) {
        return items.get(itemID);
    }
    
    /**
     * Returns all items in the catalog.
     * 
     * @return A Collection of LibraryItems.
     */
    public Collection<T> getAllItems() {
        return items.values();
    }
    
    /**
     * Displays the current items in the catalog.
     */
    public void displayCatalog() {
        if (items.isEmpty()) {
            System.out.println("The catalog is empty.");
        } else {
            System.out.println("Catalog Items:");
            for (T item : items.values()) {
                System.out.println(item);
            }
        }
    }
}

