package movieCheckout.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import movieCheckout.dao.MovieDAO;
import movieCheckout.entity.Movie;

@Service
@Transactional(readOnly = true)
public class MovieService {

    @Autowired
    private MovieDAO movieDAO;

    public List<Movie> getAllMovies() {
        return movieDAO.findAll();
    }

    public Movie getMovieById(int idmovie) {
        return movieDAO.findById(idmovie);
    }

    public Movie findByTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            return null;
        }
        return movieDAO.findByTitle(title.trim());
    }

    // A blank keyword returns every movie
    public List<Movie> searchMovies(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return movieDAO.findAll();
        }
        return movieDAO.search(keyword.trim());
    }

    // Returns false if the movie is invalid (blank title or fewer than 1 copy)
    @Transactional
    public boolean addMovie(Movie movie) {
        if (movie.getTitle() == null || movie.getTitle().trim().isEmpty() || movie.getCopies() < 1) {
            return false;
        }
        movie.setTitle(movie.getTitle().trim());
        movieDAO.save(movie);
        return true;
    }
}