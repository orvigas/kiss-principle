package com.orvigas.kiss.calculation.violation;

/**
 * Computes shipping cost from weight, distance, express handling, and fragile handling.
 *
 * <p>The weight/distance nesting spells out every combination of three weight tiers and
 * three distance tiers instead of resolving each independently, and the fragile/express
 * surcharges are each guarded by an {@code else} branch that re-checks the negated
 * condition and does nothing. Same rules, same numbers as
 * {@link com.orvigas.kiss.calculation.solution.ShippingCostCalculator}.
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
        double cost;
        if (weightKg <= 2) {
            if (distanceKm <= 100) {
                cost = 5.0;
            } else {
                if (distanceKm <= 400) {
                    cost = 5.0 + 10.0;
                } else {
                    cost = 5.0 + 20.0;
                }
            }
        } else {
            if (weightKg <= 10) {
                if (distanceKm <= 100) {
                    cost = 12.0;
                } else {
                    if (distanceKm <= 400) {
                        cost = 12.0 + 10.0;
                    } else {
                        cost = 12.0 + 20.0;
                    }
                }
            } else {
                if (distanceKm <= 100) {
                    cost = 25.0;
                } else {
                    if (distanceKm <= 400) {
                        cost = 25.0 + 10.0;
                    } else {
                        cost = 25.0 + 20.0;
                    }
                }
            }
        }

        if (fragile == true) {
            cost = cost + 4.0;
        } else {
            if (fragile == false) {
                cost = cost;
            }
        }

        if (express == true) {
            cost = cost * 1.5;
        } else {
            if (express == false) {
                cost = cost;
            }
        }

        return cost;
    }
}
