package org.example.cement;

import java.io.IOException;
import java.util.List;

public interface OrderSource {
    List<Order> readOrder(String path) throws IOException;
}
