package com.example.insw.view;

import javax.swing.*;
import com.example.insw.model.Order;
import com.example.insw.model.Article;
import java.awt.*;
import java.util.List;

public class OrderView extends JFrame {

    private JTextField searchField = new JTextField(10);

    private JButton searchButton = new JButton("Search");
    private JButton createButton = new JButton("Create Order");
    private JButton deleteButton = new JButton("Delete Order");

    private JTextArea orderListArea = new JTextArea(5, 20);
    private JTextArea resultArea = new JTextArea(15, 40);

    public OrderView(List<Order> orders) {

        setTitle("Order Management");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        ImageIcon icon = new ImageIcon(
                getClass().getResource("/app.png")
        );
        setIconImage(icon.getImage());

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

        StringBuilder text = new StringBuilder();

        text.append("ORDER ").append(order.getId()).append("\n\n");
        text.append("PRODUCT DETAILS\n\n");

        int number = 1;

        for (Article article : order.getArticles()) {

            text.append("Article ").append(number).append("\n");
            text.append("Name: ").append(article.getName()).append("\n");
            text.append("Quantity: ").append(article.getQuantity()).append("\n");

            text.append(String.format(
                    "Unit price: %.2f EUR\n", article.getPrice()
            ));

            text.append(String.format(
                    "Discount: %.2f%%\n\n", article.getDiscount()
            ));

            number++;
        }

        double grossEUR = order.getGrossTotal();
        double discountedEUR = order.getDiscountedTotal();

        text.append("EXCHANGE RATE\n");
        text.append(String.format("1 EUR = %.4f USD\n\n", rate));

        text.append("TOTALS\n");
        text.append(String.format("Gross total: %.2f EUR\n", grossEUR));
        text.append(String.format("Gross total: %.2f USD\n", grossEUR * rate));
        text.append(String.format(
                "Discounted total: %.2f EUR\n", discountedEUR
        ));
        text.append(String.format(
                "Discounted total: %.2f USD\n", discountedEUR * rate
        ));

        resultArea.setText(text.toString());
        resultArea.setCaretPosition(0);
    }

    public void displayMessage(String message) {
        resultArea.setText(message);
    }
}
