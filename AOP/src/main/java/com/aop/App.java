package com.aop;


import com.aop.services.PaymentService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App
{
    public static void main( String[] args )
    {

        System.out.println( "Hello World!" );

        ApplicationContext context = new ClassPathXmlApplicationContext("config.xml");

        PaymentService paymentobject = context.getBean("payment" , PaymentService.class);
        paymentobject.makePayment();
    }
}
