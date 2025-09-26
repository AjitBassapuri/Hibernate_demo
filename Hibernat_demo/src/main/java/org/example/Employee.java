package org.example;


import jakarta.persistence.*;

@Entity
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column
    private String firstName;
    @Column
    private String lastName;

    public Employee(String firstName,String lastName)
    {
        this.firstName=firstName;
        this.lastName=lastName;
    }

    public Employee() {

    }

    public int getId()
    {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }
    public String getLastName() {
        return lastName;
    }
    @Override
    public String toString()
    {
        return "Name="+firstName+" "+lastName;
    }
}
