package com.example.zooexercise;

public class Elephant extends Animal implements Feedable {
    public Elephant(String name, int age, double trunk) {
        super();

        Animal.sound = "stomp stomp";
        Animal.info = "Name: " + name + " Age: " + age + " Trunk length: " + trunk;

    }

    @Override
    public void feed() {

    }
}
