package movieCheckout.entity;

import java.time.LocalDate;

import javax.persistence.*;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="checkout")
public class Checkout {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="idcheckout")
	private int idcheckout;
	
	@Column(name="checkoutDate")
	LocalDate checkoutDate;
	
	@Column(name="returnDate")
	LocalDate returnDate;
	
	@ManyToOne
	@JoinColumn(name="idcustomer")
	Customer customer;
	
	@ManyToOne
	@JoinColumn(name="movie")
	Movie movie;

	public int getIdcheckout() {
		return idcheckout;
	}

	public void setIdcheckout(int idcheckout) {
		this.idcheckout = idcheckout;
	}

	public LocalDate getCheckoutDate() {
		return checkoutDate;
	}

	public void setCheckoutDate(LocalDate checkoutDate) {
		this.checkoutDate = checkoutDate;
	}

	public LocalDate getReturnDate() {
		return returnDate;
	}

	public void setReturnDate(LocalDate returnDate) {
		this.returnDate = returnDate;
	}

	public Customer getCustomer() {
		return customer;
	}

	public void setCustomer(Customer customer) {
		this.customer = customer;
	}

	public Movie getMovie() {
		return movie;
	}

	public void setMovie(Movie movie) {
		this.movie = movie;
	}
	
	public Checkout() {
		
	}

	public Checkout(LocalDate checkoutDate, LocalDate returnDate, Customer customer, Movie movie) {
		super();
		this.checkoutDate = checkoutDate;
		this.returnDate = returnDate;
		this.customer = customer;
		this.movie = movie;
	}
	
	
	
}
