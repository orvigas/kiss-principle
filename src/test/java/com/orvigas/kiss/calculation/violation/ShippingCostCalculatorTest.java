package com.orvigas.kiss.calculation.violation;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class ShippingCostCalculatorTest {

    private final ShippingCostCalculator calculator = new ShippingCostCalculator();

    @ParameterizedTest(name = "weight={0}kg, distance={1}km, express={2}, fragile={3} -> {4}")
    @CsvSource({
            "1, 50, false, false, 5.0",
            "1, 50, false, true, 9.0",
            "1, 50, true, true, 13.5",
            "5, 250, false, false, 22.0",
            "15, 500, true, false, 67.5"
    })
    void computesShippingCost(double weightKg, double distanceKm, boolean express, boolean fragile,
            double expected) {
        assertThat(calculator.calculate(weightKg, distanceKm, express, fragile)).isEqualTo(expected);
    }
}
