package edu.course.booking;

public class BookingRequest {

    private final String customerId;
    private final String eventId;
    private final int ticketQuantity;
    private final int pricePerTicketInCents;
    private final CustomerType customerType;
    private final int totalOrdersInLastYear;
    private final boolean subscribedToNewsletter;
    private final boolean discountApplicable;

    // M1 compatibility
    public BookingRequest(
            String customerId,
            String eventId,
            int ticketQuantity,
            int pricePerTicketInCents) {

        this(customerId, eventId, ticketQuantity,
                pricePerTicketInCents, CustomerType.NEW, 0, false, false);
    }

    // M2 constructor
    public BookingRequest(
            String customerId,
            String eventId,
            int ticketQuantity,
            int pricePerTicketInCents,
            CustomerType customerType,
            int totalOrdersInLastYear,
            boolean subscribedToNewsletter) {

        this(customerId, eventId, ticketQuantity,
                pricePerTicketInCents, customerType,
                totalOrdersInLastYear, subscribedToNewsletter, true);
    }

    private BookingRequest(
            String customerId,
            String eventId,
            int ticketQuantity,
            int pricePerTicketInCents,
            CustomerType customerType,
            int totalOrdersInLastYear,
            boolean subscribedToNewsletter,
            boolean discountApplicable) {

        if (customerId == null || customerId.isBlank()) {
            throw new IllegalArgumentException("Customer ID cannot be null or blank");
        }

        if (eventId == null || eventId.isBlank()) {
            throw new IllegalArgumentException("Event ID cannot be null or blank");
        }

        if (ticketQuantity < 1 || ticketQuantity > 5) {
            throw new IllegalArgumentException("Ticket quantity must be between 1 and 5");
        }

        if (pricePerTicketInCents <= 0) {
            throw new IllegalArgumentException("Price per ticket must be greater than zero");
        }

        if (customerType == null) {
            throw new IllegalArgumentException("Customer type cannot be null");
        }

        if (totalOrdersInLastYear < 0) {
            throw new IllegalArgumentException("Order count cannot be negative");
        }

        if (customerType == CustomerType.NEW && totalOrdersInLastYear >= 10) {
            throw new IllegalArgumentException(
                    "New customers cannot have 10 or more orders");
        }

        this.customerId = customerId;
        this.eventId = eventId;
        this.ticketQuantity = ticketQuantity;
        this.pricePerTicketInCents = pricePerTicketInCents;
        this.customerType = customerType;
        this.totalOrdersInLastYear = totalOrdersInLastYear;
        this.subscribedToNewsletter = subscribedToNewsletter;
        this.discountApplicable = discountApplicable;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getEventId() {
        return eventId;
    }

    public int getTicketQuantity() {
        return ticketQuantity;
    }

    public int getPricePerTicketInCents() {
        return pricePerTicketInCents;
    }

    public CustomerType getCustomerType() {
        return customerType;
    }

    public int getTotalOrdersInLastYear() {
        return totalOrdersInLastYear;
    }

    public boolean isSubscribedToNewsletter() {
        return subscribedToNewsletter;
    }

    public boolean isDiscountApplicable() {
        return discountApplicable;
    }
}