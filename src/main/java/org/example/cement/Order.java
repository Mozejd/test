package org.example.cement;

import java.time.LocalDateTime;

public class Order {
    private final LocalDateTime time;
    private final String company;
    private final double kg;

    public Order(LocalDateTime time, String company, double kg) {
        this.time = time;
        this.company = company;
        this.kg = kg;
    }

    public LocalDateTime getTime() {
        return time;
    }

    public String getCompany() {
        return company;
    }

    public double getKg() {
        return kg;
    }

}
