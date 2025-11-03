package customers;

import books.Book;

import java.util.List;

public interface Customer {
    String getName(); //returns the name of the customer

    void buyBook(Book book);// processes the purchase of a book

    List<Book> getPurchasedBooks();//returns a list of books purchased by the customer
}
