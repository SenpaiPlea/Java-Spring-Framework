package edu.wccnet.machineProblem4_CPS278;

import java.util.Scanner;

import machineProblem4_CPS278.util.HibernateUtil;

/**
 * 
 * @author Sen
 */
public class Launcher 
{
    public static void main( String[] args )
    {
//    	CreateDemo demo = new CreateDemo();
//    	CreateDemo2 demo2 = new CreateDemo2();
//    	FetchDemo fetch = new FetchDemo();
//    	DeleteDemo delete = new DeleteDemo();
//        Boolean status = true;
    	
    	Scanner scanner = new Scanner(System.in);
    	
        System.out.println("Starting Pizza demo system... \n");
    	
    	System.out.println("Running CreateDemo");
    	CreateDemo.run();
    	System.out.println("CreateDemo complete. \n");
    	
    	
    	System.out.println("Running CreateDemo2");
        CreateDemo2.run(scanner);
        System.out.println("CreateDemo2 complete. \n");
        
        
        System.out.println("Running FetchDemo");
        FetchDemo.run(scanner);
        System.out.println("FetchDemo complete. \n");
        
        
        System.out.println("Running DeleteDemo");
        DeleteDemo.run(scanner);
        System.out.println("DeleteDemo complete. \n");
        
        System.out.println("Full system has been run. Thank you.");
        
        scanner.close();
        HibernateUtil.shutdown();
    }
}
