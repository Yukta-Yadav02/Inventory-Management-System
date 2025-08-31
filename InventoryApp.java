import java.util.List;

public class InventoryApp {

    public static void main(String[] args) {
        InventoryManager manager = new InventoryManager();

        // Adding items
        manager.addItem(new InventoryItem(0, "Laptop", 10, 1500.00, "ABC Electronics"));
        manager.addItem(new InventoryItem(0, "Mouse", 50, 20.00, "XYZ Description"));

        // Retrieving all items
        List<InventoryItem> items = manager.getAllItems();
        items.forEach(System.out::println);

        // Updating an item
        InventoryItem itemToUpdate = items.get(0);
        itemToUpdate.setQuantity(15);
        manager.updateItem(itemToUpdate);

        // Deleting an item
        manager.deleteItem(items.get(1).getId());
    }
}
