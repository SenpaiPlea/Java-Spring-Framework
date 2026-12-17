package movieCheckout.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import movieCheckout.entity.Movie;

@Repository
public class MovieDAO {

    @Autowired
    private SessionFactory sessionFactory;

    private Session currentSession() {
        return sessionFactory.getCurrentSession();
    }

    public List<Movie> findAll() {
        return currentSession()
                .createQuery("FROM Movie ORDER BY title", Movie.class)
                .getResultList();
    }

    public Movie findById(int idmovie) {
        return currentSession().get(Movie.class, idmovie);
    }

    // Case-insensitive exact title match; returns null if nothing is found
    public Movie findByTitle(String title) {
        return currentSession()
                .createQuery("FROM Movie WHERE LOWER(title) = :title", Movie.class)
                .setParameter("title", title.toLowerCase())
                .setMaxResults(1)
                .uniqueResult();
    }

    // Keyword search across title and description
    public List<Movie> search(String keyword) {
        String pattern = "%" + keyword.toLowerCase() + "%";
        return currentSession()
                .createQuery("FROM Movie WHERE LOWER(title) LIKE :pattern "
                        + "OR LOWER(description) LIKE :pattern ORDER BY title", Movie.class)
                .setParameter("pattern", pattern)
                .getResultList();
    }

    public void save(Movie movie) {
        currentSession().saveOrUpdate(movie);
    }
}