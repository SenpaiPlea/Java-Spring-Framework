package edu.wccnet.sealfleming.machineProblem1_CPS278;


// Order class should have attributes: customer, array of pizzas, number of pizzas
public class Order {
	 private Customer customer;
	    private Pizza[] pizzas;
	    private int numberOfPizzas;

	    public Order(Customer customer, Pizza[] pizzas) {
	        this.customer = customer;
	        this.pizzas = pizzas;
	        this.numberOfPizzas = pizzas.length;
	    }

	    public Customer getCustomer() {
	        return customer;
	    }

	    public Pizza[] getPizzas() {
	        return pizzas;
	    }

	    public int getNumberOfPizzas() {
	        return numberOfPizzas;
	    }

	    @Override
	    public String toString() {
	        StringBuilder sb = new StringBuilder();
	        sb.append("Order Confirmation:\n");
	        sb.append(customer).append("\n");
	        sb.append(numberOfPizzas).append(" pizza/s:\n");

	        for (Pizza p : pizzas) {
	            sb.append(p).append("\n");
	        }

	        return sb.toString();
	    }
	}