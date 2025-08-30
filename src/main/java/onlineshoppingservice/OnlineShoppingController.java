package onlineshoppingservice;

import onlineshoppingservice.OnlineShoppingSystem;
import onlineshoppingservice.decorator.GiftWrapDecorator;
import onlineshoppingservice.models.*;
import onlineshoppingservice.strategy.CreditCardPaymentStrategy;
import onlineshoppingservice.strategy.UPIPaymentStrategy;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/shopping")
public class OnlineShoppingController {

    private final OnlineShoppingSystem system = OnlineShoppingSystem.getInstance();

    // --- Product APIs ---
    @PostMapping("/products")
    public String addProduct(@RequestBody Product product, @RequestParam int stock) {
        system.addProduct(product, stock);
        return "Product added: " + product.getName();
    }

    @GetMapping("/products/search")
    public List<Product> searchProducts(@RequestParam String name) {
        return system.searchProducts(name);
    }

    // --- Customer APIs ---
    @PostMapping("/customers")
    public Customer registerCustomer(@RequestParam String name,
                                     @RequestParam String email,
                                     @RequestParam String password,
                                     @RequestBody Address address) {
        return system.registerCustomer(name, email, password, address);
    }

    // --- Cart APIs ---
    @PostMapping("/cart/{customerId}/add")
    public String addToCart(@PathVariable String customerId,
                            @RequestParam String productId,
                            @RequestParam int quantity,
                            @RequestParam(defaultValue = "false") boolean giftWrap) {
        Product product = system.searchProducts(productId).stream().findFirst().orElse(null);
        if (product == null) {
            return "Product not found.";
        }

        if (giftWrap) {
            product = new GiftWrapDecorator(product);
        }
        system.addToCart(customerId, product.getId(), quantity);
        return "Product added to cart for customer: " + customerId;
    }

    @GetMapping("/cart/{customerId}")
    public ShoppingCart viewCart(@PathVariable String customerId) {
        return system.getCustomerCart(customerId);
    }

    // --- Order APIs ---
    @PostMapping("/orders/{customerId}/credit")
    public Order placeOrderWithCreditCard(@PathVariable String customerId,
                                          @RequestParam String cardNumber) {
        return system.placeOrder(customerId, new CreditCardPaymentStrategy(cardNumber));
    }

    @PostMapping("/orders/{customerId}/upi")
    public Order placeOrderWithUPI(@PathVariable String customerId,
                                   @RequestParam String upiId) {
        return system.placeOrder(customerId, new UPIPaymentStrategy(upiId));
    }

    // --- Order State ---
    @PostMapping("/orders/{orderId}/ship")
    public String shipOrder(@PathVariable String orderId) {
        Order order = getOrderById(orderId);
        if (order == null) return "Order not found.";
        order.shipOrder();
        return "Order shipped: " + orderId;
    }

    @PostMapping("/orders/{orderId}/deliver")
    public String deliverOrder(@PathVariable String orderId) {
        Order order = getOrderById(orderId);
        if (order == null) return "Order not found.";
        order.deliverOrder();
        return "Order delivered: " + orderId;
    }

    @PostMapping("/orders/{orderId}/cancel")
    public String cancelOrder(@PathVariable String orderId) {
        Order order = getOrderById(orderId);
        if (order == null) return "Order not found.";
        order.cancelOrder();
        return "Attempted to cancel order: " + orderId;
    }

    // --- Helper to fetch orders (since system.orders is private) ---
    private Order getOrderById(String orderId) {
        // In production: expose method from OnlineShoppingSystem to fetch order
        try {
            // Reflection or accessor - you should add a getter in OnlineShoppingSystem
            return (Order) OnlineShoppingSystem.class
                    .getDeclaredField("orders")
                    .get(system)
                    .getClass()
                    .getMethod("get", Object.class)
                    .invoke(((Map<?, ?>) OnlineShoppingSystem.class.getDeclaredField("orders").get(system)), orderId);
        } catch (Exception e) {
            return null;
        }
    }
}
