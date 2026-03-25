package com.kodestree;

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
        ApplicationContext context = new ClassPathXmlApplicationContext("spring.xml");
        Developer developer = (Developer) context.getBean("dev");
        developer.build();

        //traditional way
//        Developer developer3 = new Developer(null);
//        developer3.build();
    }
}
