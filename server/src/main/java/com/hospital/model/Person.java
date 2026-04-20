package com.hospital.model;

public abstract class Person {
    private long id;
    protected String firstName;
    protected String lastName;

    public Person(long id, String firstName, String lastName) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
    }
}
