package movieCheckout.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import movieCheckout.dao.CustomerDAO;
import movieCheckout.entity.Customer;

@Service
@Transactional(readOnly = true)
public class CustomerService {

    @Autowired
    private CustomerDAO customerDAO;

    public List<Customer> getAllCustomers() {
        return customerDAO.findAll();
    }

    public Customer getCustomerById(int idcustomer) {
        return customerDAO.findById(idcustomer);
    }
}