package com.example.employeems;

public class PartTimeEmployee extends Employee {

    public PartTimeEmployee(int id, String name, double salary) {
        super(id, name, salary);
    }

    @Override
    public double calculateBonus() {
        return getSalary() * 0.10;
    }
}
