package Project;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Cardigans extends JFrame {
    private JButton addToCartButton;
    private JButton commentsButton;
    private JButton homeButton;
    private JLabel trendyolLabel;

    public Cardigans() {
        // Set window title
        setTitle("Product Page");
        // Set window size
        setSize(800, 500);
        // Set layout
        setLayout(new BorderLayout());

        // Set background color to Trendyol color
        Color trendyolColor = new Color(250, 150, 60);
        getContentPane().setBackground(trendyolColor);

        // Create JLabel for "Trendyol" text
        trendyolLabel = new JLabel("Trendyol");
        trendyolLabel.setFont(new Font("Arial", Font.BOLD, 24));
        trendyolLabel.setHorizontalAlignment(SwingConstants.CENTER);
        trendyolLabel.setForeground(Color.WHITE);
        add(trendyolLabel, BorderLayout.NORTH);

        // Create panel for Product Page section
        JPanel productPanel = new JPanel(new BorderLayout());
        productPanel.setBorder(BorderFactory.createLineBorder(trendyolColor, 2));

        // Create JLabel for "Cardigans" title
        JLabel cardigansLabel = new JLabel(" Beige Cardigan Sweater for Women");
        cardigansLabel.setFont(new Font("Arial", Font.BOLD, 20));
        cardigansLabel.setHorizontalAlignment(SwingConstants.LEFT);
        cardigansLabel.setForeground(trendyolColor);
        productPanel.add(cardigansLabel, BorderLayout.NORTH);

        // Add product panel to the frame
        add(productPanel, BorderLayout.CENTER);

        // Create cardigan panel
        JPanel cardiganPanel = new JPanel(new BorderLayout());
        cardiganPanel.setBackground(Color.WHITE);

        // Add the cardigan picture to the cardigan panel
        String cardiganImagePath = "C:\\Users\\User\\OneDrive\\Resimler\\Saved Pictures\\clothe5.jpg";
        JLabel cardiganImageLabel = new JLabel();
        try {
            ImageIcon cardiganImageIcon = new ImageIcon(cardiganImagePath);
            Image scaledCardiganImage = cardiganImageIcon.getImage().getScaledInstance(300, 300, Image.SCALE_SMOOTH);
            cardiganImageLabel.setIcon(new ImageIcon(scaledCardiganImage));
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        cardiganPanel.add(cardiganImageLabel, BorderLayout.CENTER);
        double productPrice = 59.99; // Sample price


        // Add cardigan description
        String priceString = String.format("$%.2f", productPrice); // Format the price string

        JTextArea descriptionTextArea = new JTextArea("\n\nProduct details:\n" +
                "Color: Beige\n" +
                "Material: Mid-weight Knit\n" +
                "Neckline: V-neck\n" +
                "Closure: Buttons\n" +
                "Sleeve length: Long\n" +
                "Gender: Women\n"+
                "Hem length: Hip-length\n"+
                "Price: " + priceString  );
        descriptionTextArea.setFont(new Font("Arial", Font.BOLD, 20));
        descriptionTextArea.setEditable(false);
        descriptionTextArea.setBackground(Color.WHITE);
        cardiganPanel.add(descriptionTextArea, BorderLayout.EAST);

        // Add cardigan panel to the product panel
        productPanel.add(cardiganPanel, BorderLayout.CENTER);

        // Create buttons
        addToCartButton = new JButton("Add to Cart");
        commentsButton = new JButton("Comments");
        homeButton = new JButton("Home");

        // Add action listeners to the buttons
        addToCartButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Get product information
                String productName = "Cardigan";
                double productPrice = 59.99; // Sample price

                // Create an instance of MyCardPage only when adding a product
                MyCardPage cardPage = new MyCardPage();
                // Add the product to the card
                cardPage.addProductToCard(productName, productPrice);
                // Show the card page
                cardPage.setVisible(true);
            }
        });

        commentsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Open the CommentPage when the button is clicked
                CommentPage commentPage = new CommentPage();
                commentPage.setVisible(true);
            }
        });

        homeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Navigate to the Home page
                HomePage homePage = new HomePage();
                homePage.setVisible(true);
                dispose(); // Close the current window
            }
        });

        // Create button panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(trendyolColor);
        buttonPanel.add(addToCartButton);
        buttonPanel.add(commentsButton);
        buttonPanel.add(homeButton); // Add home button to the panel

        // Add button panel to the frame
        add(buttonPanel, BorderLayout.SOUTH);

        // Set window visibility
        setVisible(true);
        // Set default close operation
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        // Create an instance of Cardigans
        new Cardigans();
    }
}
