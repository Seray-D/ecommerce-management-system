package Project;

import javax.swing.*;
import java.awt.*;

public class CommentPage extends JFrame {
    public CommentPage() {
        // Set window title
        setTitle("Comment Page");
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
        JLabel trendyolLabel = new JLabel("Trendyol");
        trendyolLabel.setFont(new Font("Arial", Font.BOLD, 24));
        trendyolLabel.setHorizontalAlignment(SwingConstants.CENTER);
        trendyolLabel.setForeground(Color.WHITE);
        add(trendyolLabel, BorderLayout.NORTH);

        // Create panel for Comment section
        JPanel commentPanel = new JPanel(new BorderLayout());
        commentPanel.setBorder(BorderFactory.createLineBorder(trendyolColor, 2));

        // Create JLabel for "Comments" title
        JLabel commentsLabel = new JLabel(" Comments");
        commentsLabel.setFont(new Font("Arial", Font.BOLD, 20));
        commentsLabel.setHorizontalAlignment(SwingConstants.LEFT);
        commentsLabel.setForeground(trendyolColor);
        commentPanel.add(commentsLabel, BorderLayout.NORTH);

        // Create JTextArea for displaying user comments
        JTextArea commentTextArea = new JTextArea();
        commentTextArea.setFont(new Font("Arial", Font.PLAIN, 16));
        commentTextArea.setLineWrap(true); // Wrap text to next line if needed
        commentTextArea.setWrapStyleWord(true); // Wrap whole words
        commentTextArea.setEditable(false); // Make the text area read-only
        commentTextArea.setText("ZumraGndr: These shoes are amazing! So comfortable and stylish.\n\n" +
                "SerayDgdln: Great quality for the price. Highly recommend.\n\n" +
                "GamzeYldrm: Very satisfied with my purchase. Will buy again!\n\n" +
                "Ceren: Very good!\n\n");
        JScrollPane scrollPane = new JScrollPane(commentTextArea);
        commentPanel.add(scrollPane, BorderLayout.CENTER);

        // Add comment panel to the frame
        add(commentPanel, BorderLayout.CENTER);

        // Set default close operation
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Set window visibility
        setVisible(true);
    }
    

    public static void main(String[] args) {
        // Create an instance of CommentPage
        new CommentPage();
    }
}