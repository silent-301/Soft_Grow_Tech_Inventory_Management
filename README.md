# Inventory Management System (Project - 2)

A fully functional Java Swing GUI application developed for **Soft Grow Tech**. This system allows users to manage products and track transactions efficiently.

## Features
- **Dashboard**: Real-time summary of total products and total inventory value.
- **Product Management**: Add, view, and list products with details like Category, Quantity, and Price.
- **Transaction History**: Record "Stock In" and "Stock Out" transactions with automated inventory updates.
- **Persistence**: Data is automatically saved to local `.dat` files using Java Serialization.
- **Professional UI**: Sidebar navigation, consistent color palette, and modern layout.

## How to Run
1. Ensure you have Java 11 or higher installed.
2. Double-click `run.bat` in the root folder.
3. Or run the following command in your terminal:
   ```bash
   java -cp bin com.softgrowtech.inventory.Main
   ```

## Project Structure
- `src/`: Source code.
- `bin/`: Compiled class files.
- `products.dat`: Local database for products (generated on first run).
- `transactions.dat`: Local database for transactions (generated on first run).
