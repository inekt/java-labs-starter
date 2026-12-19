package edu.course.lab03;

public class PercentDiscount implements DiscountPolicy {

    private final double percent;

    public PercentDiscount(double percent) {
        if (percent < 0 || percent > 100) {
            throw new IllegalArgumentException("только больше 0% или меньше 100%");
        }

        this.percent = percent;
    }

    @Override
    public double apply(double price) {
        return price - (price * percent / 100.0);
    }
}
