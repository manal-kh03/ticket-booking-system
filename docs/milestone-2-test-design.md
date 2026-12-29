# Milestone 2 – Discount Testing Design

## 1. Input Space Partitioning (ISP)

The DiscountCalculator accepts three inputs.

### 1.1 Customer Type

| Block | Value | Validity |
|---|---|---|
| CT1 | NEW | Valid |
| CT2 | REGULAR | Valid |
| CT3 | PREMIUM | Valid |
| CT4 | null | Invalid |

### 1.2 Total Orders in Last Year

| Block | Range | Validity |
|---|---|---|
| O1 | Less than 0 | Invalid |
| O2 | 0–9 | Valid |
| O3 | 10 or more | Valid, subject to customer-type constraint |

### 1.3 Newsletter Subscription

| Block | Value | Validity |
|---|---|---|
| N1 | false | Valid |
| N2 | true | Valid |

## 2. Constraints

- A negative order count is invalid.
- A null customer type is invalid.
- NEW customers with 10 or more orders represent an infeasible combination and must be rejected.
- The final discount must not exceed 15%.

## 3. Discount Rules

- Base discount: 5%.
- Newsletter bonus: 2%.
- NEW bonus: 0%.
- REGULAR bonus: 3%.
- PREMIUM bonus: 5%.
- Loyalty bonus for 10 or more orders: 5%.
- Maximum discount: 15%.

## 4. Pair-wise Test Cases

| ID | Customer Type | Orders | Newsletter | Expected Discount |
|---|---|---:|---|---:|
| PW1 | NEW | 0 | false | 5% |
| PW2 | NEW | 5 | true | 7% |
| PW3 | REGULAR | 10 | false | 13% |
| PW4 | REGULAR | 5 | true | 10% |
| PW5 | PREMIUM | 5 | false | 10% |
| PW6 | PREMIUM | 10 | true | 15% |

These six rows cover all feasible pairs across customer type, valid order-count range, and newsletter subscription.

The NEW/10-or-more combination is excluded because it is infeasible.

## 5. Focused Invalid and Boundary Tests

| Test | Input | Expected Result |
|---|---|---|
| Negative orders | REGULAR, -1, false | IllegalArgumentException |
| Null customer type | null, 0, false | IllegalArgumentException |
| Infeasible combination | NEW, 10, false | IllegalArgumentException |
| Maximum discount | PREMIUM, 10, true | 15% |

## 6. Coverage Notes

- The six pair-wise rows cover every feasible pair of valid input blocks.
- Invalid inputs are tested separately.
- The infeasible NEW/loyal combination is explicitly excluded from pair-wise coverage and tested separately.
- The complete Cartesian product is not required.