Inventory Management System
📌 Overview
This Java-based Inventory Management System demonstrates the use of OOP concepts, Generics, and Java Collections Framework to manage items, orders, recently viewed products, and wishlists.
It’s built in milestones for modular development and testing.

🚀 Features by Milestone
Milestone 1: Item Class Hierarchy
Base class: Item with attributes:

String id (unique)

String name

double price

int quantity

Subclasses:

Electronics → int warranty

Clothing → String size

Book → String author

Implements Comparable<Item> to sort items alphabetically by name.

Tested by creating and sorting multiple items.

Milestone 2: Generic Inventory Management
Generic class:

java
Copy
Edit
class Inventory<T extends Item>
Uses HashMap<String, T> to store items (id as key).

Core methods:

addItem(T item)

removeItem(String id)

getItem(String id)

getAllItems()

Prevents duplicate IDs.

Milestone 3: Recently Viewed Items
Uses LinkedList<Item> to store recently viewed products.

Methods:

addRecentlyViewedItem(Item item) → Removes duplicates and keeps list size ≤ 10.

Tested by adding >10 items and verifying oldest removal.

Milestone 4: Order Processing with Priority Queue
Order class with:

String orderId

boolean isExpress (true → higher priority)

Uses PriorityQueue<Order> to process express orders first.

Methods:

addOrder(Order order)

processOrder() → Removes highest priority order.

Milestone 5: Sorting & Filtering Options
Custom Comparators for:

price

quantity

Filtering methods in Inventory:

filterByPriceRange(min, max)

filterByAvailability() → quantity > 0

Tested sorting & filtering with item lists.

Milestone 6: Customer Wishlist
Uses Set<Item> to store unique wishlist items.

Methods:

addToWishlist(Item item)

removeFromWishlist(Item item)

Prevents duplicates automatically.

🛠 Technologies Used
Java 8+

OOP Principles (Inheritance, Polymorphism, Encapsulation)

Generics

Collections Framework (HashMap, LinkedList, PriorityQueue, Set)

Comparable & Comparator

📂 Project Structure
css
Copy
Edit
src/
│
├── Item.java
├── Electronics.java
├── Clothing.java
├── Book.java
├── Inventory.java
├── RecentlyViewed.java
├── Order.java
├── Wishlist.java
└── MainTest.java
▶️ How to Run
Clone the repository

bash
Copy
Edit
git clone https://github.com/your-repo/inventory-management.git
cd inventory-management
Compile Java files

bash
Copy
Edit
javac src/*.java
Run main program

bash
Copy
Edit
java -cp src MainTest
✅ Example Output
yaml
Copy
Edit
Sorted Items by Name:
[Book: Harry Potter, Electronics: Laptop, Clothing: T-Shirt]

Recently Viewed Items:
[Item 2, Item 3, ..., Item 11]  // Oldest removed

Order Processing:
Processing Express Order: O102
Processing Regular Order: O105
