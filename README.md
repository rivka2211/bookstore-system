# 📚 Bookstore Management System

A Java-based Object-Oriented Programming project demonstrating core OOP principles through a simple bookstore simulation.

## 🎯 Project Overview

This system manages books and customers in a bookstore, showcasing different types of books with unique discount models and customer types with varying purchasing behaviors.

## ✨ Features

- **Book Management**: Support for Fiction and Non-Fiction books with different discount rates
- **Customer Types**: Regular and Premium customers with distinct purchasing privileges
- **Dynamic Pricing**: Automatic discount calculation based on book type and customer status
- **Purchase Tracking**: Track customer purchase history

## 🏗️ OOP Concepts Demonstrated

- **Abstract Classes**: `Book` as a base template for all book types
- **Inheritance**: `FictionBook` and `NonFictionBook` extend `Book`
- **Interfaces**: `Customer` interface defining customer behavior
- **Polymorphism**: Dynamic binding through `calculateDiscount()` method
- **Encapsulation**: Private, protected, and public access modifiers
- **Method Overriding**: Customized behavior in subclasses


## 🔧 Class Hierarchy

```
Book (Abstract)
├── FictionBook (10% discount)
└── NonFictionBook (5% discount)

Customer (Interface)
├── RegularCustomer (standard pricing)
└── PremiumCustomer (additional 5% discount)
```

## 💡 How It Works

### Books
- **Fiction Books**: Receive 10% discount on the original price
- **Non-Fiction Books**: Receive 5% discount on the original price

### Customers
- **Regular Customers**: Purchase books at discounted prices
- **Premium Customers**: Receive an additional 5% discount on top of book discounts

## 🚀 Getting Started

### Prerequisites
- Java JDK 8 or higher
- Any Java IDE (IntelliJ IDEA, Eclipse, VS Code)

### Running the Project

1. Clone the repository:
```bash
git clone https://github.com/rivka2211/bookstore-system.git
```

2. Navigate to the project directory:
```bash
cd bookstore-system
```

3. Compile the Java files:
```bash
javac bookstore/*.java
```

4. Run the main class:
```bash
java bookstore.Bookstore
```

## 📊 Sample Output

```
=== Welcome to the Bookstore System ===

--- Available Books ---
'1984' by George Orwell | Price: $29.99 | Discount: $3.00 | Final: $26.99
'The Hobbit' by J.R.R. Tolkien | Price: $24.99 | Discount: $2.50 | Final: $22.49
...

=== Customer Purchases ===

--- Regular Customer Purchases ---
Alice Johnson bought: 1984 | Price after discount: $26.99
...

--- Premium Customer Purchases ---
Bob Smith (Premium) bought: The Hobbit | Price after discount: $21.24
...
```

## 🎓 Learning Outcomes

This project demonstrates:
- Proper use of abstract classes vs interfaces
- Implementation of inheritance hierarchies
- Application of polymorphism and dynamic binding
- Effective encapsulation with access modifiers
- Clean code organization and design patterns


## 🤝 Contributing

This is an educational project. Feel free to fork and experiment!

## 📄 License

This project is open source and available under the [MIT License](LICENSE).

## 👤 Author

Created as part of an Object-Oriented Programming course exercise.

---

**Note**: This is a demonstration project focused on OOP principles, not a production-ready application.
