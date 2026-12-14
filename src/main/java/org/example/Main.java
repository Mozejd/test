package org.example;

import org.example.cement.*;

import java.io.IOException;

import java.util.Map;

public class Main {
    public static void main(String[] args) throws IOException {
        DiscountPolicy policy = new StepDiscountPolicy(50, 5);
        PricingService service = new PricingService( policy, 10);
        Map<String, Double> result = service.calculatedTotal(new TextFileOrderSource("\\|"),"data/discount_day.txt", new TextFileOrderSource("#"), "data/discount_day_without_ext");
        for (Map.Entry<String, Double> r : result.entrySet()) {
            System.out.println(r.getKey() + ": " + r.getValue());
        }
    }
}