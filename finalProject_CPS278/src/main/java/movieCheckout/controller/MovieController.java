package movieCheckout.controller;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import movieCheckout.entity.Checkout;
import movieCheckout.entity.Customer;
import movieCheckout.entity.Movie;

@Controller
@RequestMapping("/movies")
public class MovieController {
	
	@Autowired
	private MovieService movieService;
	
	@Autowired
	private CustomerService customerService;
	

	
	@GetMapping("/")
	public String redirectToHome() {
		return "redirect:/movies/homepage";
	}
	

	
	@GetMapping("/homepage")
	public String showHome(Model model, HttpSession session) {
		
		Integer activeCustomerId = (Integer) session.getAttribute("activeCustomerId");
		
		if(activeCustomerId == null) {
			//Setting the default customer to use
			activeCustomerId = 1; 
		}
		
		
		model.addAttribute("customers", customer.getAllCustomers());
		model.addAttribute("movies", movieService.getAllmovies());
		model.addAttribute("activeCustomer", customerService.getCustomerById(activeCustomerId));
		model.addAttribute("newMovie", new Movie());
		
		return "homepage";
		
	}
	
	
	
	@GetMapping("/all")
	String showAllMovies(Model model) {
		List<Movie> movies = movieService.getAllMovies();
		model.addAttribute("movies", movies); //Send over to view
		
		return "movie-list"; //Forward to webpage
	}
	
	@PostMapping("/search")
	public String searchMovies(@RequestParam("keyword") String keyword, Model model) {
		List<Movie> movies = movieService.searchMovies(keyword);
		List<Customer> customers = customerService.getAllCustomers();
		Customer activeCustomer = customerService.getCustomerById(activeCustomerId);
		
		model.addAttribute("customers", customers);
		model.addAttribute("movies", movies);
		model.addAttribute("activeCustomer", activeCustomer);
		model.addAttribute("newMovie", new Movie());
		
		return "homepage";
		
	}
	

	
	@PostMapping("/addMovie")
	public String addMovie(@ModelAttribute("addMovie") Movie movie) {
		movieService.saveMovie(movie);
		return "redirect:/movies/homepage";
	}
	

	

	
	
}
