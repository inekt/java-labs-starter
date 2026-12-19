package edu.course.lab03;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DiscountTest {

    @Test
    void noDiscountReturnsSamePrice() {
        PriceCalculator calc = new PriceCalculator(new NoDiscount());
        assertEquals(100.0, calc.calculate(100.0), 1e-9);
    }

    @Test
    void percentDiscountAppliesCorrectly() {
        PriceCalculator calc = new PriceCalculator(new PercentDiscount(20));
        assertEquals(80.0, calc.calculate(100.0), 1e-9);
    }

    @Test
    void calculatorAllowsSwappingPolicies() {
        PriceCalculator calc = new PriceCalculator(new NoDiscount());
        assertEquals(100.0, calc.calculate(100.0), 1e-9);
        
        PriceCalculator calcWithDiscount = new PriceCalculator(new PercentDiscount(50));
        assertEquals(50.0, calcWithDiscount.calculate(100.0), 1e-9);
    }
}