package customers;

import books.Book;

import java.util.ArrayList;
import java.util.List;

public class PremiumCustomer implements Customer {
    private String name;
    private List<Book> purchasedBooks;
    private String membershipId;

    public PremiumCustomer(String name,  String membershipId) {
        this.name = name;
        this.purchasedBooks = new ArrayList<Book>();
        this.membershipId = membershipId;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void buyBook(Book book) {
        purchasedBooks.add(book);
//        If the special discount is 5% of the purchase and not 5% of the book
//        double totalPrice= (book.getPrice()- book.calculateDiscount())*0.95;

//        Additional 5% discount from the original book price
        double totalDiscount = book.calculateDiscount() + book.getPrice() * 0.05;
        System.out.println(name + " (Premium) bought: " + book.getTitle() +
                " | Price after discount: $" +
                (book.getPrice() - totalDiscount));
//                totalPrice);//the other option
    }

    @Override
    public List<Book> getPurchasedBooks() {
        return purchasedBooks;
    }
}
