package models;

import interfaces.payable;

public class Person implements payable, Comparable<Person> {
    private static int id_counter = 1;
    private final int id;
    private String name;
    private String surname;

    public Person() {
        this.id = id_counter++;

    }

    public Person(String name, String surname) {
        this();
        this.name = name;
        this.surname = surname;
    }

    // Getters and Setters
    public int getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }

    public String getPosition() {
        return "Student";
    }

    @Override
    public String toString() {
        return id + ". " + name + " " + surname;
    }

    @Override
    public double getPaymentAmount() {
        return 0.0;
    }

    @Override
    public int compareTo(Person other) {
        return Double.compare(this.getPaymentAmount(), other.getPaymentAmount());
    }
}