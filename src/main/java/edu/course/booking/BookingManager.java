package edu.course.booking;

import static java.util.Objects.requireNonNull;

public class BookingManager {

    private final IPaymentGateway paymentGateway;
    private final INotificationService notificationService;
    private final IEventRepository eventRepository;
    private final DiscountCalculator discountCalculator;

    public BookingManager(
            IPaymentGateway paymentGateway,
            INotificationService notificationService,
            IEventRepository eventRepository) {

        this.paymentGateway = requireNonNull(
                paymentGateway, "Payment gateway cannot be null");

        this.notificationService = requireNonNull(
                notificationService, "Notification service cannot be null");

        this.eventRepository = requireNonNull(
                eventRepository, "Event repository cannot be null");

        this.discountCalculator = new DiscountCalculator();
    }

    public BookingResult book(BookingRequest request)
            throws PaymentFailedException {

        if (request == null) {
            throw new IllegalArgumentException(
                    "Booking request cannot be null");
        }

        if (eventRepository.isSoldOut(request.getEventId())) {
            return BookingResult.soldOut();
        }

        int subtotalInCents = Math.multiplyExact(
                request.getTicketQuantity(),
                request.getPricePerTicketInCents());

        int discountPercentage = request.isDiscountApplicable()
                ? discountCalculator.calculateDiscount(
                        request.getCustomerType(),
                        request.getTotalOrdersInLastYear(),
                        request.isSubscribedToNewsletter())
                : 0;

        int discountInCents = Math.toIntExact(
                (long) subtotalInCents * discountPercentage / 100);

        int finalAmountInCents = subtotalInCents - discountInCents;

        String transactionId = processPayment(finalAmountInCents);

        Booking booking = new Booking(
                request,
                transactionId,
                finalAmountInCents);

        eventRepository.saveBooking(booking);

        notificationService.sendConfirmation(booking);

        return BookingResult.success(transactionId);
    }

    private String processPayment(int amountInCents)
            throws PaymentFailedException {

        String transactionId =
                paymentGateway.processPayment(amountInCents);

        if (transactionId == null || transactionId.isBlank()) {
            throw new PaymentFailedException(
                    "Payment gateway returned an invalid transaction ID");
        }

        return transactionId;
    }
}