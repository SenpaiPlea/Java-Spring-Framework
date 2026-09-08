package movieCheckout.rest;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import movieCheckout.entity.Checkout;
import movieCheckout.entity.Movie;

@RestController
@RequestMapping("/api")
public class MovieRestController {
	

	
	
	//GET /api/movies
	@GetMapping("/movies")
	Movie getMovieByTitle(@RequestParam String title) {
		return movieService.findByTitle(title); //Converts object to JSON data
	}
	
	
	//GET /api/checkout-history
	@GetMapping("/checkout-history")
	List<Checkout> getHistory(@RequestParam int idcustomer) {
		return checkoutService.getHistoryByCustomer(idcustomer);
	}
	
	
}
