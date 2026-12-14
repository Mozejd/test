package org.example.cement;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class TextFileOrderSource implements OrderSource {
    private final String separator;
    public TextFileOrderSource(String separator) {
        this.separator = separator;
    }
    @Override
    public List<Order> readOrder(String path) throws IOException {
        List<Order> orders = new ArrayList<>();
        List<String> lines = Files.readAllLines(Path.of(path));
        for (String line : lines) {
            String[] parts = line.split(separator);
            LocalDateTime time = LocalDateTime.parse(parts[0]);
            String company = parts[1];
            double kg = Double.parseDouble(parts[2]);
            orders.add(new Order(time, company, kg));
        }
        return orders;
    }
}
