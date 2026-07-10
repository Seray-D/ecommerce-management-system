package Project;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class StockUpdater {
    // JDBC URL, username, and password
    private static final String JDBC_URL = "jdbc:mysql://localhost:3306/trendyol_db";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "S7300#jqer";

    // SQL statement to update stock quantity
    private static final String SQL_UPDATE_STOCK = "UPDATE products SET stock_quantity = stock_quantity - ? WHERE product_id = ?";

    public static void updateStockQuantity(int productId, int quantity) {
        try (Connection connection = DriverManager.getConnection(JDBC_URL, USERNAME, PASSWORD);
             PreparedStatement preparedStatement = connection.prepareStatement(SQL_UPDATE_STOCK)) {
            // Set parameters for the SQL statement
            preparedStatement.setInt(1, quantity);
            preparedStatement.setInt(2, productId);

            // Execute the SQL statement
            int rowsAffected = preparedStatement.executeUpdate();

            // Check if the update was successful
            if (rowsAffected > 0) {
                System.out.println("Stock updated successfully.");
            } else {
                System.out.println("No products updated. Please check the product ID.");
            }
        } catch (SQLException e) {
            System.err.println("Error updating stock quantity: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        // Example usage: Update the stock quantity for product ID 1 with a quantity of 5
        updateStockQuantity(1, 5);
    }
}
