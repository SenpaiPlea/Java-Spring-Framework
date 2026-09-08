package edu.wccnet.DI_XML_Demo;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");
        College college = (College)context.getBean("WCC");
        
        System.out.println(college);
        college.printCollegeService();
        
        FinAid finAid = (FinAid)context.getBean("finAid");
        finAid.displayFinAid();
        
        ((ClassPathXmlApplicationContext)context).close();
    }
}
