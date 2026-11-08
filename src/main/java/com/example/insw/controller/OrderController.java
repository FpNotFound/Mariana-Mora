package com.example.insw.controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.example.insw.Searcher;
import com.example.insw.model.Order;
import com.example.insw.view.OrderView;

public class OrderController {

    private static final Logger log =
            LoggerFactory.getLogger(OrderController.class);

    OrderView view;
    List<Order> orders;
    Searcher searcher;

    public OrderController(OrderView view, List<Order> orders) {
        this.view = view;
        this.orders = orders;
        this.searcher = new Searcher();

        view.getSearchButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                searchOrder();
            }
        });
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

            view.displayOrder(order, 1.0744464);
        } else {
            view.displayOrder(null, 1.0744464);
        }
    }
}