# Day 18 – Set 3: Defect Reproduction and Fix

Maven Java 17 project using JUnit 5.

## Structure
- src/main/java/DiscountService.java
- src/test/java/DiscountServiceTest.java
- docs/TEST_STRATEGY.md
- pom.xml

## Run
Requirements: JDK 17+ and Maven. In the VS Code terminal, from this folder run:

```bash
mvn test
```

The corrected implementation combines coupon and loyalty percentages, applies the combined discount once, and caps it at 30%.

## Sample regression case
Amount = 1000.00, coupon = 10%, loyalty = 5%, expected final price = 850.00. Applying the discount twice produces a different result and fails the regression assertion.

The assignment does not specify exact discount arithmetic or a discount cap. This project uses a clearly stated sample rule: one combined discount, capped at 30%. Adjust it if your trainer provided a more detailed bug description.
