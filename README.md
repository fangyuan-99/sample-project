# Online Store

Shipping costs 15 SAR. Orders with a subtotal of at least 100 SAR qualify for
free shipping before coupons. A coupon reduces the merchandise price only.
Amounts are whole SAR. Subtotal must be 1–1,000,000 and coupon 0–subtotal.

Open pom.xml in IntelliJ with JDK 21. Run StoreApplication or use
`mvn spring-boot:run`. Run `mvn test` to check the pricing rules.

POST /api/shipping/quote on localhost port 8081. Try requests.http.
