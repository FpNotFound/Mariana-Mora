
package com.example.insw;

import com.example.insw.model.Order;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

public class OrderRepository {

    private final ObjectMapper mapper = new ObjectMapper();

    private final Path file = Path.of(
            "src/main/resources/orders.json"
    );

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
