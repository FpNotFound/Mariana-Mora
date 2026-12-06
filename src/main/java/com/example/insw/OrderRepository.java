package com.example.insw;

import com.example.insw.model.Order;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.List;

public class OrderRepository {

    private final ObjectMapper mapper = new ObjectMapper();

    private final Path file = Path.of(
            System.getProperty("user.home"),
            ".ordermanagement",
            "orders.json"
    );

    public OrderRepository() throws IOException {
        Files.createDirectories(file.getParent());

        if (!Files.exists(file)) {
            try (InputStream input = getClass().getResourceAsStream("/orders.json")) {
                if (input == null) {
                    throw new IOException("No se encontró orders.json");
                }

                Files.copy(input, file, StandardCopyOption.REPLACE_EXISTING);
            }
        }
    }

    public List<Order> loadOrders() throws IOException {
        return mapper.readValue(
                file.toFile(),
                new TypeReference<List<Order>>() {}
        );
    }

    public void saveOrders(List<Order> orders) throws IOException {
        mapper.writerWithDefaultPrettyPrinter()
                .writeValue(file.toFile(), orders);
    }
}
