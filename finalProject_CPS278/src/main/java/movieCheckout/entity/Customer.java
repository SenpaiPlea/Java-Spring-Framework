package movieCheckout.entity;

import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;


@Entity
@Table(name="customer")
public class Customer {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="id")
	private int id;
	
	@Column(name="fname")
	private String fname;
	
	@Column(name="lname")
	private String lname;
	
	@Column(name="email")
	private String email;
	
	@OneToMany(mappedBy = "customer")
	List<Checkout> checkoutHistory;

	
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getFname() {
		return fname;
	}

	public void setFname(String fname) {
		this.fname = fname;
	}

	public String getLname() {
		return lname;
	}

	public void setLname(String lname) {
		this.lname = lname;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public List<Checkout> getCheckoutHistory() {
		return checkoutHistory;
	}

	public void setCheckoutHistory(List<Checkout> checkoutHistory) {
		this.checkoutHistory = checkoutHistory;
	}
	
	
	public Customer() {
		
	}

	public Customer(String fname, String lname, String email) {
		super();
		this.fname = fname;
		this.lname = lname;
		this.email = email;
	}
	


    // Helper method
//    public void addOrder(Order order) {
//        orders.add(order);
//        order.setCustomer(this);
//    }
//
//    public void removeOrder(Order order) {
//        orders.remove(order);
//        order.setCustomer(null);
//    }
	
	
	
	
}
