# Milestone 2 -- Discount Testing Design

## 1. Input Space Partitioning (ISP)

The `DiscountCalculator` accepts three inputs.

### 1.1 Customer Type

  Block   Value     Validity
  ------- --------- ----------
  CT1     NEW       Valid
  CT2     REGULAR   Valid
  CT3     PREMIUM   Valid
  CT4     null      Invalid

### 1.2 Total Orders in Last Year

  Block   Range         Validity
  ------- ------------- --------------------------------------------
  O1      Less than 0   Invalid
  O2      0--9          Valid
  O3      10 or more    Valid, subject to customer-type constraint

### 1.3 Newsletter Subscription

  Block   Value   Validity
  ------- ------- ----------
  N1      false   Valid
  N2      true    Valid

## 2. Constraints

-   A negative order count is invalid.
-   A null customer type is invalid.
-   NEW customers with 10 or more orders represent an infeasible
    combination and must be rejected.
-   The final discount must not exceed 15%.

## 3. Discount Rules

-   Base discount: 5%.
-   Newsletter bonus: 2%.
-   NEW bonus: 0%.
-   REGULAR bonus: 3%.
-   PREMIUM bonus: 5%.
-   Loyalty bonus for 10 or more orders: 5%.
-   Maximum discount: 15%.

## 4. Pair-wise Test Cases

  ID    Customer Type     Orders Newsletter     Expected Discount
  ----- --------------- -------- ------------ -------------------
  PW1   NEW                    0 false                         5%
  PW2   NEW                    5 true                          7%
  PW3   REGULAR               10 false                        13%
  PW4   REGULAR                5 true                         10%
  PW5   PREMIUM                5 false                        10%
  PW6   PREMIUM               10 true                         15%

These six rows cover all feasible pairs across customer type, valid
order-count range, and newsletter subscription.

The NEW/10-or-more combination is excluded because it is infeasible.

## 5. Focused Invalid and Boundary Tests

  Test                     Input                Expected Result
  ------------------------ -------------------- --------------------------
  Negative orders          REGULAR, -1, false   IllegalArgumentException
  Null customer type       null, 0, false       IllegalArgumentException
  Infeasible combination   NEW, 10, false       IllegalArgumentException
  Maximum discount         PREMIUM, 10, true    15%

## 6. Booking Request Validation Tests

The `BookingRequest` tests verify that invalid booking and customer
information is rejected, while valid combinations are accepted.

  --------------------------------------------------------------------------
  Test                    Input / Condition       Expected Result
  ----------------------- ----------------------- --------------------------
  Null customer type      customerType = null     IllegalArgumentException

  Negative order count    REGULAR, -1 order       IllegalArgumentException

  Infeasible              NEW, 10 orders          IllegalArgumentException
  customer/order                                  
  combination                                     

  Valid new customer      NEW, 0 orders,          Request created;
                          subscribed              discountApplicable is true

  Valid regular customer  REGULAR, 10 orders      Request created
  with loyalty orders                             
  --------------------------------------------------------------------------

The existing M1 constructor and its booking validations remain covered
by the original `BookingRequestTest` cases.

## 7. Booking Validation Tests

The `Booking` tests verify validation of the final booking object:

  --------------------------------------------------------------------------
  Test                    Input / Condition       Expected Result
  ----------------------- ----------------------- --------------------------
  Null booking request    request = null in the   IllegalArgumentException
                          final-amount            
                          constructor             

  Negative final amount   finalAmountInCents =    IllegalArgumentException
                          -100                    
  --------------------------------------------------------------------------

The existing tests also cover valid booking construction, original
amount calculation, transaction ID validation, and getters.

## 8. Coverage Notes

-   The six pair-wise rows cover every feasible pair of valid input
    blocks.
-   Invalid inputs are tested separately.
-   The infeasible NEW/loyal combination is explicitly excluded from
    pair-wise coverage and tested separately.
-   The complete Cartesian product is not required.
-   Additional validation tests cover the M2 `BookingRequest` and
    `Booking` constructor behavior.
-   JaCoCo reported 100% instruction coverage, 100% branch coverage,
    100% line coverage, and 100% method coverage across the project in
    the latest successful report.

## 9. Test Execution Results

The latest successful `mvn clean test` run reported:

-   Tests run: 49
-   Failures: 0
-   Errors: 0
-   Skipped: 0
-   Build: SUCCESS

The JaCoCo report generated by that run reported:

  Metric                   Result
  ---------------------- --------
  Instruction coverage       100%
  Branch coverage            100%
  Line coverage              100%
  Methods covered           43/43
  Classes covered             9/9