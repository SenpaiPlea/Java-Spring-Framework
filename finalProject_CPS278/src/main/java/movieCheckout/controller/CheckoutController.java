package movieCheckout.controller;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/checkout")
public class CheckoutController {
	
	@Autowired
	private CheckoutService checkoutService;
	@Autowired
	private CustomerService customerService;
	@Autowired
	private MovieService movieService;
	
	
	@PostMapping("/checkout")
	public String checkoutMovie(
		@RequestParam("idmovie") int idmovie, 
		Model model, HttpSession session) {
		
	Integer activeCustomerId = (Integer) session.getAttribute("activeCustomerId");
	if(activeCustomerId == null) activeCustomerId = 1;
		
	boolean success = checkoutService.checkoutMovie(activeCustomerId, idmovie);
	
	if(!success) {
		model.addAttribute("error", "There was a problem checking out this movie. Please ensure there are available copies for rental");
	}
	
	return "redirect:/movies/homepage";
	
}
	
	@PostMapping("/returnMovie")
	public String returnMovie(
		@RequestParam("idmovie") int idmovie, 
		Model model, HttpSession session) {
		
	Integer activeCustomerId = (Integer) session.getAttribute("activeCustomerId");
	if(activeCustomerId == null) activeCustomerId = 1;
		
	boolean success = checkoutService.returnMovie(activeCustomerId, idmovie);
	
	if(!success) {
		model.addAttribute("error", "There was a problem returning this movie. Please contact support");
	}
	
	return "redirect:/movies/homepage";
	
}
	
	@GetMapping("/checkoutHistory")
	public String showCheckoutHistory(Model model, HttpSession session) {
		
		Integer activeCustomerId = (Integer) session.getAttribute("activeCustomerId");
		if(activeCustomerId == null) activeCustomerId = 1;
		
		
		model.addAttribute("checkouts", checkoutService.getCheckouthistory(activeCustomerId));
		model.addAttribute("activeCustomer", customerService.getCustomerById(activeCustomerId));
		model.addAttribute("customers", customerService.getAllCustomers());
		
		return "checkoutHistory";
	
}
	
	
}
