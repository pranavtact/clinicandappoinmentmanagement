package com.airtribe.meditrack.entity;

/**
 * Abstract Person class - demonstrates inheritance hierarchy
 * Base class for Doctor and Patient
 */
public abstract class Person extends MedicalEntity {
    
    // Private fields - demonstrates encapsulation
    private String name;
    private int age;
    private String phone;
    private String email;
    
    /**
     * Constructor with all parameters
     * Demonstrates constructor chaining with super()
     */
    public Person(String id, String name, int age, String phone, String email) {
        super(id); // Call to superclass constructor
        this.name = name;
        this.age = age;
        this.phone = phone;
        this.email = email;
    }
    
    /**
     * Constructor with minimal parameters
     * Demonstrates constructor overloading
     */
    public Person(String id, String name, int age) {
        this(id, name, age, "", ""); // Constructor chaining using this()
    }
    
    // Getters and Setters - demonstrates encapsulation
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public int getAge() {
        return age;
    }
    
    public void setAge(int age) {
        this.age = age;
    }
    
    public String getPhone() {
        return phone;
    }
    
    public void setPhone(String phone) {
        this.phone = phone;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    @Override
    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Phone: " + phone);
        System.out.println("Email: " + email);
    }
    
    @Override
    public String toString() {
        return getEntityType() + " [ID=" + id + ", Name=" + name + "]";
    }
}
