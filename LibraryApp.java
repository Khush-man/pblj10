import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

class Book {
    String title, author;
    boolean issued;
    String issueDate, returnDate;

    Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.issued = false;
        this.issueDate = "";
        this.returnDate = "";
    }
}

public class LibraryApp extends JFrame implements ActionListener {
    private JTextField titleField, authorField;
    private JTextArea displayArea;
    private ArrayList<Book> books = new ArrayList<>();

    public LibraryApp() {
        // ---------- Window Settings ----------
        setTitle("📚 Library Book Management System");
        setSize(900, 700); // bigger window
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(20, 20));

        Font font = new Font("Segoe UI", Font.PLAIN, 20); // bigger font for text
        Font buttonFont = new Font("Segoe UI", Font.BOLD, 18);

        // ---------- Input Panel ----------
        JPanel inputPanel = new JPanel(new BorderLayout(15, 15));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Book Operations"));
        inputPanel.setFont(font);

        // Title + Author Row
        JPanel titleAuthorPanel = new JPanel(new GridLayout(1, 4, 15, 15));
        JLabel titleLabel = new JLabel("Book Title:");
        titleLabel.setFont(font);
        titleField = new JTextField();
        titleField.setFont(font);

        JLabel authorLabel = new JLabel("Author:");
        authorLabel.setFont(font);
        authorField = new JTextField();
        authorField.setFont(font);

        titleAuthorPanel.add(titleLabel);
        titleAuthorPanel.add(titleField);
        titleAuthorPanel.add(authorLabel);
        titleAuthorPanel.add(authorField);

        inputPanel.add(titleAuthorPanel, BorderLayout.NORTH);

        // ---------- Buttons ----------
        JPanel buttonPanel = new JPanel(new GridLayout(2, 3, 15, 15));

        JButton addButton = createStyledButton("Add Book", new Color(46, 204, 113), buttonFont);
        JButton deleteButton = createStyledButton("Delete Book", new Color(231, 76, 60), buttonFont);
        JButton issueButton = createStyledButton("Issue Book", new Color(52, 152, 219), buttonFont);
        JButton returnButton = createStyledButton("Return Book", new Color(241, 196, 15), buttonFont);
        JButton viewButton = createStyledButton("View Books", new Color(155, 89, 182), buttonFont);

        // Add Listeners
        addButton.addActionListener(this);
        deleteButton.addActionListener(this);
        issueButton.addActionListener(this);
        returnButton.addActionListener(this);
        viewButton.addActionListener(this);

        buttonPanel.add(addButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(issueButton);
        buttonPanel.add(returnButton);
        buttonPanel.add(viewButton);

        inputPanel.add(buttonPanel, BorderLayout.CENTER);
        add(inputPanel, BorderLayout.NORTH);

        // ---------- Display Area ----------
        displayArea = new JTextArea();
        displayArea.setFont(new Font("Consolas", Font.PLAIN, 18));
        displayArea.setEditable(false);
        displayArea.setBorder(BorderFactory.createTitledBorder("Book List"));
        add(new JScrollPane(displayArea), BorderLayout.CENTER);
    }

    // ---------- Action Handling ----------
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();
        String title = titleField.getText().trim();
        String author = authorField.getText().trim();

        switch (command) {
            case "Add Book":
                if (title.isEmpty() || author.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Please enter both title and author!");
                    return;
                }
                books.add(new Book(title, author));
                JOptionPane.showMessageDialog(this, "✅ Book Added Successfully!");
                clearFields();
                break;

            case "Delete Book":
                if (title.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Enter title to delete!");
                    return;
                }
                boolean removed = books.removeIf(b -> b.title.equalsIgnoreCase(title));
                JOptionPane.showMessageDialog(this, removed ? "🗑️ Book Deleted Successfully!" : "⚠️ Book Not Found!");
                clearFields();
                break;

            case "Issue Book":
                if (title.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Enter title to issue!");
                    return;
                }
                for (Book b : books) {
                    if (b.title.equalsIgnoreCase(title)) {
                        if (b.issued) {
                            JOptionPane.showMessageDialog(this, "⚠️ Book already issued!");
                        } else {
                            b.issued = true;
                            b.issueDate = new Date().toString();
                            JOptionPane.showMessageDialog(this, "📘 Book Issued Successfully!");
                        }
                        clearFields();
                        return;
                    }
                }
                JOptionPane.showMessageDialog(this, "⚠️ Book Not Found!");
                break;

            case "Return Book":
                if (title.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Enter title to return!");
                    return;
                }
                for (Book b : books) {
                    if (b.title.equalsIgnoreCase(title)) {
                        if (!b.issued) {
                            JOptionPane.showMessageDialog(this, "⚠️ Book was not issued!");
                        } else {
                            b.issued = false;
                            b.returnDate = new Date().toString();
                            JOptionPane.showMessageDialog(this, "📗 Book Returned Successfully!");
                        }
                        clearFields();
                        return;
                    }
                }
                JOptionPane.showMessageDialog(this, "⚠️ Book Not Found!");
                break;

            case "View Books":
                displayArea.setText("");
                if (books.isEmpty()) {
                    displayArea.setText("No books available.");
                } else {
                    for (Book b : books) {
                        displayArea.append("📚 Title: " + b.title + " | Author: " + b.author +
                                (b.issued ? " [Issued on: " + b.issueDate + "]" : " [Available]") + "\n\n");
                    }
                }
                break;
        }
    }

    // ---------- Helpers ----------
    private void clearFields() {
        titleField.setText("");
        authorField.setText("");
    }

    private JButton createStyledButton(String text, Color color, Font font) {
        JButton button = new JButton(text);
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(font);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        return button;
    }

    public static void main(String[] args) {
        new LibraryApp().setVisible(true);
    }
}
