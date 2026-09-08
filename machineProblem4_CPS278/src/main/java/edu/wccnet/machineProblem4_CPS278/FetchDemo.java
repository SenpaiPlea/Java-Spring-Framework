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
 * @author Sen create a java file called “FetchDemo”. “FetchDemo” should first
 *         fetch/sysout all the customers, prompt the user to pick a customer,
 *         then sysout all the orders from that customer.
 * 
 */
public class FetchDemo {
	public static void run(Scanner scanner) {

		SessionFactory factory = HibernateUtil.getSessionFactory();
		Session session = factory.openSession();
		session.beginTransaction();
//		Scanner scanner = new Scanner(System.in);

		/**
		 * Query customer table for all customerIDs, store them in a list, then iterate
		 * through each in a sysout.
		 */
		System.out.println("Here is a list of all customers:");
		Query<Customer> query = session.createQuery("FROM Customer", Customer.class);
		List<Customer> customers = query.getResultList();
		System.out.println("\n--- All Customers ---");
		for (int i = 0; i < customers.size(); i++) {
			System.out.println((i + 1) + ". " + customers.get(i));
		}

		System.out.print("Please select a customer by entering their list number (1-" + customers.size() + "): ");
		int customerID = scanner.nextInt();

		
		/**
		 * Checks if customerID entered by the user is invalid by being below the first
		 * ID/a negative ID entered, or larger than the highest customerID in the list.
		 */
		if (customerID < 1 || customerID > customers.size()) {
			System.out.println("Invalid selection.");
			session.getTransaction().rollback();
			scanner.close();
			HibernateUtil.shutdown();
			return;
		} else {
			Customer selectedCustomer = customers.get(customerID - 1);
			System.out.println("Found customer: " + selectedCustomer);


			System.out.println("These are the all of the orders from " + selectedCustomer + ":");
			List<PizzaOrder> orders = selectedCustomer.getOrders();
			
			if(orders.isEmpty()) {
				System.out.println("There are no orders from this customer.");
			}else {
				for (int i = 0; i < orders.size(); i++) {
					PizzaOrder order = orders.get(i);
					System.out.println("Order #" + order.getId());
					
					for (Pizza pizza : order.getPizzas()) {
						System.out.println(" - " + pizza);
					}
				}
				
				
			}
			
		}
		
		session.getTransaction().commit();
//		scanner.close();
//		HibernateUtil.shutdown();
	}
}
