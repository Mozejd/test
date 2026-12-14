package org.example.cement;

import java.io.IOException;
import java.util.*;

public class PricingService {
    private final DiscountPolicy discountPolicy;
    private final double pricePerKg;
    public PricingService(DiscountPolicy discountPolicy, double pricePerKg){
        this.discountPolicy = discountPolicy;
        this.pricePerKg = pricePerKg;
    }
    public Map<String, Double> calculatedTotal(OrderSource source1, String path1, OrderSource source2, String path2) throws IOException {
        List<Order> orders = new ArrayList<>();
        orders.addAll(source1.readOrder(path1));
        orders.addAll(source2.readOrder(path2));
        orders.sort(Comparator.comparing(Order::getTime));

        Map<String, Double> companies = new LinkedHashMap<>();
        for(int i = 0; i < orders.size(); i++) {
            Order order = orders.get(i);
            double discount = discountPolicy.getDiscount(i);
            double sumOrder = order.getKg() * pricePerKg * (1-discount/100);
            companies.merge(order.getCompany(),sumOrder, Double :: sum);
        }
        return companies;
    }
}
