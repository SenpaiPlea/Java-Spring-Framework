package edu.wccnet.machineProblem4_CPS278.entity;

import javax.persistence.*;

@Entity
@Table(name="pizza")
public class Pizza {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="id")
	private int id;
	
	@Column(name= "size")
	private String size;
	@Column(name = "topping")
	private String topping;

	
	@ManyToOne(cascade = CascadeType.PERSIST)
	@JoinColumn(name="orderID")
	private PizzaOrder pizzaOrder;
	
	public Pizza() {
		
	}

	public Pizza(String size, String topping, PizzaOrder pizzaOrder) {
		this.size = size;
		this.topping = topping;
		this.pizzaOrder = pizzaOrder;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getSize() {
		return size;
	}

	public void setSize(String size) {
		this.size = size;
	}

	public String getTopping() {
		return topping;
	}

	public void setTopping(String topping) {
		this.topping = topping;
	}

	@Override
	public String toString() {
		return "Pizza [id=" + id + ", size=" + size + ", topping=" + topping + "]";
	}

	
}
