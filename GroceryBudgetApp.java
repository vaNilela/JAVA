import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;


public class GroceryBudgetApp extends JFrame {
    private CardLayout cardLayout;
    private JPanel mainPanel;


    private final Color COLOR_BG = Color.decode("#FCF9EA");  
    private final Color COLOR_PINK = Color.decode("#FFBBE1"); 
    private final Color COLOR_BUTTON = Color.decode("#FFBDBD"); 


    private JTextField usernameField;
    private JPasswordField passwordField;


    private DefaultListModel<String> groceryListModel;
    private JTextField itemField;
    private JTextField priceField;


    private JTextField budgetField;
    private JLabel resultLabel;


    private java.util.List<Double> prices = new ArrayList<>();


    public GroceryBudgetApp() {
        setTitle("Grocery Budget App");
        setSize(700, 500); 
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);


        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);


        mainPanel.add(loginPanel(), "Login");
        mainPanel.add(groceryPanel(), "Grocery");
        mainPanel.add(budgetPanel(), "Budget");


        add(mainPanel);
        cardLayout.show(mainPanel, "Login");
    }


    private JPanel loginPanel() {
        JPanel panel = new JPanel(new GridLayout(5, 1, 15, 15));
        panel.setBackground(COLOR_BG);
        panel.setBorder(BorderFactory.createEmptyBorder(70, 100, 70, 100));


        JLabel label = new JLabel("Login to Continue", SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 26));
        label.setForeground(new Color(100, 80, 80));


        usernameField = new JTextField();
        passwordField = new JPasswordField();


        JButton loginButton = new JButton("Login");
        styleButton(loginButton);


        loginButton.addActionListener(e -> {
            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());
            if (username.equals("user") && password.equals("123")) {
                cardLayout.show(mainPanel, "Grocery");
            } else {
                JOptionPane.showMessageDialog(this, "Invalid login. Try user: 'user' and pass: '123'");
            }
        });


        panel.add(label);
        panel.add(usernameField);
        panel.add(passwordField);
        panel.add(loginButton);
        return panel;
    }


    private JPanel groceryPanel() {
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBackground(COLOR_BG);
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));


        groceryListModel = new DefaultListModel<>();
        JList<String> groceryList = new JList<>(groceryListModel);
        groceryList.setFont(new Font("Arial", Font.PLAIN, 16));
        groceryList.setBackground(COLOR_PINK);


        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        inputPanel.setBackground(COLOR_BG);


        itemField = new JTextField();
        priceField = new JTextField();
        JButton addButton = new JButton("Add Item");
        styleButton(addButton);


        addButton.addActionListener(e -> {
            try {
                String item = itemField.getText();
                double price = Double.parseDouble(priceField.getText());
                groceryListModel.addElement(item + " - ₱" + price);
                prices.add(price);
                itemField.setText("");
                priceField.setText("");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid price.");
            }
        });


        inputPanel.add(new JLabel("Item:", SwingConstants.RIGHT));
        inputPanel.add(itemField);
        inputPanel.add(new JLabel("Price:", SwingConstants.RIGHT));
        inputPanel.add(priceField);
        inputPanel.add(new JLabel(""));
        inputPanel.add(addButton);


        JButton nextButton = new JButton("Next ➜");
        styleButton(nextButton);
        nextButton.addActionListener(e -> cardLayout.show(mainPanel, "Budget"));


        panel.add(inputPanel, BorderLayout.NORTH);
        panel.add(new JScrollPane(groceryList), BorderLayout.CENTER);
        panel.add(nextButton, BorderLayout.SOUTH);
        return panel;
    }


    private JPanel budgetPanel() {
        JPanel panel = new JPanel(new GridLayout(5, 1, 15, 15));
        panel.setBackground(COLOR_BG);
        panel.setBorder(BorderFactory.createEmptyBorder(70, 100, 70, 100));


        JLabel title = new JLabel("Budget Check", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(new Color(100, 80, 80));


        budgetField = new JTextField();
        resultLabel = new JLabel("", SwingConstants.CENTER);
        resultLabel.setFont(new Font("Arial", Font.PLAIN, 18));


        JButton calculateButton = new JButton("Check Budget");
        styleButton(calculateButton);


        calculateButton.addActionListener(e -> {
            try {
                double budget = Double.parseDouble(budgetField.getText());
                double total = prices.stream().mapToDouble(Double::doubleValue).sum();
                if (total > budget) {
                    resultLabel.setText("<html>Total: ₱" + total + "<br>You exceeded your budget by ₱" + (total - budget) + "!</html>");
                    resultLabel.setForeground(Color.RED);
                } else {
                    resultLabel.setText("<html>Total: ₱" + total + "<br>You are within your budget! You have ₱" + (budget - total) + " left.</html>");
                    resultLabel.setForeground(new Color(0, 153, 0));
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Enter a valid budget amount.");
            }
        });


        panel.add(title);
        panel.add(new JLabel("Enter your total budget:", SwingConstants.CENTER));
        panel.add(budgetField);
        panel.add(calculateButton);
        panel.add(resultLabel);
        return panel;
    }


    private void styleButton(JButton button) {
        button.setBackground(COLOR_BUTTON);
        button.setForeground(Color.DARK_GRAY);
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(COLOR_PINK, 2, true));
    }


    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new GroceryBudgetApp().setVisible(true);
        });
    }
}

