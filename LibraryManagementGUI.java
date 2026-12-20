package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

import model.Book;
import service.LibraryService;

public class LibraryManagementGUI extends JFrame {

    private JTextField txtId;
    private JTextField txtTitle;
    private JTextField txtAuthor;
    private JTextField txtPublisher;
    private JTextField txtQuantity;

    private JButton btnAdd;
    private JButton btnUpdate;
    private JButton btnDelete;
    private JButton btnSearch;
    private JButton btnClear;

    private JTable bookTable;
    private DefaultTableModel tableModel;

    private LibraryService libraryService;

    public LibraryManagementGUI() {

        libraryService = new LibraryService();

        setTitle("Library Management System");
        setSize(1100, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(
                new BorderLayout(10, 10));

        JLabel heading = new JLabel(
                "LIBRARY MANAGEMENT SYSTEM",
                SwingConstants.CENTER);

        heading.setFont(
                new Font("Arial", Font.BOLD, 25));

        mainPanel.add(heading, BorderLayout.NORTH);

        

        JPanel formPanel = new JPanel(
                new GridLayout(5, 2, 10, 15));

        formPanel.setBorder(
                BorderFactory.createTitledBorder(
                        "Book Information"));

        formPanel.add(new JLabel("Book ID:"));

        txtId = new JTextField();
        formPanel.add(txtId);

        formPanel.add(new JLabel("Book Title:"));

        txtTitle = new JTextField();
        formPanel.add(txtTitle);

        formPanel.add(new JLabel("Author:"));

        txtAuthor = new JTextField();
        formPanel.add(txtAuthor);

        formPanel.add(new JLabel("Publisher:"));

        txtPublisher = new JTextField();
        formPanel.add(txtPublisher);

        formPanel.add(new JLabel("Quantity:"));

        txtQuantity = new JTextField();
        formPanel.add(txtQuantity);

       
        String[] columns = {
            "Book ID",
            "Title",
            "Author",
            "Publisher",
            "Quantity"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(
                    int row, int column) {

                return false;
            }
        };

        bookTable = new JTable(tableModel);

        JScrollPane scrollPane =
                new JScrollPane(bookTable);

        scrollPane.setBorder(
                BorderFactory.createTitledBorder(
                        "Book Records"));

       
        JPanel centerPanel = new JPanel(
                new GridLayout(1, 2, 15, 15));

        centerPanel.add(formPanel);
        centerPanel.add(scrollPane);

        mainPanel.add(
                centerPanel, BorderLayout.CENTER);

      

        JPanel buttonPanel = new JPanel(
                new GridLayout(1, 5, 10, 10));

        btnAdd = new JButton("Add Book");
        btnUpdate = new JButton("Update");
        btnDelete = new JButton("Delete");
        btnSearch = new JButton("Search");
        btnClear = new JButton("Clear");

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnSearch);
        buttonPanel.add(btnClear);

        mainPanel.add(
                buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);

       

        btnAdd.addActionListener(
                e -> addBook());

        btnSearch.addActionListener(
                e -> searchBook());

        btnUpdate.addActionListener(
                e -> updateBook());

        btnDelete.addActionListener(
                e -> deleteBook());

        btnClear.addActionListener(
                e -> clearFields());

        bookTable.getSelectionModel()
                .addListSelectionListener(e -> {

                    if (!e.getValueIsAdjusting()) {
                        loadSelectedBook();
                    }
                });

        setVisible(true);
    }

   

    private void addBook() {

        if (!validateFields()) {
            return;
        }

        String id = txtId.getText().trim();
        String title = txtTitle.getText().trim();
        String author = txtAuthor.getText().trim();
        String publisher = txtPublisher.getText().trim();

        int quantity = Integer.parseInt(
                txtQuantity.getText().trim());

        Book book = new Book(
                id, title, author,
                publisher, quantity);

        boolean added = libraryService.addBook(book);

        if (added) {

            refreshTable();

            JOptionPane.showMessageDialog(
                    this,
                    "Book added successfully!");

            clearFields();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Book ID already exists!");
        }
    }

   

    private void searchBook() {

        String id = txtId.getText().trim();

        if (id.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter Book ID.");

            return;
        }

        Book book = libraryService.searchBook(id);

        if (book != null) {

            txtTitle.setText(book.getTitle());
            txtAuthor.setText(book.getAuthor());
            txtPublisher.setText(book.getPublisher());

            txtQuantity.setText(
                    String.valueOf(book.getQuantity()));

            JOptionPane.showMessageDialog(
                    this,
                    "Book found successfully!");

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Book not found!");
        }
    }

   

    private void updateBook() {

        if (!validateFields()) {
            return;
        }

        String id = txtId.getText().trim();
        String title = txtTitle.getText().trim();
        String author = txtAuthor.getText().trim();
        String publisher = txtPublisher.getText().trim();

        int quantity = Integer.parseInt(
                txtQuantity.getText().trim());

        boolean updated = libraryService.updateBook(
                id, title, author,
                publisher, quantity);

        if (updated) {

            refreshTable();

            JOptionPane.showMessageDialog(
                    this,
                    "Book updated successfully!");

            clearFields();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Book not found!");
        }
    }

   

    private void deleteBook() {

        String id = txtId.getText().trim();

        if (id.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter Book ID.");

            return;
        }

        Book book = libraryService.searchBook(id);

        if (book == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Book not found!");

            return;
        }

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this book?",
                "Delete Confirmation",
                JOptionPane.YES_NO_OPTION);

        if (choice == JOptionPane.YES_OPTION) {

            libraryService.deleteBook(id);

            refreshTable();

            JOptionPane.showMessageDialog(
                    this,
                    "Book deleted successfully!");

            clearFields();
        }
    }

 

    private void clearFields() {

        txtId.setText("");
        txtTitle.setText("");
        txtAuthor.setText("");
        txtPublisher.setText("");
        txtQuantity.setText("");

        bookTable.clearSelection();
    }

    

    private boolean validateFields() {

        String id = txtId.getText().trim();
        String title = txtTitle.getText().trim();
        String author = txtAuthor.getText().trim();
        String publisher = txtPublisher.getText().trim();
        String quantityText =
                txtQuantity.getText().trim();

        if (id.isEmpty() ||
            title.isEmpty() ||
            author.isEmpty() ||
            publisher.isEmpty() ||
            quantityText.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please fill in all fields.");

            return false;
        }

        try {

            int quantity = Integer.parseInt(quantityText);

            if (quantity < 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "Quantity cannot be negative.");

                return false;
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid quantity.");

            return false;
        }

        return true;
    }

   

    private void refreshTable() {

        tableModel.setRowCount(0);

        for (Book b : libraryService.getAllBooks()) {

            Object[] row = {
                b.getBookId(),
                b.getTitle(),
                b.getAuthor(),
                b.getPublisher(),
                b.getQuantity()
            };

            tableModel.addRow(row);
        }
    }

   

    private void loadSelectedBook() {

        int selectedRow = bookTable.getSelectedRow();

        if (selectedRow >= 0) {

            txtId.setText(
                    tableModel.getValueAt(
                            selectedRow, 0).toString());

            txtTitle.setText(
                    tableModel.getValueAt(
                            selectedRow, 1).toString());

            txtAuthor.setText(
                    tableModel.getValueAt(
                            selectedRow, 2).toString());

            txtPublisher.setText(
                    tableModel.getValueAt(
                            selectedRow, 3).toString());

            txtQuantity.setText(
                    tableModel.getValueAt(
                            selectedRow, 4).toString());
        }
    }
}
