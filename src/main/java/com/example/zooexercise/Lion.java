package com.example.zooexercise;

public class Lion extends Animal {
    public Lion(String name, int age, double mane) {
        super();

        Animal.sound = "ROAR";
        Animal.info = "Name: " + name + " Age: " + age + " Mane length: " + mane;
    }
}
