package movieCheckout.controller;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
@RequestMapping("/customers")
public class CustomerController {
	
	
	@Autowired
	private CustomerService customerService;
	
	
	@PostMapping("/switch")
	public String switchCustomer(@RequestParam("idcustomer") int idcustomer,
									HttpSession session) {
		
		session.setAttribute("activeCustomerId", idcustomer);
		return "redirect:/movie/homepage";
	}
	
	
	
	
	
	
}
