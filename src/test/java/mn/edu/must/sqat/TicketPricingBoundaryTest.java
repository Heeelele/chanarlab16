package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class TicketPricingBoundaryTest {

    private final TicketPricing pricing = new TicketPricing();

    @ParameterizedTest(name = "{0}")
    @CsvSource({
        "T1, -2",
        "T2, -1",
        "T19, 121",
        "T20, 122"
    })
    void invalidAgeThrows(String id, int age) {
        assertThrows(IllegalArgumentException.class, () -> pricing.basePrice(age), id);
    }

    @ParameterizedTest(name = "{0}")
    @CsvSource({
        "T3, 0, 0",
        "T4, 1, 0",
        "T5, 4, 0",
        "T6, 5, 0",
        "T7, 6, 5000",
        "T8, 7, 5000",
        "T9, 16, 5000",
        "T10, 17, 5000",
        "T11, 18, 10000",
        "T12, 19, 10000",
        "T13, 63, 10000",
        "T14, 64, 10000",
        "T15, 65, 4000",
        "T16, 66, 4000",
        "T17, 119, 4000",
        "T18, 120, 4000"
    })
    void basePriceAtBoundaries(String id, int age, int expected) {
        assertEquals(expected, pricing.basePrice(age), id);
    }

    @ParameterizedTest(name = "{0}")
    @CsvSource({
        "T21, 30, false, -1",
        "T22, 30, false, 0"
    })
    void invalidGroupThrows(String id, int age, boolean weekend, int size) {
        assertThrows(IllegalArgumentException.class, () -> pricing.finalPrice(age, weekend, size), id);
    }

    @ParameterizedTest(name = "{0}")
    @CsvSource({
        "T23, 30, false, 1, 10000",
        "T24, 30, false, 2, 10000",
        "T25, 30, false, 8, 10000",
        "T26, 30, false, 9, 10000",
        "T27, 30, false, 10, 8500",
        "T28, 30, false, 11, 8500",
        "T29, 30, true, 1, 12000",
        "T30, 30, true, 9, 12000",
        "T31, 30, true, 10, 10200",
        "T32, 30, true, 11, 10200"
    })
    void finalPriceAtBoundaries(String id, int age, boolean weekend, int size, int expected) {
        assertEquals(expected, pricing.finalPrice(age, weekend, size), id);
    }
}
