package movieCheckout.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import movieCheckout.entity.Checkout;

//talks to the database directly
//uses the sessionFactory, then redirects to homepage on a success
@Repository
public class CheckoutDAO {

    @Autowired
    private SessionFactory sessionFactory;

    private Session currentSession() {
        return sessionFactory.getCurrentSession();
    }

    public void save(Checkout checkout) {
        currentSession().saveOrUpdate(checkout);
    }

    // Full history for one customer, newest first
    public List<Checkout> findByCustomerId(int idcustomer) {
        return currentSession()
                .createQuery("SELECT c FROM Checkout c JOIN FETCH c.movie "
                        + "WHERE c.customer.idcustomer = :idcustomer "
                        + "ORDER BY c.checkoutDate DESC, c.idcheckout DESC", Checkout.class)
                .setParameter("idcustomer", idcustomer)
                .getResultList();
    }

    // The checkout that is still open (not yet returned) for this customer and movie
    public Checkout findOpenCheckout(int idcustomer, int idmovie) {
        return currentSession()
                .createQuery("FROM Checkout c WHERE c.customer.idcustomer = :idcustomer "
                        + "AND c.movie.idmovie = :idmovie AND c.returnDate IS NULL", Checkout.class)
                .setParameter("idcustomer", idcustomer)
                .setParameter("idmovie", idmovie)
                .setMaxResults(1)
                .uniqueResult();
    }

    // IDs of movies this customer currently has out (used to show Return vs. Checkout buttons)
    public List<Integer> findOpenMovieIds(int idcustomer) {
        return currentSession()
                .createQuery("SELECT c.movie.idmovie FROM Checkout c "
                        + "WHERE c.customer.idcustomer = :idcustomer AND c.returnDate IS NULL", Integer.class)
                .setParameter("idcustomer", idcustomer)
                .getResultList();
    }
}