package movieCheckout.dao;

import java.util.List;

import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import movieCheckout.entity.Customer;

@Repository
public class CustomerDAO {

    @Autowired
    private SessionFactory sessionFactory;

    public List<Customer> findAll() {
        return sessionFactory.getCurrentSession()
                .createQuery("FROM Customer ORDER BY lname, fname", Customer.class)
                .getResultList();
    }

    public Customer findById(int idcustomer) {
        return sessionFactory.getCurrentSession().get(Customer.class, idcustomer);
    }
}