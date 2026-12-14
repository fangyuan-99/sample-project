package store;

import org.springframework.stereotype.Service;

@Service
public class ShippingService {
    public record Quote(int payable, int shippingFee, int total) {}

    public Quote quote(int subtotal, int coupon) {
        int payable = subtotal - coupon;
        int shippingFee = subtotal >= 100 ? 0 : 15;
        return new Quote(payable, shippingFee, payable + shippingFee);
    }
}
