package Project;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Earrings extends JFrame {
    private JButton addToCartButton;
    private JButton commentsButton; // Button for navigating to comments section
    private JLabel trendyolLabel;

    public Earrings() {
        // Set window title
        setTitle("Earrings");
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

        // Create JLabel for "Earrings" title
        JLabel earringsLabel = new JLabel("Silver Earrings with Floral Design");
        earringsLabel.setFont(new Font("Arial", Font.BOLD, 20));
        earringsLabel.setHorizontalAlignment(SwingConstants.LEFT);
        earringsLabel.setForeground(trendyolColor);
        productPanel.add(earringsLabel, BorderLayout.NORTH);

        // Add product panel to the frame
        add(productPanel, BorderLayout.CENTER);

        // Create earrings panel
        JPanel earringsPanel = new JPanel(new BorderLayout());
        earringsPanel.setBackground(Color.WHITE);

        // Add the earrings picture to the earrings panel
        String earringsImagePath = "C:\\Users\\User\\OneDrive\\Resimler\\Saved Pictures\\acc5.jpg";
        JLabel earringsImageLabel = new JLabel();
        try {
            ImageIcon earringsImageIcon = new ImageIcon(earringsImagePath);
            Image scaledEarringsImage = earringsImageIcon.getImage().getScaledInstance(300, 300, Image.SCALE_SMOOTH);
            earringsImageLabel.setIcon(new ImageIcon(scaledEarringsImage));
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        earringsPanel.add(earringsImageLabel, BorderLayout.CENTER);
        double productPrice = 44.99; // Sample price

        // Add earrings description
        String priceString = String.format("$%.2f", productPrice); // Format the price string
        JTextArea descriptionTextArea = new JTextArea("\n\nProduct details:\n" +
                "Design: Floral\n" +
                "Material: Silver\n" +
                "Shape: Round\n" +
                "Box Color: White\n" +
                "Box Material: Textured\n"+
                "Price: " + priceString);
        descriptionTextArea.setFont(new Font("Arial", Font.BOLD, 20));
        descriptionTextArea.setEditable(false);
        descriptionTextArea.setBackground(Color.WHITE);
        earringsPanel.add(descriptionTextArea, BorderLayout.EAST);

        // Add earrings panel to the product panel
        productPanel.add(earringsPanel, BorderLayout.CENTER);

        // Create buttons
        addToCartButton = new JButton("Add to Cart");
        commentsButton = new JButton("Comments");
        JButton homeButton = new JButton("Home");

        // Add action listeners to the buttons
        addToCartButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Get product information
                String productName = "Earrings";
                double productPrice = 39.99; // Sample price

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
                // Close the current Earrings frame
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
                // Close the current Earrings frame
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
        // Create an instance of Earrings
        new Earrings();
    }
}
