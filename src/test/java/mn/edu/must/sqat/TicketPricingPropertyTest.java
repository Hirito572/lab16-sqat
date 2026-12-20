package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class TicketPricingPropertyTest {
    private final TicketPricing pricing = new TicketPricing();

    @Test
    void groupDiscountIsStableAndNeverIncreasesTheFare() {
        Random random = new Random(31316L);
        for (int i = 0; i < 1000; i++) {
            int age = random.nextInt(121);
            boolean weekend = random.nextBoolean();
            int smallGroup = random.nextInt(9) + 1;
            int largeGroup = random.nextInt(Integer.MAX_VALUE - 9) + 10;
            String sample = "case " + i + ", age=" + age + ", weekend=" + weekend
                    + ", groups=" + smallGroup + "/" + largeGroup;
            int regular = pricing.finalPrice(age, weekend, smallGroup);
            int discounted = pricing.finalPrice(age, weekend, largeGroup);

            assertEquals(pricing.finalPrice(age, weekend, 1), regular, sample);
            assertTrue(discounted >= 0 && discounted <= regular, sample);
            assertEquals(regular * 85L / 100, discounted, sample);
            assertEquals(pricing.finalPrice(age, weekend, 10), discounted, sample);
        }
    }
}
