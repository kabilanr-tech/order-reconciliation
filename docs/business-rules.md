# Business Rules

These rules were written in plain language before any SQL was written.
Each rule has one SQL check and one JUnit test.

| # | Rule                                       | Bad record in test data                   | Check returns |
|---|--------------------------------------------|-------------------------------------------|---------------|
| 1 | Every order must have an existing customer | Order 102 -> customer 99 (does not exist) | 102           |
| 2 | One payment ref must be used by one order  | Orders 103 and 104 both use pay-dup       | pay-dup       |
| 3 | Order total = sum of (quantity x price)    | Order 105 saved 2999, items total 3000    | 105           |
| 4 | Status must be PAID, PENDING or CANCELLED  | Order 106 has status INVALID              | 106           |

## Extra checks

- Known good order: Order 101 is correct, so no check may flag it.
- Clean data: When all four problems are fixed, every check must return nothing.
  This proves the checks do not flag everything.

## Notes

- All money is stored in cents (whole numbers) to avoid decimal rounding errors.
- All data is synthetic (made up) for practice.