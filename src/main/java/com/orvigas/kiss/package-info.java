/**
 * KISS Principle Portfolio — a demonstration of the Keep It Simple, Stupid principle.
 *
 * <h2>Overview</h2>
 *
 * This portfolio project illustrates KISS through four realistic scenarios, each showing
 * a "violation" (complexity added without a corresponding benefit) alongside its "solution"
 * (the same behavior, expressed as simply as the problem allows). The goal is to show that
 * KISS violations have concrete costs — harder-to-follow control flow, more classes to open
 * to understand one behavior, more surface area for bugs — not just aesthetic preference.
 *
 * <h2>Scenarios</h2>
 *
 * <ul>
 *   <li><strong>validation</strong>: A Chain-of-Responsibility built for three fixed password
 *       rules vs. one class with three straightforward checks</li>
 *   <li><strong>construction</strong>: A generic self-referential builder for a plain four-field
 *       value object vs. a Java record</li>
 *   <li><strong>calculation</strong>: Deeply nested conditionals and redundant flag checks vs.
 *       guard clauses and small, flat helper methods</li>
 *   <li><strong>abstraction</strong>: An interface and factory built for a single implementation
 *       vs. using that implementation directly</li>
 * </ul>
 *
 * <h2>Package Structure</h2>
 *
 * Each scenario lives under {@code com.orvigas.kiss.<scenario>} and contains:
 *
 * <ul>
 *   <li>{@code violation}: classes showing complexity that isn't earning its keep</li>
 *   <li>{@code solution}: the same behavior with that complexity removed</li>
 * </ul>
 *
 * <h2>Design Principles</h2>
 *
 * <ul>
 *   <li>No external infrastructure: every scenario is self-contained plain Java, runnable
 *       with no database, broker, or network call</li>
 *   <li>Both sides work: violation tests prove the anti-pattern still functions correctly —
 *       the issue is cost, not correctness</li>
 *   <li>Behavior parity as the metric: solution tests exercise the same cases as their
 *       violation counterpart, proving the simplification changed nothing observable</li>
 *   <li>Complete Javadoc: every class documents its role in the scenario and cross-references
 *       its counterpart</li>
 * </ul>
 */
package com.orvigas.kiss;
