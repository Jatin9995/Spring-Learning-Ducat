package com.learning.spring.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import com.learning.spring.entity.Employee;

public class Main {

	public static void main(String[] args) {

		ApplicationContext ioc = new AnnotationConfigApplicationContext("com.learning.spring");
		Employee e1 = ioc.getBean("employee", Employee.class);
		// e1.setName("Kavita"); //agar e1 object k parameter ki value change karni ho
		// to. setname ya address call karke kr sakte hai
		// By default, Spring assigns the bean name same as the class name with the
		// first letter in lowercase.(employee)

		System.out.println(e1);

	}

}
