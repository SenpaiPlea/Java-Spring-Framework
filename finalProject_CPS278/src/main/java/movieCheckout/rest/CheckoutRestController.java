package movieCheckout.rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import movieCheckout.entity.Checkout;
import movieCheckout.service.CheckoutService;
import movieCheckout.service.CustomerService;

@RestController
@RequestMapping("/api")
public class CheckoutRestController {

    @Autowired
    private CheckoutService checkoutService;

    @Autowired
    private CustomerService customerService;

    // GET /api/checkout-history?idcustomer=1
    @GetMapping("/checkout-history")
    public ResponseEntity<List<Checkout>> getCheckoutHistory(@RequestParam("idcustomer") int idcustomer) {
        if (customerService.getCustomerById(idcustomer) == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(checkoutService.getCheckoutHistory(idcustomer));
    }
}