package com.java.in.rsystems;

import org.springframework.boot.autoconfigure.mail.MailProperties;

import java.util.*;
import java.util.stream.Collectors;

public class Main_Test {

    public static void main(String[] args) {

        List<Employee> emp = Arrays.asList(

                new Employee(1,"Vaibhav","Shelke"),
                new Employee(2,"Rakesh","Jain"),
                new Employee(3,"Imran","Shaikh")
        );

        // employee with only IDS

        List<Integer> list = emp
                .stream()
                .filter(id -> id.getId() % 2 ==0 )
                .map(Employee::getId)
                .collect(Collectors.toList());

        System.out.println("Employees with only IDS -> " +list);
    }

}

 class Employee
 {
     private int id;
     private String empFirstName;
     private String empLastName;
     public Employee()
     {

     }

     public Employee(int id, String empFirstName, String empLastName) {
         this.id = id;
         this.empFirstName = empFirstName;
         this.empLastName = empLastName;
     }

     public int getId() {
         return id;
     }

     public void setId(int id) {
         this.id = id;
     }

     public String getEmpFirstName() {
         return empFirstName;
     }

     public void setEmpFirstName(String empFirstName) {
         this.empFirstName = empFirstName;
     }

     public String getEmpLastName() {
         return empLastName;
     }

     public void setEmpLastName(String empLastName) {
         this.empLastName = empLastName;
     }

     @Override
     public String toString() {
         return "Employee{" +
                 "id=" + id +
                 ", empFirstName='" + empFirstName + '\'' +
                 ", empLastName='" + empLastName + '\'' +
                 '}';
     }
 }
