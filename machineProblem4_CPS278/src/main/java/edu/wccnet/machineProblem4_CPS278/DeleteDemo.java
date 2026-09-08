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
 *create a java file called “DeleteDemo”. “DeleteDemo” should first fetch/sysout all the
orders, prompt the user to pick an order, then delete that order from the database.
Customer table should not be impacted by this action.

 */
public class DeleteDemo {
	
	public static void run(Scanner scanner) {
	SessionFactory factory = HibernateUtil.getSessionFactory();
	Session session = factory.openSession();
	session.beginTransaction();
//	Scanner scanner = new Scanner(System.in);
	
	
	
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
	}
	
	
		Customer selectedCustomer = customers.get(customerID - 1);
		System.out.println("Found customer: " + selectedCustomer);

		
		/**
		 * Query for only displaying the orders matching the customerID that the user inputs.
		 */
		Query<PizzaOrder> orderQuery = session.createQuery("FROM PizzaOrder WHERE customer.id = :customerID", PizzaOrder.class);
		orderQuery.setParameter("customerID", selectedCustomer.getId());
		List<PizzaOrder> userOrders = orderQuery.getResultList();
		
		if(userOrders.isEmpty()) {
			System.out.println("There are no orders from this customer.");
		}
		
		System.out.println("These are the all of the orders from " + selectedCustomer + ":");
		List<PizzaOrder> orders = selectedCustomer.getOrders();
		

			for (int i = 0; i < orders.size(); i++) {
				PizzaOrder order = orders.get(i);
				System.out.println((i + 1) + ". Order #" + order.getId());
				
				for (Pizza pizza : order.getPizzas()) {
					System.out.println(" - " + pizza);
				}
			}

			
			System.out.print("Please enter the number for the order you are wanting to remove: ");
			int orderChoice = scanner.nextInt();
			
			if (orderChoice < 1 || orderChoice > userOrders.size()) {
			    System.out.println("Invalid selection.");
			    session.getTransaction().rollback();
			    scanner.close();
			    HibernateUtil.shutdown();
			    return;
			}
			
			PizzaOrder selectedOrder = userOrders.get(orderChoice - 1);
			System.out.println("Removing the selected order.");
			selectedCustomer.getOrders().remove(selectedOrder);
			session.delete(selectedOrder);
			
			session.getTransaction().commit();
			System.out.println("Order deleted successfully!");
			System.out.println("Note: Customer record has not been affected.");
//			scanner.close();
			HibernateUtil.shutdown();
			
		}
	

}

