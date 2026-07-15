/**
 * Shipping cost calculation scenario for the KISS principle demonstration.
 *
 * <p>The rules are three weight tiers, three distance tiers, a flat fragile-handling fee,
 * and an express multiplier. The {@code violation} package expresses this as nested
 * if/else with redundant boolean-flag comparisons; the {@code solution} package expresses
 * it as flat guard clauses and small helper methods.
 */
package com.orvigas.kiss.calculation;
