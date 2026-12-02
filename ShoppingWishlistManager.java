
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Comparator;
import java.util.Scanner;
import java.util.Locale;

// Class 1: Product
class Product {
    private int productId;
    private String name;
    private String category;
    private double price;

    public Product(int productId, String name, String category, double price) {
        this.productId = productId;
        this.name = name;
        this.category = category;
        this.price = price;
    }

    public int getProductId() {
        return productId;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return String.format(Locale.US,
                "%-8d %-22s %-18s %10.2f",
                productId, name, category, price);
    }
}

// Class 2: WishlistManager
class WishlistManager {

    private ArrayList<Product> wishlist;

    public WishlistManager() {
        wishlist = new ArrayList<>();
    }

    // Add product
    public boolean addProduct(Product p) {

        for (Product product : wishlist) {
            if (product.getProductId() == p.getProductId()) {
                return false;
            }
        }

        wishlist.add(p);
        return true;
    }

    // Display wishlist
    public void displayWishlist() {

        if (wishlist.isEmpty()) {
            System.out.println("\nYour wishlist is empty.");
            return;
        }

        System.out.println("\n---------------- WISHLIST ----------------");

        System.out.printf("%-8s %-22s %-18s %10s%n",
                "ID", "PRODUCT NAME", "CATEGORY", "PRICE");

        for (Product p : wishlist) {
            System.out.println(p);
        }

        System.out.println("------------------------------------------");
    }

    // Search product by ID
    public Product searchById(int id) {

        for (Product p : wishlist) {
            if (p.getProductId() == id) {
                return p;
            }
        }

        return null;
    }

    // Search product by name
    public Product searchByName(String name) {

        for (Product p : wishlist) {
            if (p.getName().equalsIgnoreCase(name)) {
                return p;
            }
        }

        return null;
    }

    // Remove product
    public boolean removeProduct(int id) {

        Product p = searchById(id);

        if (p != null) {
            wishlist.remove(p);
            return true;
        }

        return false;
    }

    // Sort by name
    public void sortByName() {

        wishlist.sort(
            Comparator.comparing(
                Product::getName,
                String.CASE_INSENSITIVE_ORDER
            )
        );

        System.out.println("\nWishlist sorted by name.");
        displayWishlist();
    }

    // Sort by price (ascending)
    public void sortByPriceAscending() {

        wishlist.sort(
            Comparator.comparingDouble(Product::getPrice)
        );

        System.out.println("\nWishlist sorted by price (Low to High).");
        displayWishlist();
    }

    // Sort by price (descending)
    public void sortByPriceDescending() {

        wishlist.sort(
            Comparator.comparingDouble(Product::getPrice).reversed()
        );

        System.out.println("\nWishlist sorted by price (High to Low).");
        displayWishlist();
    }
}

// Class 3: RecentProductList
class RecentProductList {

    private LinkedList<Product> recent;
    private static final int MAX_RECENT = 10;

    public RecentProductList() {
        recent = new LinkedList<>();
    }

    // Add recently viewed product
    public void addRecent(Product p) {

        // Remove duplicate entry if already present
        recent.removeIf(
            product -> product.getProductId() == p.getProductId()
        );

        // Add latest viewed product at the beginning
        recent.addFirst(p);

        // Maintain maximum 10 recent products
        if (recent.size() > MAX_RECENT) {
            recent.removeLast();
        }
    }

    // Display recently viewed products
    public void displayRecent() {

        if (recent.isEmpty()) {
            System.out.println("\nNo recently viewed products.");
            return;
        }

        System.out.println("\n-------- RECENTLY VIEWED PRODUCTS --------");

        System.out.printf("%-8s %-22s %-18s %10s%n",
                "ID", "PRODUCT NAME", "CATEGORY", "PRICE");

        for (Product p : recent) {
            System.out.println(p);
        }

        System.out.println("------------------------------------------");
    }

    // Remove product from recent list
    public void removeRecent(int id) {

        recent.removeIf(
            product -> product.getProductId() == id
        );
    }

    // Clear recent list
    public void clearRecent() {
        recent.clear();
    }
}

// Class 4: Main Application
public class ShoppingWishlistManager {

    static Scanner sc = new Scanner(System.in);

    static WishlistManager manager = new WishlistManager();

    static RecentProductList recentList = new RecentProductList();

    // Read integer safely
    public static int readInt(String message) {

        while (true) {
            System.out.print(message);

            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Enter a valid integer.");
            }
        }
    }

    // Read non-empty text
    public static String readText(String message) {

        while (true) {
            System.out.print(message);

            String value = sc.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }

            System.out.println("Input cannot be empty!");
        }
    }

    // Read valid price
    public static double readPrice() {

        while (true) {
            System.out.print("Enter product price: ");

            try {
                double price = Double.parseDouble(sc.nextLine().trim());

                if (Double.isFinite(price) && price >= 0) {
                    return price;
                }

                System.out.println("Price cannot be negative or invalid!");

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid price!");
            }
        }
    }

    // Add product
    public static void addProduct() {

        System.out.println("\n------- ADD PRODUCT -------");

        int id;

        while (true) {
            id = readInt("Enter Product ID: ");

            if (id <= 0) {
                System.out.println("Product ID must be positive!");
            } else if (manager.searchById(id) != null) {
                System.out.println("Product ID already exists!");
            } else {
                break;
            }
        }

        String name = readText("Enter Product Name: ");

        String category = readText("Enter Category: ");

        double price = readPrice();

        Product p = new Product(id, name, category, price);

        if (manager.addProduct(p)) {
            System.out.println("\nProduct added successfully!");
        } else {
            System.out.println("\nProduct could not be added!");
        }
    }

    // Search product
    public static void searchProduct() {

        System.out.println("\n------- SEARCH PRODUCT -------");

        System.out.println("1. Search by Product ID");
        System.out.println("2. Search by Product Name");

        int choice = readInt("Enter your choice: ");

        Product p = null;

        if (choice == 1) {

            int id = readInt("Enter Product ID: ");

            p = manager.searchById(id);

        } else if (choice == 2) {

            String name = readText("Enter Product Name: ");

            p = manager.searchByName(name);

        } else {

            System.out.println("Invalid search choice!");
            return;
        }

        if (p != null) {

            System.out.println("\nProduct found!");
            System.out.printf("%-8s %-22s %-18s %10s%n",
                    "ID", "PRODUCT NAME", "CATEGORY", "PRICE");

            System.out.println(p);

            // Add found product to recently viewed list
            recentList.addRecent(p);

        } else {

            System.out.println("\nProduct not found in wishlist.");
        }
    }

    // Remove product
    public static void removeProduct() {

        System.out.println("\n------- REMOVE PRODUCT -------");

        int id = readInt("Enter Product ID to remove: ");

        if (manager.removeProduct(id)) {

            recentList.removeRecent(id);

            System.out.println("\nProduct removed successfully!");

        } else {

            System.out.println("\nProduct not found!");
        }
    }

    // Main menu
    public static void showMenu() {

        int choice;

        do {

            System.out.println("\n======================================");
            System.out.println("       SHOPPING WISHLIST MANAGER");
            System.out.println("======================================");

            System.out.println("1. Add Product");
            System.out.println("2. View Wishlist");
            System.out.println("3. Search Product");
            System.out.println("4. Remove Product");
            System.out.println("5. Sort by Name");
            System.out.println("6. Sort by Price (Low to High)");
            System.out.println("7. Sort by Price (High to Low)");
            System.out.println("8. View Recently Viewed Products");
            System.out.println("9. Exit");

            System.out.println("======================================");

            choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    addProduct();
                    break;

                case 2:
                    manager.displayWishlist();
                    break;

                case 3:
                    searchProduct();
                    break;

                case 4:
                    removeProduct();
                    break;

                case 5:
                    manager.sortByName();
                    break;

                case 6:
                    manager.sortByPriceAscending();
                    break;

                case 7:
                    manager.sortByPriceDescending();
                    break;

                case 8:
                    recentList.displayRecent();
                    break;

                case 9:
                    System.out.println("\nThank you for using");
                    System.out.println("Shopping Wishlist Manager!");
                    System.out.println("Exiting application...");
                    break;

                default:
                    System.out.println("\nInvalid choice! Try again.");
            }

        } while (choice != 9);
    }

    public static void main(String[] args) {

        System.out.println("Welcome to Shopping Wishlist Manager!");

        showMenu();

        sc.close();
    }
}
