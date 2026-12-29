package edu.course.booking;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class DiscountCalculatorTest {

    private final DiscountCalculator calculator = new DiscountCalculator();

    static Stream<Arguments> validDiscountCases() {
        return Stream.of(
                Arguments.of(CustomerType.NEW, 0, false, 5),
                Arguments.of(CustomerType.NEW, 5, true, 7),
                Arguments.of(CustomerType.REGULAR, 10, false, 13),
                Arguments.of(CustomerType.REGULAR, 5, true, 10),
                Arguments.of(CustomerType.PREMIUM, 5, false, 10),
                Arguments.of(CustomerType.PREMIUM, 10, true, 15)
        );
    }

    @ParameterizedTest(name = "{index}: {0}, orders={1}, newsletter={2}")
    @MethodSource("validDiscountCases")
    void shouldCalculateDiscountForValidPairwiseCases(
            CustomerType customerType,
            int orders,
            boolean newsletter,
            int expectedDiscount) {

        int actual = calculator.calculateDiscount(
                customerType, orders, newsletter);

        assertEquals(expectedDiscount, actual);
    }

    @Test
    void shouldRejectNegativeOrderCount() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculateDiscount(
                        CustomerType.REGULAR, -1, false));
    }

    @Test
    void shouldRejectNullCustomerType() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculateDiscount(
                        null, 0, false));
    }

    @Test
    void shouldRejectNewCustomerWithTenOrMoreOrders() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculateDiscount(
                        CustomerType.NEW, 10, false));
    }

    @Test
    void shouldNotExceedMaximumDiscountOfFifteenPercent() {
        int actual = calculator.calculateDiscount(
                CustomerType.PREMIUM, 10, true);

        assertEquals(15, actual);
    }
}