package movieCheckout.controller;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import movieCheckout.entity.Customer;
import movieCheckout.service.CustomerService;

//adds the customer list and the active customer to every page's model automatically, since the header dropdown on every page needs them
@ControllerAdvice(basePackages = "movieCheckout.controller")
public class GlobalModelAdvice {

    @Autowired
    private CustomerService customerService;

    @ModelAttribute("customers")
    public List<Customer> populateCustomers() {
        return customerService.getAllCustomers();
    }

    @ModelAttribute("activeCustomer")
    public Customer populateActiveCustomer(HttpSession session) {
        return customerService.getCustomerById(SessionUtil.getActiveCustomerId(session));
    }
}