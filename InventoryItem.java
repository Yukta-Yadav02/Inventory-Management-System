public class InventoryItem {
    private int id;
    private String name;
    private int quantity;
    private double price;
    private String Description;

    public InventoryItem(int id, String name, int quantity, double price, String Description) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
        this.Description = Description;
    }

    // Getters and setters
    // toString method (optional)
}
