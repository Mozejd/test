package org.example.cement;

public class StepDiscountPolicy implements DiscountPolicy {
    private final double startDiscount;
    private final double stepDiscount;

    public StepDiscountPolicy(double startDiscount, double stepDiscount) {
        this.startDiscount = startDiscount;
        this.stepDiscount = stepDiscount;
    }
    @Override
    public double getDiscount(int orderNumber) {
    return Math.max(0, startDiscount - stepDiscount * orderNumber);
    }


}
