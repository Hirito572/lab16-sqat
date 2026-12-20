package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class TicketPricingBoundaryTest {
    private final TicketPricing pricing = new TicketPricing();

    @ParameterizedTest(name = "{0} basePrice({1}) rejects invalid input")
    @CsvSource({
        "T01, -1",
        "T10, 121"
    })
    void rejectsAgeOutsideRange(String id, int age) {
        assertThrows(IllegalArgumentException.class, () -> pricing.basePrice(age), id);
    }

    @ParameterizedTest(name = "{0} basePrice({1}) = {2}")
    @CsvSource({
        "T02, 0, 0",
        "T03, 5, 0",
        "T04, 6, 5000",
        "T05, 17, 5000",
        "T06, 18, 10000",
        "T07, 64, 10000",
        "T08, 65, 4000",
        "T09, 120, 4000"
    })
    void basePriceAtAgeBoundaries(String id, int age, int expected) {
        assertEquals(expected, pricing.basePrice(age), id);
    }

    @ParameterizedTest(name = "{0} finalPrice({1}, {2}, {3}) rejects invalid input")
    @CsvSource({
        "T11, 30, false, 0",
        "T20, -1, false, 1",
        "T21, 121, true, 10",
        "T22, 30, true, -1"
    })
    void rejectsInvalidBooking(String id, int age, boolean weekend, int size) {
        assertThrows(IllegalArgumentException.class, () -> pricing.finalPrice(age, weekend, size), id);
    }

    @ParameterizedTest(name = "{0} finalPrice({1}, {2}, {3}) = {4}")
    @CsvSource({
        "T12, 30, false, 1, 10000",
        "T13, 30, false, 9, 10000",
        "T14, 30, false, 10, 8500",
        "T15, 30, true, 9, 12000",
        "T16, 30, true, 10, 10200",
        "T17, 12, true, 11, 5100",
        "T18, 70, true, 1, 4800",
        "T19, 5, true, 10, 0",
        "T23, 120, false, 10, 3400"
    })
    void pricePerTicketByDayAndGroup(String id, int age, boolean weekend, int size, int expected) {
        assertEquals(expected, pricing.finalPrice(age, weekend, size), id);
    }
}
