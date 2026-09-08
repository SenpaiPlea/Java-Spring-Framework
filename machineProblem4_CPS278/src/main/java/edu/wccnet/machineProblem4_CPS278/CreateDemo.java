package edu.wccnet.machineProblem4_CPS278;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import edu.wccnet.machineProblem4_CPS278.entity.Customer;
import edu.wccnet.machineProblem4_CPS278.entity.Pizza;
import edu.wccnet.machineProblem4_CPS278.entity.PizzaOrder;
import machineProblem4_CPS278.util.HibernateUtil;

/**
 * 
 * @author Sen
 *create a java file called “CreateDemo”. “CreateDemo” should create two customers. The
first customer will have 2 pizzas ordered, the second customer will have one pizza
ordered. Then save everything into the database. (You can hardcode the values in your
code or you can make the user enter the values through the keyboard.)

 */
public class CreateDemo {
	
    public static void run() {
    	
    	SessionFactory factory = HibernateUtil.getSessionFactory();
    	Session session = factory.openSession();
    	session.beginTransaction();
    	
    	Customer customer1 = new Customer(
    			"John", 
    			"Doe", 
    			"123 Main St",
                "Ann Arbor", 
                "MI", 
                "48103"
    			);
    	
    	PizzaOrder order1 = new PizzaOrder(customer1);
    	PizzaOrder order2 = new PizzaOrder(customer1);
    	
    	Pizza pizza1 = new Pizza("Large", "Pepperoni", order1);
    	Pizza pizza2 = new Pizza("Medium", "Mushroom", order1);
    	
    	//Second order for customer1 to show multiple orders from the same user
    	Pizza pizza3 = new Pizza("Small", "Cheese", order2);
    	
    	
    	order1.getPizzas().add(pizza1);
    	order1.getPizzas().add(pizza2);
    	order2.getPizzas().add(pizza3);
    	
    	
    	customer1.getOrders().add(order1);
    	customer1.getOrders().add(order2);
    	
    	
    	// Create second customer
    	Customer customer2 = new Customer(
    			"Jane", 
    			"Smith", 
    			"456 Oak Ave",
    			"Ypsilanti", 
    			"MI", 
    			"48197"
    			);

    	PizzaOrder order3 = new PizzaOrder(customer2);


    	Pizza pizza4 = new Pizza("Large", "Sausage", order3);


    	order3.getPizzas().add(pizza4);


    	customer2.getOrders().add(order3);
    	
    	
    	session.save(customer1);
    	session.save(customer2);
    	
    	session.getTransaction().commit();
    	
//    	HibernateUtil.shutdown();
    	System.out.println("Customers and their orders have been submitted.");
    	
    }
	
	
}
