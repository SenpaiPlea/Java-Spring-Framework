package movieCheckout.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import movieCheckout.dao.CheckoutDAO;
import movieCheckout.dao.CustomerDAO;
import movieCheckout.dao.MovieDAO;
import movieCheckout.entity.Checkout;
import movieCheckout.entity.Customer;
import movieCheckout.entity.Movie;

//loads customer and movie, checks available copies [and if customer has the movie checkout out already]
//if it fails, throws exceptions from CheckoutException
//if it passes, subtracts from available copies and writes new row to Checkout with the date
//@Transactional makes sure both actions succeed, or it rolls back both. stops duplicates/orphaned entries
@Service
@Transactional(readOnly = true)
public class CheckoutService {

    @Autowired
    private CheckoutDAO checkoutDAO;

    @Autowired
    private CustomerDAO customerDAO;

    @Autowired
    private MovieDAO movieDAO;

    @Transactional
    public void checkoutMovie(int idcustomer, int idmovie) {
        Customer customer = customerDAO.findById(idcustomer);
        Movie movie = movieDAO.findById(idmovie);

        if (customer == null || movie == null) {
            throw new CheckoutException("Customer or movie not found.");
        }
        if (movie.getCopies() <= 0) {
            throw new CheckoutException("Sorry, no copies of \"" + movie.getTitle() + "\" are available.");
        }
        if (checkoutDAO.findOpenCheckout(idcustomer, idmovie) != null) {
            throw new CheckoutException("You already have \"" + movie.getTitle() + "\" checked out.");
        }

        // Both changes commit together, or neither does
        movie.setCopies(movie.getCopies() - 1);
        checkoutDAO.save(new Checkout(LocalDate.now(), customer, movie));
    }

    @Transactional
    public void returnMovie(int idcustomer, int idmovie) {
        Checkout checkout = checkoutDAO.findOpenCheckout(idcustomer, idmovie);

        if (checkout == null) {
            throw new CheckoutException("You do not have this movie checked out.");
        }

        checkout.setReturnDate(LocalDate.now());
        Movie movie = checkout.getMovie();
        movie.setCopies(movie.getCopies() + 1);
    }

    public List<Checkout> getCheckoutHistory(int idcustomer) {
        return checkoutDAO.findByCustomerId(idcustomer);
    }

    public List<Integer> getOpenMovieIds(int idcustomer) {
        return checkoutDAO.findOpenMovieIds(idcustomer);
    }
}