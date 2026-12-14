package store;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class ShippingController {
    private final ShippingService shipping;

    public ShippingController(ShippingService shipping) {
        this.shipping = shipping;
    }

    public record Cart(int subtotal, int coupon) {}

    @PostMapping("/api/shipping/quote")
    public ShippingService.Quote quote(@RequestBody Cart cart) {
        if (cart.subtotal() < 1 || cart.subtotal() > 1_000_000 ||
                cart.coupon() < 0 || cart.coupon() > cart.subtotal()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
        }
        return shipping.quote(cart.subtotal(), cart.coupon());
    }
}
