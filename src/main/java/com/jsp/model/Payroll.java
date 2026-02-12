package com.jsp.model;

import org.springframework.stereotype.Component;

@Component
public class Payroll {

    private int empId = 101;
    private String name = "Muskan";
    private double basicSalary = 30000;

    public int getEmpId() {
        return empId;
    }

    public String getName() {
        return name;
    }

    public double getBasicSalary() {
        return basicSalary;
    }

    // business logic bhi isi class me (simple style)
    public double getHRA() {
        return basicSalary * 0.20;
    }

    public double getDA() {
        return basicSalary * 0.10;
    }

    public double getGrossSalary() {
        return basicSalary + getHRA() + getDA();
    }
}
