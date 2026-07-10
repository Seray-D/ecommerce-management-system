package Project;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class Belts extends JFrame {
    private JButton addToCartButton;
    private JButton commentsButton; // Button for navigating to comments section
    private JLabel trendyolLabel;

    public Belts() {
        // Set window title
        setTitle("Belts");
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

        // Create JLabel for "Belts" title
        JLabel beltsLabel = new JLabel(" Black Leather Belt for Men");
        beltsLabel.setFont(new Font("Arial", Font.BOLD, 20));
        beltsLabel.setHorizontalAlignment(SwingConstants.LEFT);
        beltsLabel.setForeground(trendyolColor);
        productPanel.add(beltsLabel, BorderLayout.NORTH);

        // Add product panel to the frame
        add(productPanel, BorderLayout.CENTER);

        // Create belt panel
        JPanel beltPanel = new JPanel(new BorderLayout());
        beltPanel.setBackground(Color.WHITE);

        // Add the belt picture to the belt panel
        String beltImagePath = "C:\\Users\\User\\OneDrive\\Resimler\\Saved Pictures\\acc6.jpg";
        JLabel beltImageLabel = new JLabel();
        try {
            ImageIcon beltImageIcon = new ImageIcon(beltImagePath);
            Image scaledBeltImage = beltImageIcon.getImage().getScaledInstance(300, 300, Image.SCALE_SMOOTH);
            beltImageLabel.setIcon(new ImageIcon(scaledBeltImage));
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        beltPanel.add(beltImageLabel, BorderLayout.CENTER);

     // Define the price variable
        double productPrice = 29.99; // Sample price

        // Add belt description including the price
        String priceString = String.format("$%.2f", productPrice); // Format the price string
        JTextArea descriptionTextArea = new JTextArea("\n\nProduct details:\n" +
                "Color: Black\n" +
                "Material: Leather\n" +
                "Style: Casual\n" +
                "Buckle: Silver\n" +
                "Width: 3.5 cm\n" +
                "Length: Adjustable\n" +
                "Price: " + priceString); // Include the formatted price string
        descriptionTextArea.setFont(new Font("Arial", Font.BOLD, 20));
        descriptionTextArea.setEditable(false);
        descriptionTextArea.setBackground(Color.WHITE);
        beltPanel.add(descriptionTextArea, BorderLayout.EAST);


        // Add belt panel to the product panel
        productPanel.add(beltPanel, BorderLayout.CENTER);

        // Create buttons
        addToCartButton = new JButton("Add to Cart");
        commentsButton = new JButton("Comments");
        JButton homeButton = new JButton("Home");

        // Add action listeners to the buttons
        addToCartButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Get product information
                String productName = "Belts";
                double productPrice = 29.99; // Sample price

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
                // Close the current Belts frame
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
                // Close the current Belts frame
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
        // Create an instance of Belts
        new Belts();
    }
}
