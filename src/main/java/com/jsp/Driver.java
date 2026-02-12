package com.jsp;

import com.jsp.config.Config;
import com.jsp.model.Payroll;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {
    public static void main(String[] args) {

        ConfigurableApplicationContext context =
                new AnnotationConfigApplicationContext(Config.class);

        Payroll p = context.getBean(Payroll.class);

        System.out.println("Employee ID: " + p.getEmpId());
        System.out.println("Name: " + p.getName());
        System.out.println("Basic Salary: " + p.getBasicSalary());
        System.out.println("HRA: " + p.getHRA());
        System.out.println("DA: " + p.getDA());
        System.out.println("Gross Salary: " + p.getGrossSalary());

        context.close();
    }
}
