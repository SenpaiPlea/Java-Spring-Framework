package edu.wccnet.machineProblem4_CPS278;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import edu.wccnet.machineProblem4_CPS278.entity.Customer;
import edu.wccnet.machineProblem4_CPS278.entity.Pizza;
import edu.wccnet.machineProblem4_CPS278.entity.PizzaOrder;
import machineProblem4_CPS278.util.HibernateUtil;
/**
 * 
 * @author Sen
 *create a java file called “CreateDemo2”. “CreateDemo2” should be able to retrieve the
first customer using the id, then create a new order for this customer. Save the new
order into the database. (Values can be hardcoded.)

 */
public class CreateDemo2 {
	public static void run(Scanner scanner) {

		SessionFactory factory = HibernateUtil.getSessionFactory();
		Session session = factory.openSession();
		session.beginTransaction();
//		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Here is a list of all customers:");
		Query<Customer> query = session.createQuery("FROM Customer", Customer.class);
		List<Customer> customers = query.getResultList();
		for (int i = 0; i < customers.size(); i++) {
			System.out.println((i + 1) + ". " + customers.get(i));
		}

		System.out.print("Please select a customer by entering their list number (1-" + customers.size() + "): ");
		int customerID = scanner.nextInt();
		
//		System.out.print("Please enter your customer ID: ");
//		int customerID = scanner.nextInt();

		
		Customer customer = session.get(Customer.class, customerID);
//		Customer customer = session.get(Customer.class, 1);
		
		if(customer != null) {
			System.out.println("Found customer: " + customer);
			
			
			PizzaOrder newOrder = new PizzaOrder(customer);
			Pizza newPizza = new Pizza("Massive", "cheese", newOrder);
			
			newOrder.getPizzas().add(newPizza);
			
			session.save(newOrder);
			session.getTransaction().commit();
			System.out.println("New order added.");
			

		} else {
			System.out.println("Customer not found.");
			session.getTransaction().rollback();
		}
		
		
//		scanner.close();
//		HibernateUtil.shutdown();
	}
}
