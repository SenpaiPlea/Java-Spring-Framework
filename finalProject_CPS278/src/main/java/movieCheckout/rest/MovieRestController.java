package movieCheckout.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import movieCheckout.entity.Movie;
import movieCheckout.service.MovieService;

@RestController
@RequestMapping("/api")
public class MovieRestController {

    @Autowired
    private MovieService movieService;

    // GET /api/movies?title=Inception
    @GetMapping("/movies")
    public ResponseEntity<Movie> getMovieByTitle(@RequestParam("title") String title) {
        Movie movie = movieService.findByTitle(title);
        if (movie == null) {
            return ResponseEntity.notFound().build();   // HTTP 404
        }
        return ResponseEntity.ok(movie);                // Movie is converted to JSON
    }
}