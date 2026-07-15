# KISS Principle Portfolio

A Spring Boot 4 portfolio project demonstrating a practical, tested understanding of the **KISS (Keep It Simple, Stupid)** principle. Four realistic scenarios each pair a "violation" (complexity added without a corresponding benefit) with a "solution" (the same behavior, expressed as simply as the problem allows), backed by JUnit 5 tests that prove the two sides behave identically.

## Overview

KISS is often summarized as "don't overcomplicate things," which is true but not actionable on its own. This repository is meant to show the difference in practice: what over-engineering actually costs to read and maintain, and what concretely gets simpler once it's removed.

Complexity that outruns the problem it solves creates concrete, measurable costs:

- **Reading tax**: understanding one behavior requires opening several classes instead of one
- **Change friction**: a rule set that never changes still needs new subclasses to extend
- **False generality**: abstractions built for variation that never arrives, carried by every caller anyway
- **Hidden dead code**: redundant branches and re-checks that exist but do nothing

This portfolio demonstrates these costs and their solutions across four scenarios: an over-engineered design pattern for validation, construction, and abstraction, and over-nested conditional logic for calculation.

## Scenarios

Each scenario lives under `com.orvigas.kiss.<scenario>` and contains:

- **`violation` package**: classes showing complexity that isn't earning its keep
- **`solution` package**: the same behavior with that complexity removed
- **Tests**: proof that both sides behave identically

### 1. Validation Scenario

**Problem**: Password validation is implemented as a Chain-of-Responsibility — an abstract `PasswordRuleHandler` plus three handler subclasses (`LengthRuleHandler`, `DigitRuleHandler`, `UppercaseRuleHandler`) wired into a linked chain.

**Cost**: Chain-of-Responsibility earns its cost when handlers are composed differently at runtime by different callers. Here the three rules are fixed and always run in the same order, so the pattern buys four extra classes to reach the same result as a single method.

**Solution**: A single `PasswordValidator` class with one `validate` method that checks all three rules directly.

**Benefit**: Adding, removing, or reordering a rule is a one-line change in one method, not a new class plus rewiring the chain.

### 2. Construction Scenario

**Problem**: `UserProfile` — a plain object with four required fields — is built through a generic, self-referential `AbstractBuilder<T, B>` base class and a `UserProfileBuilder` subclass.

**Cost**: That generic builder machinery pays for itself on objects with many optional fields, subclassed variants, or a multi-step construction process. A four-field, one-shape value object doesn't have any of that, so the builder hierarchy is pure ceremony around four setters and a validation block.

**Solution**: `UserProfile` as a Java record with a compact constructor that runs the same validation.

**Benefit**: Construction is one line at the call site (`new UserProfile(...)`), equality/`toString`/`hashCode` come for free, and there's no builder class to open to see what fields exist.

### 3. Calculation Scenario

**Problem**: `ShippingCostCalculator` computes a cost from weight, distance, an express flag, and a fragile flag using nested if/else that spells out every weight-times-distance combination, plus `if (flag == true) ... else if (flag == false) ...` branches that do nothing on the `else` side.

**Cost**: The nesting means reading the method requires tracking which branch you're in across three levels before finding the number that applies; the redundant flag checks are dead code that still has to be read and understood as if it mattered.

**Solution**: The same rules resolved independently by small helper methods (`baseRate`, `distanceSurcharge`) and applied with a single guard clause each for the fragile and express surcharges.

**Benefit**: Every rule is readable on its own line, with no branch that exists just to do nothing, and the flat structure computes the identical shipping cost for every input.

### 4. Abstraction Scenario

**Problem**: Report generation is routed through a `ReportGenerator` interface and a `ReportGeneratorFactory` that resolves a format name to an implementation — but `PdfReportGenerator` is, and has only ever been, the sole implementation.

**Cost**: An interface and a factory earn their cost once a second implementation exists. Until then, every caller pays for an indirection — look up the interface, then the factory, then the one class it always returns — that resolves to the same object every time.

**Solution**: `PdfReportGenerator` used directly, with no interface and no factory.

**Benefit**: Callers construct and use one concrete class. If a second format shows up later, extracting an interface at that point is a small, mechanical change — introducing it now would only have added two files nobody needed.

## Quick Reference

| Principle Aspect | Package | Problem | Violation | Solution |
|---|---|---|---|---|
| Unneeded pattern (rules) | `validation` | Chain-of-Responsibility for 3 fixed rules | `PasswordRuleHandler` + 3 handler subclasses | Single `PasswordValidator` class |
| Unneeded pattern (construction) | `construction` | Generic builder for a 4-field value object | `AbstractBuilder<T,B>` + `UserProfileBuilder` | `UserProfile` as a Java record |
| Unneeded complexity (control flow) | `calculation` | Nested conditionals, redundant flag checks | Deeply nested if/else | Guard clauses, flat helper methods |
| Unneeded pattern (extensibility) | `abstraction` | Interface + factory for one implementation | `ReportGenerator` + `ReportGeneratorFactory` | `PdfReportGenerator` used directly |

## Project Structure

```
src/main/java/com/orvigas/kiss/
├── KissPrincipleApplication.java
├── package-info.java
├── validation/
│   ├── package-info.java
│   ├── violation/
│   │   ├── package-info.java
│   │   ├── PasswordRuleHandler.java
│   │   ├── LengthRuleHandler.java
│   │   ├── DigitRuleHandler.java
│   │   ├── UppercaseRuleHandler.java
│   │   └── PasswordValidator.java
│   └── solution/
│       ├── package-info.java
│       └── PasswordValidator.java
├── construction/
│   ├── package-info.java
│   ├── violation/
│   │   ├── package-info.java
│   │   ├── AbstractBuilder.java
│   │   ├── UserProfile.java
│   │   └── UserProfileBuilder.java
│   └── solution/
│       ├── package-info.java
│       └── UserProfile.java
├── calculation/
│   ├── package-info.java
│   ├── violation/
│   │   ├── package-info.java
│   │   └── ShippingCostCalculator.java
│   └── solution/
│       ├── package-info.java
│       └── ShippingCostCalculator.java
└── abstraction/
    ├── package-info.java
    ├── violation/
    │   ├── package-info.java
    │   ├── ReportGenerator.java
    │   ├── ReportGeneratorFactory.java
    │   └── PdfReportGenerator.java
    └── solution/
        ├── package-info.java
        └── PdfReportGenerator.java

src/main/resources/
└── application.yml

src/test/java/com/orvigas/kiss/
├── KissPrincipleApplicationTests.java
├── validation/
│   ├── violation/PasswordValidatorTest.java
│   └── solution/PasswordValidatorTest.java
├── construction/
│   ├── violation/UserProfileBuilderTest.java
│   └── solution/UserProfileTest.java
├── calculation/
│   ├── violation/ShippingCostCalculatorTest.java
│   └── solution/ShippingCostCalculatorTest.java
└── abstraction/
    ├── violation/ReportGeneratorFactoryTest.java
    └── solution/PdfReportGeneratorTest.java
```

## Technology Stack

- **Java**: 21 LTS
- **Spring Boot**: 4.1.0
- **Build**: Maven 3.8+
- **Testing**: JUnit 5 (Jupiter), AssertJ
- **Code Coverage**: JaCoCo 0.8.12

## Quick Start

### Prerequisites

- Java 21+
- Maven 3.8+

### Build

```bash
mvn clean package
```

### Run Tests

```bash
mvn test
```

### Run Specific Test

```bash
mvn test -Dtest=PasswordValidatorTest
mvn test -Dtest=ShippingCostCalculatorTest#computesShippingCost
```

### Generate Coverage Report

```bash
mvn clean test jacoco:report
open target/site/jacoco/index.html
```

### Run Application

```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`. To check health:

```bash
curl http://localhost:8080/actuator/health
```

## Design Philosophy

- **No External Infrastructure**: Every scenario is self-contained plain Java — no database, broker, or network call. Focus stays on the KISS principle itself.
- **Both Sides Work**: Violation classes are fully functional; the point is cost, not correctness. Tests hold both sides to the same behavior.
- **Behavior Parity as Evidence**: Solution tests exercise the same cases as their violation counterpart, proving the simplification changed nothing observable.
- **Complete Documentation**: Every class includes Javadoc explaining its role in the scenario and cross-referencing its counterpart (violation ↔ solution).

## Key Takeaways

1. **Complexity has a cost even when the code works**: every violation package here passes its tests — the cost is in reading, extending, and maintaining it.
2. **Patterns solve problems that have to exist first**: Chain-of-Responsibility, generic builders, and interface/factory pairs all earn their keep only when the variation they're built for is real, not hypothetical.
3. **Nesting hides logic; flattening reveals it**: guard clauses and small helper methods make each rule readable on its own, without tracking which branch of a tree you're in.
4. **Dead branches are still a reading cost**: an `else` that re-checks a negated condition and does nothing still has to be read as if it mattered.
5. **Simplicity is a design decision, not a shortcut**: every solution here required knowing which abstraction to remove, same as knowing which one to add.
6. **YAGNI and KISS reinforce each other**: the abstraction and construction scenarios show what happens when code is built for a future that hasn't happened yet.

## Testing Strategy

- **Violation tests**: prove the anti-pattern produces correct output — the issue is cost, not a bug.
- **Solution tests**: exercise the same cases as their violation counterpart, so passing both is direct evidence the simplification is behavior-preserving.
- **Parameterized cases**: the calculation scenario runs an identical input/output table against both the nested and the flat implementation.
- **No mocking, no infrastructure**: every test instantiates a plain class and asserts on its return value.

## Author

Orlando Villegas (orvigas@gmail.com)

## License

This is a portfolio project for educational purposes.
