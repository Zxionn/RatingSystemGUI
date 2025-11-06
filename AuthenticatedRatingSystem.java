import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AuthenticatedRatingSystem {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            LoginFrame loginFrame = new LoginFrame();
            loginFrame.setVisible(true);
        });
    }

    static class LoginFrame extends JFrame {
        private JTextField usernameField;
        private JPasswordField passwordField;
        private JButton loginButton;  // Declared as an instance field

        public LoginFrame() {
            setTitle("Login");
            setSize(300, 250);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setLocationRelativeTo(null);

            setLayout(new BorderLayout());

            JPanel mainPanel = new JPanel();
            mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
            mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
            mainPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

            JLabel titleLabel = new JLabel("Login to Your Rating System");
            titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
            titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            mainPanel.add(titleLabel);
            mainPanel.add(Box.createRigidArea(new Dimension(0, 10)));

            JPanel usernamePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
            usernamePanel.add(new JLabel("Username:"));
            usernameField = new JTextField(15);
            usernamePanel.add(usernameField);
            mainPanel.add(usernamePanel);
            mainPanel.add(Box.createRigidArea(new Dimension(0, 5)));

            JPanel passwordPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
            passwordPanel.add(new JLabel("Password:"));
            passwordField = new JPasswordField(15);
            passwordPanel.add(passwordField);
            mainPanel.add(passwordPanel);
            mainPanel.add(Box.createRigidArea(new Dimension(0, 10)));


            loginButton = new JButton("Login");
            loginButton.setAlignmentX(Component.CENTER_ALIGNMENT);
            mainPanel.add(loginButton);

            add(mainPanel, BorderLayout.CENTER);

            loginButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    String username = usernameField.getText().trim();
                    String password = new String(passwordField.getPassword()).trim();

                    if (isValidUser(username, password)) {
                        RatingSystemApp ratingApp = new RatingSystemApp();
                        ratingApp.setVisible(true);
                        LoginFrame.this.dispose();
                    } else {
                        JOptionPane.showMessageDialog(LoginFrame.this, "Invalid username or password.");
                    }
                }
            });
        }


        private boolean isValidUser(String username, String password) {
            return username.equals("admin") && password.equals("password");
        }
    }

    static class RatingSystemApp extends JFrame {

        private JTextField itemField;
        private JComboBox<Integer> ratingCombo;  // Dropdown list for rating
        private JTable table;
        private DefaultTableModel tableModel;

        public RatingSystemApp() {
            setTitle("Item Rating System");
            setSize(450, 350);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setLocationRelativeTo(null);
            setLayout(new BorderLayout());


            JPanel inputPanel = new JPanel();
            inputPanel.setLayout(new BoxLayout(inputPanel, BoxLayout.Y_AXIS));
            inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));  // Subtle padding
            inputPanel.setBackground(Color.WHITE);


            JPanel itemRow = new JPanel(new FlowLayout(FlowLayout.LEFT));
            itemRow.add(new JLabel("Item:"));
            itemField = new JTextField(15);
            itemRow.add(itemField);
            inputPanel.add(itemRow);

            JPanel ratingRow = new JPanel(new FlowLayout(FlowLayout.LEFT));
            ratingRow.add(new JLabel("Rating (1-10):"));
            Integer[] ratings = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
            ratingCombo = new JComboBox<>(ratings);
            ratingCombo.setPreferredSize(new Dimension(60, 20));
            ratingCombo.setSelectedIndex(0);
            ratingRow.add(ratingCombo);
            inputPanel.add(ratingRow);

            JPanel buttonRow = new JPanel(new FlowLayout(FlowLayout.CENTER));
            JButton addButton = new JButton("Add Item");
            JButton clearButton = new JButton("Clear List");
            buttonRow.add(addButton);
            buttonRow.add(clearButton);
            inputPanel.add(buttonRow);

            add(inputPanel, BorderLayout.NORTH);

            String[] columnNames = {"Item", "Rating"};
            tableModel = new DefaultTableModel(columnNames, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return true;
                }
            };
            table = new JTable(tableModel);
            table.setPreferredScrollableViewportSize(new Dimension(420, 250));
            table.setFillsViewportHeight(true);
            table.setRowHeight(25);
            table.setFont(new Font("Arial", Font.PLAIN, 12));
            table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
            table.getTableHeader().setReorderingAllowed(false);
            table.setShowGrid(false);

            table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
                @Override
                public Component getTableCellRendererComponent(JTable table, Object value,
                                                               boolean isSelected, boolean hasFocus, int row, int column) {
                    Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                    if (!isSelected) {
                        c.setBackground(row % 2 == 0 ? Color.WHITE : new Color(240, 240, 240));  // Light gray alternate
                    }
                    return c;
                }
            });

            JScrollPane scrollPane = new JScrollPane(table);
            scrollPane.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));  // Subtle padding
            add(scrollPane, BorderLayout.CENTER);

            // Add action listener for "Add Item"
            addButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    String item = itemField.getText().trim();
                    int rating = (Integer) ratingCombo.getSelectedItem();  // Get from dropdown

                    if (item.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Please enter an item.");
                        return;
                    }
                    tableModel.addRow(new Object[]{item, rating});
                    itemField.setText("");  // Clear item field
                    ratingCombo.setSelectedIndex(0);  // Reset dropdown to 1
                }
            });

            // Action listener for "Clear List"
            clearButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    tableModel.setRowCount(0);  // Clear all rows
                }
            });
        }
    }
}
