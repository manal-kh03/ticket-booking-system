package edu.course.booking;

public class DiscountCalculator {

    private static final int BASE_DISCOUNT = 5;
    private static final int NEWSLETTER_BONUS = 2;
    private static final int REGULAR_CUSTOMER_BONUS = 3;
    private static final int PREMIUM_CUSTOMER_BONUS = 5;
    private static final int LOYALTY_BONUS = 5;
    private static final int LOYALTY_ORDER_THRESHOLD = 10;
    private static final int MAX_DISCOUNT = 15;

    public int calculateDiscount(
            CustomerType customerType,
            int totalOrdersInLastYear,
            boolean subscribedToNewsletter) {

        validateInput(customerType, totalOrdersInLastYear);

        int discount = BASE_DISCOUNT
                + getCustomerTypeBonus(customerType);

        if (subscribedToNewsletter) {
            discount += NEWSLETTER_BONUS;
        }

        if (isLoyalCustomer(totalOrdersInLastYear)) {
            discount += LOYALTY_BONUS;
        }

        return Math.min(discount, MAX_DISCOUNT);
    }

    private void validateInput(
            CustomerType customerType,
            int totalOrdersInLastYear) {

        if (customerType == null) {
            throw new IllegalArgumentException(
                    "Customer type cannot be null");
        }

        if (totalOrdersInLastYear < 0) {
            throw new IllegalArgumentException(
                    "Order count cannot be negative");
        }

        if (customerType == CustomerType.NEW
                && isLoyalCustomer(totalOrdersInLastYear)) {
            throw new IllegalArgumentException(
                    "New customers cannot have 10 or more orders");
        }
    }

    private int getCustomerTypeBonus(CustomerType customerType) {
        return switch (customerType) {
            case NEW -> 0;
            case REGULAR -> REGULAR_CUSTOMER_BONUS;
            case PREMIUM -> PREMIUM_CUSTOMER_BONUS;
        };
    }

    private boolean isLoyalCustomer(int totalOrdersInLastYear) {
        return totalOrdersInLastYear >= LOYALTY_ORDER_THRESHOLD;
    }
}
