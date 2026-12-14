package store;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ShippingServiceTest {
    private final ShippingService shipping = new ShippingService();

    @Test
    void smallOrder() {
        assertEquals(65, shipping.quote(50, 0).total());
    }

    @Test
    void exactThreshold() {
        assertEquals(100, shipping.quote(100, 0).total());
    }

    @Test
    void discountedLargeOrder() {
        assertEquals(130, shipping.quote(150, 20).total());
    }
}
