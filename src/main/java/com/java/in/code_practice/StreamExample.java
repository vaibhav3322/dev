package com.java.in.code_practice;

import java.util.Arrays;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StreamExample
{

    public static void main(String[] args)
    {

        List<Employee> list = Arrays.asList(
                new Employee(1, "Vaibhav", 1000),
                new Employee(2, "Shweta", 5000),
                new Employee(3, "Shreesha", 7000)
        );

        //Calculate overall Matrices by salary

        IntSummaryStatistics matrics =

                list.stream().mapToInt(Employee::getSalary).summaryStatistics();


        System.out.println("Employee statistics -> " +matrics);

//        System.out.println("Count of employee -> " +matrics.getCount());
//        System.out.println("Average -> " +matrics.getAverage());
//        System.out.println("Sum -> " +matrics.getSum());
//        System.out.println("Minimun Value -> " +matrics.getMin());
//        System.out.println("Maximum Value -> " +matrics.getMax());

        // get names of employees
        System.out.println("Names of employess -> ");
        List <String> names = list.stream().map(Employee::getEname).collect(Collectors.toList());
        System.out.println(names);

    }
}

class Employee {


    private int eid;
    private String ename;
    private int salary;

    public Employee() {

    }

    public Employee(int eid, String ename, int salary) {
        this.eid = eid;
        this.ename = ename;
        this.salary = salary;
    }

    public int getEid() {
        return eid;
    }

    public void setEid(int eid) {
        this.eid = eid;
    }

    public String getEname() {
        return ename;
    }

    public void setEname(String ename) {
        this.ename = ename;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "eid=" + eid +
                ", ename='" + ename + '\'' +
                ", salary=" + salary +
                '}';
    }
}
