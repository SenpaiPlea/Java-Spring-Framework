package edu.wccnet.sealfleming.machineProblem1_CPS278;

import java.util.Scanner;

/**
 * The system needs to:
● Prompt the user to enter user information: name, address
● Prompt the user to enter the number of pizza/s
● Prompt the user to enter the info for each pizza:
● Size
● Number of toppings
● Each topping
● Display order confirmation
 *
 *
 *
 */
	/*
	 * Order Confirmation: Customer [name=Jing, address=Address [street1=1234
	 * Street, zip=48105, city=Ann Arbor, state=MI]] 2 pizza/s: L Mushroom Tomato
	 * Spinach S Artichoke
	 */

public class App 
{
    public static void main( String[] args )
    {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter customer name: ");
        String name = scanner.nextLine();
        Address address = new Address();
        
        Customer customer = new Customer(name, address);
        
        System.out.print("Enter street address: ");
        address.set_streetAddress(scanner.nextLine());

        System.out.print("Enter city: ");
        address.set_city(scanner.nextLine());

        System.out.print("Enter state: ");
        address.set_state(scanner.nextLine());

        System.out.print("Enter zip: ");
        address.set_zip(scanner.nextLine());
        


        // Number of pizzas
        System.out.print("how many pizzas do you want to order?\n");
        int pizzaCount = Integer.parseInt(scanner.nextLine());

        Pizza[] pizzas = new Pizza[pizzaCount];

        // Pizza loop
        for (int i = 0; i < pizzaCount; i++) {
            System.out.println("info for pizza-" + (i + 1));

            Pizza pizza = new Pizza();

            System.out.print("please enter the size:\n");
            pizza.setSize(scanner.nextLine());

            System.out.print("please enter the number of toppings\n");
            int toppingCount = Integer.parseInt(scanner.nextLine());
            pizza.setNumberOfToppings(toppingCount);

            System.out.println("choices are:");
            for (String t : Pizza.AVAILABLE_TOPPINGS) {
                System.out.println(t);
            }

            String[] chosenToppings = new String[toppingCount];
            for (int j = 0; j < toppingCount; j++) {
                System.out.print("choose topping-" + (j + 1) + ":\n");
                chosenToppings[j] = scanner.nextLine();
            }

            pizza.setToppings(chosenToppings);
            pizzas[i] = pizza;
        }

        // Confirmation output
        Order order = new Order(customer, pizzas);
        System.out.println(order);

        
        
        scanner.close();
    }
}
