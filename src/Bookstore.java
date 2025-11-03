import books.Book;
import books.FictionBook;
import books.NonFictionBook;
import customers.Customer;
import customers.PremiumCustomer;
import customers.RegularCustomer;

public class Bookstore {
    public static void main(String[] args) {
        System.out.println("=== Welcome to the Bookstore System ===\n");

        // Create instances of books
        FictionBook book1 = new FictionBook("1984", "George Orwell", 29.99, "Dystopian");
        FictionBook book2 = new FictionBook("The Hobbit", "J.R.R. Tolkien", 24.99, "Fantasy");
        NonFictionBook book3 = new NonFictionBook("Sapiens", "Yuval Noah Harari", 34.99, "History");
        NonFictionBook book4 = new NonFictionBook("Educated", "Tara Westover", 27.99, "Memoir");

        // Display books and their discounts
        System.out.println("--- Available Books ---");
        displayBookInfo(book1);
        displayBookInfo(book2);
        displayBookInfo(book3);
        displayBookInfo(book4);

        System.out.println("\n=== Customer Purchases ===\n");

        // Create instances of customers
        RegularCustomer customer1 = new RegularCustomer("Alice Johnson");
        PremiumCustomer customer2 = new PremiumCustomer("Bob Smith", "PREM-12345");

        // Demonstrate purchasing process
        System.out.println("--- Regular Customer Purchases ---");
        customer1.buyBook(book1);
        customer1.buyBook(book3);

        System.out.println("\n--- Premium Customer Purchases ---");
        customer2.buyBook(book2);
        customer2.buyBook(book4);

        // Display purchased books summary
        System.out.println("\n=== Purchase Summary ===\n");
        displayCustomerPurchases(customer1);
        displayCustomerPurchases(customer2);
    }

    // Helper method to display book information and discount
    private static void displayBookInfo(Book book) {
        double discount = book.calculateDiscount();
        double finalPrice = book.getPrice() - discount;

        System.out.printf("'%s' by %s | Price: $%.2f | Discount: $%.2f | Final: $%.2f%n",
                book.getTitle(), book.getAuthor(), book.getPrice(), discount, finalPrice);
    }

    // Helper method to display customer's purchased books
    private static void displayCustomerPurchases(Customer customer) {
        System.out.println(customer.getName() + "'s Purchased Books:");

        if (customer.getPurchasedBooks().isEmpty()) {
            System.out.println("  No books purchased yet.");
        } else {
            for (Book book : customer.getPurchasedBooks()) {
                System.out.println("  - " + book.getTitle() + " by " + book.getAuthor());
            }
        }
        System.out.println();
    }
}