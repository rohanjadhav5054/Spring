package org.rohan;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext context = new ClassPathXmlApplicationContext("spring.xml");//in this line we creted the container congiguration is managed in the spring.xml
        System.out.println( "Hello World!" );
        Alien obj = (Alien) context.getBean("alien");//now spring will manage the objects
        obj.code();
    }
}
