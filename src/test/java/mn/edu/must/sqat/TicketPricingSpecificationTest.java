package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class TicketPricingSpecificationTest {

    private final TicketPricing pricing = new TicketPricing();

    @ParameterizedTest(name = "age={0}, expected={1}")
    @CsvSource({
        "0, 0", "1, 0", "4, 0", "5, 0",
        "6, 5000", "7, 5000", "16, 5000", "17, 5000",
        "18, 10000", "19, 10000", "63, 10000", "64, 10000",
        "65, 4000", "66, 4000", "119, 4000", "120, 4000"
    })
    void basePriceAtBoundaries(int age, int expectedPrice) {
        assertEquals(expectedPrice, pricing.basePrice(age), "age=" + age);
    }

    @ParameterizedTest(name = "invalid age={0}")
    @ValueSource(ints = {-2, -1, 121, 122})
    void basePriceRejectsInvalidAge(int age) {
        assertThrows(IllegalArgumentException.class, () -> pricing.basePrice(age));
    }

    @ParameterizedTest(name = "groupSize={0}")
    @ValueSource(ints = {-1, 0})
    void finalPriceRejectsInvalidGroup(int groupSize) {
        assertThrows(IllegalArgumentException.class, () -> pricing.finalPrice(30, false, groupSize));
    }

    @ParameterizedTest(name = "age={0}, weekend={1}, groupSize={2}, expected={3}")
    @CsvSource({
        "30, false, 1, 10000",
        "30, false, 2, 10000",
        "30, false, 8, 10000",
        "30, false, 9, 10000",
        "30, false, 10, 8500",
        "30, false, 11, 8500",
        "30, true, 1, 12000",
        "30, true, 9, 12000",
        "30, true, 10, 10200",
        "30, true, 11, 10200",
        "12, true, 10, 5100",
        "70, true, 10, 4080",
        "3, true, 10, 0"
    })
    void finalPriceMatchesSpecification(int age, boolean weekend, int groupSize, int expectedPrice) {
        String input = "age=" + age + ", weekend=" + weekend + ", groupSize=" + groupSize;
        assertEquals(expectedPrice, pricing.finalPrice(age, weekend, groupSize), input);
    }

    @ParameterizedTest(name = "invalid age={0}")
    @ValueSource(ints = {-1, 121})
    void finalPriceRejectsInvalidAge(int age) {
        assertThrows(IllegalArgumentException.class, () -> pricing.finalPrice(age, false, 1));
    }
}
