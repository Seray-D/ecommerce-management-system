package Project;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Loafers extends JFrame {
    private JButton addToCartButton;
    private JButton commentsButton; // Button for navigating to comments section
    private JLabel trendyolLabel;

    public Loafers() {
        // Set window title
        setTitle("Loafers");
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

        // Create JLabel for "Loafers" title
        JLabel loafersLabel = new JLabel(" Brown Leather Loafers for Men");
        loafersLabel.setFont(new Font("Arial", Font.BOLD, 20));
        loafersLabel.setHorizontalAlignment(SwingConstants.LEFT);
        loafersLabel.setForeground(trendyolColor);
        productPanel.add(loafersLabel, BorderLayout.NORTH);

        // Add product panel to the frame
        add(productPanel, BorderLayout.CENTER);

        // Create shoes panel
        JPanel shoesPanel = new JPanel(new BorderLayout());
        shoesPanel.setBackground(Color.WHITE);

        // Add the shoe picture to the shoes panel
        String shoeImagePath = "C:\\Users\\User\\OneDrive\\Resimler\\Saved Pictures\\shoe3.jpg";
        JLabel shoeImageLabel = new JLabel();
        try {
            ImageIcon shoeImageIcon = new ImageIcon(shoeImagePath);
            Image scaledShoeImage = shoeImageIcon.getImage().getScaledInstance(300, 300, Image.SCALE_SMOOTH);
            shoeImageLabel.setIcon(new ImageIcon(scaledShoeImage));
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        shoesPanel.add(shoeImageLabel, BorderLayout.CENTER);
        double productPrice = 79.99; // Sample price


        // Add shoe description
        String priceString = String.format("$%.2f", productPrice); // Format the price string

        JTextArea descriptionTextArea = new JTextArea("\n\nProduct details:\n" +
                "Color: Brown\n" +
                "Material: Smooth Leather\n" +
                "Style: Loafers\n" +
                "Toe: Rounded\n" +
                "Closure: Slip-On\n" +
                "Sole: Rubber\n" +
                "Occasion: Casual, Formal\n" +
                "Features: Single Saddle Across Instep\n"+
                "Price: " + priceString);
        descriptionTextArea.setFont(new Font("Arial", Font.BOLD, 20));
        descriptionTextArea.setEditable(false);
        descriptionTextArea.setBackground(Color.WHITE);
        shoesPanel.add(descriptionTextArea, BorderLayout.EAST);

        // Add shoes panel to the product panel
        productPanel.add(shoesPanel, BorderLayout.CENTER);

        // Create buttons
        addToCartButton = new JButton("Add to Cart");
        commentsButton = new JButton("Comments");
        JButton homeButton = new JButton("Home");

        // Add action listeners to the buttons
        addToCartButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Get product information
                String productName = "Loafers";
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
                // Create an instance of CommentPage
                CommentPage commentPage = new CommentPage();
                // Make the commentPage visible
                commentPage.setVisible(true);
                // Close the current Loafers frame
                dispose();
            }
        });

        homeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Create an instance of HomePage
                HomePage homePage = new HomePage();
                // Make the homePage visible
                homePage.setVisible(true);
                // Close the current Loafers frame
                dispose();
            }
        });

        // Create button panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(trendyolColor);
        buttonPanel.add(addToCartButton);
        buttonPanel.add(commentsButton); // Add the Comments button
        buttonPanel.add(homeButton);

        // Add button panel to the frame
        add(buttonPanel, BorderLayout.SOUTH);

        // Set window visibility
        setVisible(true);
        // Set default close operation
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        // Create an instance of Loafers
        new Loafers();
    }
}
