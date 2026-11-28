
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class LibrarySearch extends JFrame {

    JTextField searchField;
    JComboBox<String> categoryBox;
    JTextArea resultsArea;
    JLabel statusLabel;

    ArrayList<String> books = new ArrayList<>();
    int currentIndex = 0;

    public LibrarySearch() {

        setTitle("Campus Library Search System");
        setSize(650, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        books.add("Java Programming - James Gosling");
        books.add("Python Basics - John Smith");
        books.add("Data Structures - Mark Allen");
        books.add("Artificial Intelligence - Stuart Russell");
        books.add("Database Management - Abraham Silberschatz");

        setLayout(new BorderLayout(10, 10));

        // Top panel
        JPanel topPanel = new JPanel(new BorderLayout(5, 10));

        JLabel titleLabel = new JLabel(
                "CAMPUS LIBRARY SEARCH",
                JLabel.CENTER);

        titleLabel.setFont(new Font("Arial", Font.BOLD, 22));

        topPanel.add(titleLabel, BorderLayout.NORTH);

        JPanel searchPanel = new JPanel(new FlowLayout());

        searchField = new JTextField(20);

        categoryBox = new JComboBox<>(
                new String[]{"All", "Programming",
                        "Data Structures", "Artificial Intelligence"});

        JButton searchButton = new JButton("Search");

        searchPanel.add(new JLabel("Search Book:"));
        searchPanel.add(searchField);
        searchPanel.add(categoryBox);
        searchPanel.add(searchButton);

        topPanel.add(searchPanel, BorderLayout.CENTER);

        add(topPanel, BorderLayout.NORTH);

        // Centre results panel
        resultsArea = new JTextArea();
        resultsArea.setEditable(false);
        resultsArea.setFont(new Font("Arial", Font.PLAIN, 15));

        JScrollPane scrollPane = new JScrollPane(resultsArea);

        JPanel centerPanel = new JPanel(new BorderLayout());

        centerPanel.setBorder(
                BorderFactory.createTitledBorder("Search Results"));

        centerPanel.add(scrollPane, BorderLayout.CENTER);

        add(centerPanel, BorderLayout.CENTER);

        // Bottom panel
        JPanel bottomPanel = new JPanel(new BorderLayout());

        JPanel buttonPanel = new JPanel(new FlowLayout());

        JButton prevButton = new JButton("Prev");
        JButton nextButton = new JButton("Next");
        JButton reserveButton = new JButton("Reserve");

        buttonPanel.add(prevButton);
        buttonPanel.add(nextButton);
        buttonPanel.add(reserveButton);

        statusLabel = new JLabel("Welcome to Campus Library");
        statusLabel.setBorder(
                BorderFactory.createEmptyBorder(5, 10, 5, 10));

        bottomPanel.add(buttonPanel, BorderLayout.CENTER);
        bottomPanel.add(statusLabel, BorderLayout.SOUTH);

        add(bottomPanel, BorderLayout.SOUTH);

        // Search action
        searchButton.addActionListener(e -> {

            String keyword = searchField.getText().trim();

            if (keyword.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Please enter a book name.");
                return;
            }

            resultsArea.setText("");
            currentIndex = 0;

            String category =
                    categoryBox.getSelectedItem().toString();

            int count = 0;

            for (String book : books) {

                boolean matchesKeyword =
                        book.toLowerCase().contains(
                                keyword.toLowerCase());

                boolean matchesCategory =
                        category.equals("All")
                        || (category.equals("Programming")
                        && book.toLowerCase().contains("programming"))
                        || (category.equals("Data Structures")
                        && book.toLowerCase().contains("data structures"))
                        || (category.equals("Artificial Intelligence")
                        && book.toLowerCase().contains("artificial intelligence"));

                if (matchesKeyword && matchesCategory) {
                    resultsArea.append(book + "\n");
                    count++;
                }
            }

            if (count == 0) {
                resultsArea.setText("No books found.");
                statusLabel.setText("No results found.");
            } else {
                statusLabel.setText(count + " book(s) found.");
            }
        });

        // Previous button
        prevButton.addActionListener(e -> {

            if (currentIndex > 0) {
                currentIndex--;
                statusLabel.setText(
                        "Previous result selected: " + (currentIndex + 1));
            } else {
                statusLabel.setText("This is the first result.");
            }
        });

        // Next button
        nextButton.addActionListener(e -> {

            currentIndex++;
            statusLabel.setText(
                    "Next result selected: " + (currentIndex + 1));
        });

        // Reserve button
        reserveButton.addActionListener(e -> {

            if (resultsArea.getText().isEmpty()
                    || resultsArea.getText().equals("No books found.")) {

                JOptionPane.showMessageDialog(this,
                        "Search for a book first.");
            } else {

                JOptionPane.showMessageDialog(this,
                        "Book reservation request submitted!");

                statusLabel.setText("Reservation request submitted.");
            }
        });
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new LibrarySearch().setVisible(true);
        });
    }
}
