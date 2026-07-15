package com.orvigas.kiss.calculation.solution;

/**
 * Computes shipping cost from weight, distance, express handling, and fragile handling.
 *
 * <p>Same rules and same numbers as
 * {@link com.orvigas.kiss.calculation.violation.ShippingCostCalculator}, with the
 * weight and distance tiers resolved independently by small helper methods and the
 * fragile/express surcharges applied with a single guard clause each — no nested
 * combinations to enumerate, no branch that exists just to do nothing.
 *
 * @author orvigas@gmail.com
 */
public class ShippingCostCalculator {

    /**
     * Computes the shipping cost for a package.
     *
     * @param weightKg package weight in kilograms
     * @param distanceKm shipping distance in kilometers
     * @param express whether express handling applies a 1.5x multiplier
     * @param fragile whether fragile handling adds a flat fee
     * @return the computed shipping cost
     */
    public double calculate(double weightKg, double distanceKm, boolean express, boolean fragile) {
        double cost = baseRate(weightKg) + distanceSurcharge(distanceKm);
        if (fragile) {
            cost += 4.0;
        }
        if (express) {
            cost *= 1.5;
        }
        return cost;
    }

    private double baseRate(double weightKg) {
        if (weightKg <= 2) {
            return 5.0;
        }
        if (weightKg <= 10) {
            return 12.0;
        }
        return 25.0;
    }

    private double distanceSurcharge(double distanceKm) {
        if (distanceKm <= 100) {
            return 0.0;
        }
        if (distanceKm <= 400) {
            return 10.0;
        }
        return 20.0;
    }
}
