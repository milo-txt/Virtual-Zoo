package com.example.zooexercise;

public abstract class Animal extends Main {
    private String name;
    private int age;
    private String species;

    public static String sound;

    public static String makeSound(){
        return sound;
    }

    public static String info;
    public static String displayInfo(){

       System.out.println("Animal info:" + info);
       return "";
    }

}

