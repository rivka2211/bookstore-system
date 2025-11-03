package customers;

import books.Book;

import java.util.ArrayList;
import java.util.List;

public class RegularCustomer implements Customer {

    private String name;
    private List<Book> purchasedBooks;

    public RegularCustomer(String name) {
        this.name = name;
        this.purchasedBooks = new ArrayList<Book>();
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void buyBook(Book book) {
        purchasedBooks.add(book);
        System.out.println(name + " bought: " + book.getTitle() +
                " | Price after discount: $" +
                (book.getPrice() - book.calculateDiscount()));
    }

    @Override
    public List<Book> getPurchasedBooks() {
        return purchasedBooks;
    }
}

