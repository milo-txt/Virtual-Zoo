package com.example.zooexercise;

public class Parrot extends Animal implements Feedable {

    public Parrot(String name, int age, double wing) {
        super();

        Animal.sound = "Squawk";
        Animal.info = "Name: " + name + " Age: " + age + " Wingspan: " + wing;




    }

    @Override
    public void feed() {

    }
}
