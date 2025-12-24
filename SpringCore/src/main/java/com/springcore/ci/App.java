package com.springcore.ci;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
    public static void main(String[] args){

        ApplicationContext context = new ClassPathXmlApplicationContext("ciconfig.xml");
        ConstructorInjecting ci =(ConstructorInjecting) context.getBean("constructorInjecting");
        System.out.println(ci);

        Adition add =(Adition) context.getBean("add");
        add.doSum();


    }
}
