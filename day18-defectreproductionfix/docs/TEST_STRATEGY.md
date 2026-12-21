# Day 18 – Set 3: Defect Reproduction and Fix

## Task 1 – Reproduce the defect
Example input: order amount 1000.00, coupon 10%, loyalty reward 5%. Expected final price: 850.00. The regression test `combinedDiscountAppliedOnce` captures the expected result. A buggy implementation that applies the combined discount twice will fail this assertion.

## Task 2 – Fix
The fixed service combines coupon and loyalty percentages, applies the combined discount once, caps it at 30%, and returns a two-decimal amount.

## Task 3 – Boundary and exception tests
Tests cover the exact 30% cap, discounts above the cap, zero and negative order amounts, coupon above 100%, negative loyalty percentage, and null inputs. Invalid inputs throw IllegalArgumentException.

## Task 4 – JUnit lifecycle
@BeforeAll creates one shared temporary workspace once before test methods run. @AfterAll removes it once after all tests finish. These class-level methods are static in this test class. @BeforeEach creates a fresh DiscountService before every test method, so each test starts with independent service state.

## Task 5 – Test strategy
Manual testing is useful for exploratory checks, usability observations, and scenarios requiring human judgment. Automated testing is repeatable and useful for regression, boundary, and frequent code-change checks. Performance testing should be performed after functional behavior is stable; it measures response time, throughput, and behavior under expected and peak concurrent loads.

## Before/after evidence
Before the fix, the regression case is expected to fail when run against a buggy implementation that applies the discount twice. The delivered project contains the corrected implementation, so `mvn test` runs the suite green by default. Surefire reports are written to target/surefire-reports/.
