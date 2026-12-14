
/*
 * Name: Peter Ddamulira
 * Course: CSD420 - Advanced Java Programming
 * Assignment: Module 10.2 Programming Assignment
 * Date: December 13, 2026
 *
 * Description:
 * This application uses Java Swing and JDBC to display
 * and update fan information stored in a MySQL database.
 * The database and fans table are created externally.
 */

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.sql.*;

public class DdamuliraStoreData {

    // Database connection settings.
    private static final String URL =
            "jdbc:mysql://localhost:3306/databasedb";

    private static final String USER = "student1";
    private static final String PASSWORD = "pass";

    // Interface components.
    private final JTextField idField = new JTextField(20);
    private final JTextField firstNameField = new JTextField(20);
    private final JTextField lastNameField = new JTextField(20);
    private final JTextField favoriteTeamField = new JTextField(20);

    private final JLabel statusLabel =
            new JLabel("Enter a fan ID to display a record.");

    private Integer displayedId = null;

    /**
     * Creates and displays the fan information interface.
     */
    public void storeData() {

        JFrame frame = new JFrame("Fan Information Management System");

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(680, 520);
        frame.setLocationRelativeTo(null);
        frame.setResizable(true);
        frame.setMinimumSize(new Dimension(680, 520));

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));

        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(new EmptyBorder(25, 30, 20, 30));

        // Application heading.
        JPanel headerPanel = new JPanel(new GridLayout(2, 1));
        headerPanel.setBackground(Color.WHITE);

        JLabel titleLabel = new JLabel(
                "Fan Information Management", SwingConstants.CENTER);

        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(new Color(25, 45, 75));

        JLabel subtitleLabel = new JLabel(
                "CSD420 | Module 10.2", SwingConstants.CENTER);

        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        subtitleLabel.setForeground(Color.GRAY);

        headerPanel.add(titleLabel);
        headerPanel.add(subtitleLabel);

        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // Form fields.
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);

        addFormField(formPanel, "Fan ID:", idField, 0);
        addFormField(formPanel, "First Name:", firstNameField, 1);
        addFormField(formPanel, "Last Name:", lastNameField, 2);
        addFormField(formPanel, "Favorite Team:", favoriteTeamField, 3);

        mainPanel.add(formPanel, BorderLayout.CENTER);

        // Display and Update buttons.
        JButton displayButton = new JButton("Display");
        JButton updateButton = new JButton("Update");

        styleButton(displayButton, new Color(36, 86, 166));
        styleButton(updateButton, new Color(24, 120, 73));

        displayButton.addActionListener(e -> displayRecord());
        updateButton.addActionListener(e -> updateRecord());

        JPanel buttonPanel = new JPanel(new FlowLayout(
                FlowLayout.CENTER, 15, 5));

        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.add(displayButton);
        buttonPanel.add(updateButton);

        // Status and footer.
        statusLabel.setHorizontalAlignment(SwingConstants.CENTER);
        statusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));

        JLabel footerLabel = new JLabel(
                "Developed by Peter Ddamulira",
                SwingConstants.CENTER);

        footerLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        footerLabel.setForeground(Color.GRAY);

        JPanel bottomPanel = new JPanel(new GridLayout(3, 1, 5, 5));
        bottomPanel.setBackground(Color.WHITE);

        bottomPanel.add(buttonPanel);
        bottomPanel.add(statusLabel);
        bottomPanel.add(footerLabel);

        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        frame.setContentPane(mainPanel);
        frame.getRootPane().setDefaultButton(displayButton);
        frame.setVisible(true);
    }

    /**
     * Adds a label and text field to the form.
     */
    private void addFormField(JPanel panel, String label,
                              JTextField field, int row) {

        GridBagConstraints constraints = new GridBagConstraints();

        constraints.insets = new Insets(8, 8, 8, 8);
        constraints.gridy = row;
        constraints.gridx = 0;
        constraints.anchor = GridBagConstraints.WEST;

        JLabel fieldLabel = new JLabel(label);
        fieldLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        fieldLabel.setPreferredSize(new Dimension(145, 32));
        fieldLabel.setMinimumSize(new Dimension(145, 32));

        panel.add(fieldLabel, constraints);

        constraints.gridx = 1;
        constraints.weightx = 1.0;
        constraints.fill = GridBagConstraints.HORIZONTAL;

        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setPreferredSize(new Dimension(250, 32));

        panel.add(field, constraints);
    }

    /**
     * Applies consistent button styling.
     */
    private void styleButton(JButton button, Color color) {

        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setPreferredSize(new Dimension(125, 36));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    /**
     * Establishes a connection to the MySQL database.
     */
    private Connection getConnection() throws SQLException {

        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    /**
     * Retrieves and displays an existing fan record by ID.
     */
    private void displayRecord() {

        displayedId = null;

        try {

            int id = Integer.parseInt(idField.getText().trim());

            String sql = "SELECT firstname, lastname, favoriteteam "
                       + "FROM fans WHERE ID = ?";

            try (Connection connection = getConnection();
                 PreparedStatement statement =
                         connection.prepareStatement(sql)) {

                statement.setInt(1, id);

                try (ResultSet result = statement.executeQuery()) {

                    if (result.next()) {

                        firstNameField.setText(
                                result.getString("firstname"));

                        lastNameField.setText(
                                result.getString("lastname"));

                        favoriteTeamField.setText(
                                result.getString("favoriteteam"));

                        displayedId = id;

                        showStatus(
                                "Record displayed successfully.", true);

                    } else {

                        clearFields();

                        showStatus(
                                "No record found for ID " + id + ".", false);
                    }
                }
            }

        } catch (NumberFormatException e) {

            clearFields();
            showStatus("Please enter a valid integer ID.", false);

        } catch (SQLException e) {

            clearFields();
            showStatus("Database error: " + e.getMessage(), false);
        }
    }

    /**
     * Updates an existing fan record using the displayed values.
     */
    private void updateRecord() {

        try {

            int id = Integer.parseInt(idField.getText().trim());

            // Ensure the record was displayed before updating.
            if (displayedId == null || displayedId != id) {

                showStatus(
                        "Display the record before updating it.", false);

                return;
            }

            String firstName = firstNameField.getText().trim();
            String lastName = lastNameField.getText().trim();
            String favoriteTeam = favoriteTeamField.getText().trim();

            // Validate the database field lengths.
            if (firstName.isEmpty() || lastName.isEmpty()
                    || favoriteTeam.isEmpty()) {

                showStatus("All information fields are required.", false);
                return;
            }

            if (firstName.length() > 25
                    || lastName.length() > 25
                    || favoriteTeam.length() > 25) {

                showStatus(
                        "Each field must contain 25 characters or fewer.",
                        false);

                return;
            }

            String sql = "UPDATE fans SET firstname = ?, "
                       + "lastname = ?, favoriteteam = ? WHERE ID = ?";

            try (Connection connection = getConnection();
                 PreparedStatement statement =
                         connection.prepareStatement(sql)) {

                statement.setString(1, firstName);
                statement.setString(2, lastName);
                statement.setString(3, favoriteTeam);
                statement.setInt(4, id);

                int rowsUpdated = statement.executeUpdate();

                if (rowsUpdated > 0) {

                    showStatus("Record updated successfully.", true);

                } else {

                    showStatus("No record was updated.", false);
                }
            }

        } catch (NumberFormatException e) {

            showStatus("Please enter a valid integer ID.", false);

        } catch (SQLException e) {

            showStatus("Database error: " + e.getMessage(), false);
        }
    }

    /**
     * Clears the fan information fields.
     */
    private void clearFields() {

        firstNameField.setText("");
        lastNameField.setText("");
        favoriteTeamField.setText("");
    }

    /**
     * Displays success or error messages.
     */
    private void showStatus(String message, boolean success) {

        statusLabel.setText(message);

        statusLabel.setForeground(success
                ? new Color(24, 120, 73)
                : new Color(180, 35, 35));
    }

    /**
     * Main method calls storeData to launch the application.
     */
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            DdamuliraStoreData application =
                    new DdamuliraStoreData();

            application.storeData();
        });
    }
}

