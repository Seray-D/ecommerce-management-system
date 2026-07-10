package Project;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Skirts extends JFrame {
    private JButton addToCartButton;
    private JButton commentsButton; // Button for navigating to comments section
    private JLabel trendyolLabel;

    public Skirts() {
        // Set window title
        setTitle("Skirt");
        // Set window size
        setSize(800, 500);
        // Set layout
        setLayout(new BorderLayout());
        setResizable(false);
        setLocationRelativeTo(null);

        // Set background color to Trendyol color
        Color trendyolColor = new Color(250, 130, 60);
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

        // Create JLabel for "Brown Pleated Skirt with Belt" title
        JLabel classySkirtLabel = new JLabel(" Brown Pleated Skirt with Belt");
        classySkirtLabel.setFont(new Font("Arial", Font.BOLD, 20));
        classySkirtLabel.setHorizontalAlignment(SwingConstants.LEFT);
        classySkirtLabel.setForeground(trendyolColor);
        productPanel.add(classySkirtLabel, BorderLayout.NORTH);

        // Add product panel to the frame
        add(productPanel, BorderLayout.CENTER);

        // Create skirt panel
        JPanel skirtPanel = new JPanel(new BorderLayout());
        skirtPanel.setBackground(Color.WHITE); // White surface

        // Add the skirt picture to the skirt panel
        String skirtImagePath = "C:\\Users\\User\\OneDrive\\Resimler\\Saved Pictures\\clothe6.jpg";
        JLabel skirtImageLabel = new JLabel();
        try {
            ImageIcon skirtImageIcon = new ImageIcon(skirtImagePath);
            Image scaledSkirtImage = skirtImageIcon.getImage().getScaledInstance(300, 300, Image.SCALE_SMOOTH);
            skirtImageLabel.setIcon(new ImageIcon(scaledSkirtImage));
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        skirtPanel.add(skirtImageLabel, BorderLayout.CENTER);

        JTextArea descriptionTextArea = new JTextArea("\n\nProduct details:\n" +
                "Color: Brown\n" +
                "Material: Shiny\n" +
                "Belt Color: Brown\n" +
                "Buckle: Silver\n" +
                "Style: Pleated\n" +
                "Closure: Belt\n");

        descriptionTextArea.setFont(new Font("Arial", Font.BOLD, 20));
        descriptionTextArea.setEditable(false);
        descriptionTextArea.setBackground(Color.WHITE); // White surface
        skirtPanel.add(descriptionTextArea, BorderLayout.EAST);

        // Add price label
        JLabel priceLabel = new JLabel("Price: $74.99");
        priceLabel.setFont(new Font("Arial", Font.BOLD, 20));
        priceLabel.setHorizontalAlignment(SwingConstants.CENTER);
        skirtPanel.add(priceLabel, BorderLayout.SOUTH);

        // Add skirt panel to the product panel
        productPanel.add(skirtPanel, BorderLayout.CENTER);

        // Create buttons
        addToCartButton = new JButton("Add to Cart");
        commentsButton = new JButton("Comments");
        JButton homeButton = new JButton("Home");

        // Add action listeners to the buttons
        addToCartButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Get product information
                String productName = "Skirt";
                double productPrice = 74.99; // Sample price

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
                ClothesComment commentPage = new ClothesComment();
                // Make the commentPage visible
                commentPage.setVisible(true);
                // Close the current Skirts frame
            }
        });

        homeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Create an instance of HomePage
                HomePage homePage = new HomePage();
                // Make the homePage visible
                homePage.setVisible(true);
                // Close the current Skirts frame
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
        // Create an instance of Skirts
        new Skirts();
    }
}
