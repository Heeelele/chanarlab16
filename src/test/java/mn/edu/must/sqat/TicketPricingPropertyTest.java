package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class TicketPricingPropertyTest {

    private final TicketPricing pricing = new TicketPricing();

    @Test
    void groupDiscountNeverRaisesPrice() {
        Random random = new Random(20261220L);
        for (int age = 0; age <= 120; age++) {
            for (boolean weekend : new boolean[] {false, true}) {
                int regular = pricing.finalPrice(age, weekend, 1);
                for (int i = 0; i < 20; i++) {
                    int size = random.nextInt(10, 10001);
                    int discounted = pricing.finalPrice(age, weekend, size);
                    String context = "age=" + age + ", weekend=" + weekend + ", size=" + size;
                    assertTrue(discounted >= 0 && discounted <= regular, context);
                    assertEquals(85 * regular, 100 * discounted, context);
                }
            }
        }
    }

    @Test
    void freeTicketStaysFreeWithBothAdjustments() {
        assertEquals(0, pricing.finalPrice(5, true, 10));
    }

    @Test
    void finalPriceRejectsOutOfRangeAge() {
        assertThrows(IllegalArgumentException.class, () -> pricing.finalPrice(-1, false, 1));
        assertThrows(IllegalArgumentException.class, () -> pricing.finalPrice(121, true, 10));
    }
}
