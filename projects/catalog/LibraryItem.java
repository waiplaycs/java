/**
 * Generic LibraryItem class.
 * The type parameter T represents the type of the itemID.
 */
public class LibraryItem<T> {
    private String title;
    private String author;
    private T itemID;
    
    /**
     * Constructor to initialize LibraryItem.
     * 
     * @param title  The title of the item.
     * @param author The author of the item.
     * @param itemID The unique identifier for the item.
     */
    public LibraryItem(String title, String author, T itemID) {
        this.title = title;
        this.author = author;
        this.itemID = itemID;
    }
    
    public String getTitle() {
        return title;
    }
    
    public String getAuthor() {
        return author;
    }
    
    public T getItemID() {
        return itemID;
    }
    
    @Override
    public String toString() {
        return "LibraryItem{" +
               "title='" + title + '\'' +
               ", author='" + author + '\'' +
               ", itemID=" + itemID +
               '}';
    }
}
