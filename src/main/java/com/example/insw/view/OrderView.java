
package com.example.insw.view;

import javax.swing.*;
import com.example.insw.model.Order;
import java.awt.*;
import java.util.List;

public class OrderView extends JFrame {

    private JTextField searchField = new JTextField(10);

    private JButton searchButton = new JButton("Search");
    private JButton createButton = new JButton("Create Order");
    private JButton deleteButton = new JButton("Delete Order");

    private JTextArea orderListArea = new JTextArea(5, 20);
    private JTextArea resultArea = new JTextArea(10, 40);

    public OrderView(List<Order> orders) {

        setTitle("Order Management");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        orderListArea.setEditable(false);
        resultArea.setEditable(false);

        add(new JLabel("Available orders:"));
        add(new JScrollPane(orderListArea));

        updateOrderList(orders);

        add(new JLabel("Order ID:"));
        add(searchField);
        add(searchButton);
        add(createButton);
        add(deleteButton);
        add(new JScrollPane(resultArea));

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void updateOrderList(List<Order> orders) {

        StringBuilder text = new StringBuilder();

        for (Order order : orders) {
            text.append(order.getId()).append("\n");
        }

        orderListArea.setText(text.toString());
    }

    public String getSearchId() {
        return searchField.getText().trim();
    }

    public JButton getSearchButton() {
        return searchButton;
    }

    public JButton getCreateButton() {
        return createButton;
    }

    public JButton getDeleteButton() {
        return deleteButton;
    }

    public void displayOrder(Order order, double rate) {

        if (order == null) {
            resultArea.setText("Order not found.");
            return;
        }

        resultArea.setText(
                "Order " + order.getId() + "\n" +
                order.toString()
        );
    }

    public void displayMessage(String message) {
        resultArea.setText(message);
    }
}
