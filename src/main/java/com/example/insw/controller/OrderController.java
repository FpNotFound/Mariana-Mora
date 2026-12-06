package com.example.insw.controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import javax.swing.JOptionPane;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.example.insw.Searcher;
import com.example.insw.OrderRepository;
import com.example.insw.ExchangeRateService;
import com.example.insw.model.Order;
import com.example.insw.model.Article;
import com.example.insw.view.OrderView;

public class OrderController {

    private static final Logger log =
            LoggerFactory.getLogger(OrderController.class);

    private OrderView view;
    private List<Order> orders;
    private Searcher searcher;
    private OrderRepository repository;
    private ExchangeRateService exchangeRateService;

    public OrderController(OrderView view, List<Order> orders,
                           OrderRepository repository) {

        this.view = view;
        this.orders = orders;
        this.searcher = new Searcher();
        this.repository = repository;
        this.exchangeRateService = new ExchangeRateService();

        view.getSearchButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                searchOrder();
            }
        });

        view.getCreateButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                createOrder();
            }
        });

        view.getDeleteButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteOrder();
            }
        });
    }

    private void showOrderWithCurrentRate(Order order) {

        if (order == null) {
            view.displayOrder(null, 0);
            return;
        }

        try {
            double rate = exchangeRateService.getEuroToDollarRate();
            view.displayOrder(order, rate);

        } catch (IOException ex) {
            view.displayMessage(
                    "Could not retrieve the EUR/USD exchange rate.\n"
                    + "Please check your internet connection.\n\n"
                    + "Error: " + ex.getMessage()
            );

        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
            view.displayMessage(
                    "Exchange rate request was interrupted."
            );
        }
    }

    private void searchOrder() {

        String id = view.getSearchId();

        List<String> orderIds = orders.stream()
                .map(Order::getId)
                .collect(Collectors.toList());

        if (searcher.searchExactPhrase(id, orderIds)) {

            Order order = orders.stream()
                    .filter(o -> o.getId().equals(id))
                    .findFirst()
                    .orElse(null);

            showOrderWithCurrentRate(order);

        } else {
            view.displayOrder(null, 0);
        }
    }

    private void createOrder() {

        String id = JOptionPane.showInputDialog(
                view, "Enter the new Order ID:"
        );

        if (id == null) return;

        id = id.trim();

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(
                    view, "The ID cannot be empty."
            );
            return;
        }

        for (Order order : orders) {
            if (order.getId().equalsIgnoreCase(id)) {
                JOptionPane.showMessageDialog(
                        view, "This Order ID already exists."
                );
                return;
            }
        }

        List<Article> articles = new ArrayList<>();

        boolean addAnother = true;

        while (addAnother) {

            String name = JOptionPane.showInputDialog(
                    view, "Enter article name:"
            );

            if (name == null) return;

            name = name.trim();

            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(
                        view, "Article name cannot be empty."
                );
                continue;
            }

            try {

                String quantityText = JOptionPane.showInputDialog(
                        view, "Enter quantity:"
                );

                if (quantityText == null) return;

                int quantity = Integer.parseInt(quantityText);

                String priceText = JOptionPane.showInputDialog(
                        view, "Enter unit price:"
                );

                if (priceText == null) return;

                double price = Double.parseDouble(
                        priceText.replace(",", ".")
                );

                String discountText = JOptionPane.showInputDialog(
                        view, "Enter discount (0-100):"
                );

                if (discountText == null) return;

                double discount = Double.parseDouble(
                        discountText.replace(",", ".")
                );

                if (quantity <= 0 || price < 0 ||
                        discount < 0 || discount > 100) {

                    JOptionPane.showMessageDialog(
                            view,
                            "Invalid values. Check quantity, price and discount."
                    );
                    continue;
                }

                articles.add(
                        new Article(name, quantity, price, discount)
                );

                int option = JOptionPane.showConfirmDialog(
                        view,
                        "Do you want to add another article?",
                        "Add article",
                        JOptionPane.YES_NO_OPTION
                );

                addAnother = (option == JOptionPane.YES_OPTION);

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                        view, "Please enter valid numeric values."
                );
            }
        }

        if (articles.isEmpty()) {
            JOptionPane.showMessageDialog(
                    view, "The order must contain at least one article."
            );
            return;
        }

        Order newOrder = new Order(id, articles);

        orders.add(newOrder);

        try {

            repository.saveOrders(orders);

            view.updateOrderList(orders);
            showOrderWithCurrentRate(newOrder);

            log.info("Created order: {}", id);

            JOptionPane.showMessageDialog(
                    view, "Order created successfully!"
            );

        } catch (IOException ex) {

            orders.remove(newOrder);

            JOptionPane.showMessageDialog(
                    view, "Error saving the order: " + ex.getMessage()
            );
        }
    }

    private void deleteOrder() {

        String id = view.getSearchId();

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(
                    view, "Enter an Order ID first."
            );
            return;
        }

        Order orderToDelete = null;

        for (Order order : orders) {
            if (order.getId().equalsIgnoreCase(id)) {
                orderToDelete = order;
                break;
            }
        }

        if (orderToDelete == null) {
            JOptionPane.showMessageDialog(
                    view, "Order not found."
            );
            return;
        }

        int option = JOptionPane.showConfirmDialog(
                view,
                "Are you sure you want to delete order " + id + "?",
                "Confirm deletion",
                JOptionPane.YES_NO_OPTION
        );

        if (option != JOptionPane.YES_OPTION) {
            return;
        }

        int position = orders.indexOf(orderToDelete);

        orders.remove(orderToDelete);

        try {

            repository.saveOrders(orders);

            view.updateOrderList(orders);
            view.displayMessage(
                    "Order " + id + " deleted successfully."
            );

            log.info("Deleted order: {}", id);

            JOptionPane.showMessageDialog(
                    view, "Order deleted successfully!"
            );

        } catch (IOException ex) {

            orders.add(position, orderToDelete);
            view.updateOrderList(orders);

            JOptionPane.showMessageDialog(
                    view, "Error deleting order: " + ex.getMessage()
            );
        }
    }
}
