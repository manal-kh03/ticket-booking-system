package edu.course.booking;

public class DiscountCalculator {

    private static final int BASE_DISCOUNT = 5;
    private static final int NEWSLETTER_BONUS = 2;
    private static final int LOYALTY_BONUS = 5;
    private static final int MAX_DISCOUNT = 15;

    public int calculateDiscount(
            CustomerType customerType,
            int totalOrdersInLastYear,
            boolean subscribedToNewsletter) {

        if (customerType == null) {
            throw new IllegalArgumentException(
                    "Customer type cannot be null");
        }

        if (totalOrdersInLastYear < 0) {
            throw new IllegalArgumentException(
                    "Order count cannot be negative");
        }

        if (customerType == CustomerType.NEW
                && totalOrdersInLastYear >= 10) {
            throw new IllegalArgumentException(
                    "New customers cannot have 10 or more orders");
        }

        int discount = BASE_DISCOUNT;

        if (subscribedToNewsletter) {
            discount += NEWSLETTER_BONUS;
        }

        switch (customerType) {
            case NEW:
                break;
            case REGULAR:
                discount += 3;
                break;
            case PREMIUM:
                discount += 5;
                break;
        }

        if (totalOrdersInLastYear >= 10) {
            discount += LOYALTY_BONUS;
        }

        return Math.min(discount, MAX_DISCOUNT);
    }
}