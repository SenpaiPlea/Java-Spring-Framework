package movieCheckout.controller;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import movieCheckout.service.CustomerService;

@Controller
@RequestMapping("/customers")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    // Switches the active customer, then returns to the page the user was on
    @PostMapping("/switch")
    public String switchCustomer(@RequestParam("idcustomer") int idcustomer,
                                 @RequestParam(value = "returnTo", required = false) String returnTo,
                                 HttpSession session) {

        if (customerService.getCustomerById(idcustomer) != null) {
            SessionUtil.setActiveCustomerId(session, idcustomer);
        }

        if ("/checkout/history".equals(returnTo)) {
            return "redirect:/checkout/history";
        }
        return "redirect:/movies/homepage";
    }
}