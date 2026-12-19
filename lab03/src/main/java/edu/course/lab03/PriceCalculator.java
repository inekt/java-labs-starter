package edu.course.lab03;

public class PriceCalculator {
    // храним интерфейс а не класс
    private final DiscountPolicy discountPolicy;

    // передаем через конструктор (внедрение зависимости)
    public PriceCalculator(DiscountPolicy discountPolicy) {
        this.discountPolicy = discountPolicy;
    }

    public double calculate(double price) {
        return discountPolicy.apply(price);
    }
}
