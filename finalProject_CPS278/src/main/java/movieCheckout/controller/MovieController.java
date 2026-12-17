package movieCheckout.controller;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import movieCheckout.entity.Movie;
import movieCheckout.service.CheckoutService;
import movieCheckout.service.MovieService;

@Controller
@RequestMapping("/movies")
public class MovieController {

    @Autowired
    private MovieService movieService;

    @Autowired
    private CheckoutService checkoutService;

    @GetMapping({"", "/"})
    public String redirectToHomepage() {
        return "redirect:/movies/homepage";
    }

    // Shows all movies, or only matching movies when a keyword is supplied
    @GetMapping("/homepage")
    public String showHomepage(@RequestParam(value = "keyword", required = false) String keyword,
                               Model model, HttpSession session) {

        int activeCustomerId = SessionUtil.getActiveCustomerId(session);

        Movie newMovie = new Movie();
        newMovie.setCopies(1);

        model.addAttribute("movies", movieService.searchMovies(keyword));
        model.addAttribute("keyword", keyword);
        model.addAttribute("openMovieIds", checkoutService.getOpenMovieIds(activeCustomerId));
        model.addAttribute("newMovie", newMovie);

        return "homepage";
    }

    @PostMapping("/addMovie")
    public String addMovie(@ModelAttribute("newMovie") Movie movie, RedirectAttributes redirectAttributes) {
        if (movieService.addMovie(movie)) {
            redirectAttributes.addFlashAttribute("message", "\"" + movie.getTitle() + "\" was added.");
        } else {
            redirectAttributes.addFlashAttribute("error",
                    "A movie needs a title and at least 1 copy.");
        }
        return "redirect:/movies/homepage";
    }
}