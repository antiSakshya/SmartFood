

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.UUID;

public class DeliveryUI extends JFrame {

    private JTextField nameField, foodField;
    private JComboBox<String> priorityBox;
    private DefaultTableModel tableModel;
    private OrderMAnager manager;

    public DeliveryUI() {
        manager = new OrderMAnager();

        setTitle("Smart Food Delivery Manager");
        setSize(750, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLayout(new BorderLayout());

        // Top Panel (Form)
        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createTitledBorder("Add New Order"));

        nameField = new JTextField();
        foodField = new JTextField();
        priorityBox = new JComboBox<>(new String[]{"Urgent", "Normal"});

        JButton addButton = new JButton("Add Order");
        JButton processButton = new JButton("Process Order");

        formPanel.add(new JLabel("Customer Name:"));
        formPanel.add(nameField);
        formPanel.add(new JLabel("Food Item:"));
        formPanel.add(foodField);
        formPanel.add(new JLabel("Priority:"));
        formPanel.add(priorityBox);
        formPanel.add(addButton);
        formPanel.add(processButton);

        add(formPanel, BorderLayout.NORTH);

        // Table
        tableModel = new DefaultTableModel(
                new String[]{"Order ID", "Customer", "Food", "Priority"}, 0);

        JTable table = new JTable(tableModel);
        table.setRowHeight(25);
        JScrollPane scrollPane = new JScrollPane(table);

        add(scrollPane, BorderLayout.CENTER);

        // Button Actions
        addButton.addActionListener(e -> addOrder());
        processButton.addActionListener(e -> processOrder());
    }

    private void addOrder() {
        String name = nameField.getText();
        String food = foodField.getText();
        int priority = priorityBox.getSelectedIndex() == 0 ? 1 : 2;

        if (name.isEmpty() || food.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Fill all fields!");
            return;
        }

        String orderID = UUID.randomUUID().toString().substring(0, 8);
        Order order = new Order(orderID, name, food, priority);

        manager.addOrder(order);

        tableModel.addRow(new Object[]{
                orderID, name, food,
                priority == 1 ? "Urgent" : "Normal"
        });

        nameField.setText("");
        foodField.setText("");
    }

    private void processOrder() {
        Order processed = manager.processOrder();

        if (processed == null) {
            JOptionPane.showMessageDialog(this, "No orders to process!");
            return;
        }

        JOptionPane.showMessageDialog(this,
                "Processing Order for " + processed.getCustomerName());

        refreshTable();
    }

    private void refreshTable() {
        tableModel.setRowCount(0);

        for (Order o : manager.getAllOrders()) {
            tableModel.addRow(new Object[]{
                    o.getOrderID(),
                    o.getCustomerName(),
                    o.getFoodItem(),
                    o.getPriority() == 1 ? "Urgent" : "Normal"
            });
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new DeliveryUI().setVisible(true));
    }
}