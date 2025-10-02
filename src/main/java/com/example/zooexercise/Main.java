package com.example.zooexercise;


import java.util.ArrayList;
import java.util.Scanner;

    public class Main {

        private static final ArrayList<Animal> animals = new ArrayList<>();
        private static Scanner sc = new Scanner(System.in);

        public static void main(String[] args) {
            int choice;
            do {
                System.out.println("\n--- Virtual Zoo Menu ---");
                System.out.println("1. Add Animal");
                System.out.println("2. Display All Animals");
                System.out.println("3. Make All Animals Sound");
                System.out.println("4. Feed All Feedable Animals");
                System.out.println("5. Exit");
                System.out.print("Enter choice: ");
                choice = sc.nextInt();
                sc.nextLine(); // consume newline

                switch (choice) {
                    case 1: addAnimal();
                    break;
                    case 2: displayAnimals();
                    break;
                    case 3: makeAllSounds();
                    break;
                    case 4: feedAll();
                    break;
                    case 5:System.out.println("Goodbye from the zoo!");
                    break;
                    default: System.out.println("Invalid choice!");
                    break;
                }
            } while (choice != 5);
        }

        private static void addAnimal() {

            Animal a = null;
            String name = ""; int age = 0;
            System.out.println("Choose type: 1.Lion  2.Elephant  3.Parrot");
            int type = sc.nextInt();
            sc.nextLine();

            switch (type) {
                case 1: {
                    scanNameAge();
                    System.out.print("Enter mane size: ");
                    double mane = sc.nextDouble();
                    a = new Lion(name, age, mane);
                }
                break;
                case 2: {
                    scanNameAge();
                    System.out.print("Enter trunk length: ");
                    double trunk = sc.nextDouble();
                    a = new Elephant(name, age, trunk);
                }
                break;
                case 3: {
                    scanNameAge();
                    System.out.print("Enter wing span: ");
                    double wing = sc.nextDouble();
                    a = new Parrot(name, age, wing) {
                        @Override
                        public void feed() {

                        }
                    };
                }
                break;
                default: System.out.println("Invalid animal type!");
                break;
            }
            animals.add(a);
        }

        private static void makeAllSounds() {
            for(Animal a: animals){
                Animal.makeSound();
            }


        }

        private static void displayAnimals() {
            for(Animal a: animals){
                Animal.displayInfo();
            }

        }

        private static void feedAll() {
            for(Animal a : animals) {
                if(a instanceof Feedable f) {
                    f.feed();
                }
            }
        }

        private static void scanNameAge() {
            System.out.print("Enter name: ");
            String name = sc.nextLine();
            System.out.print("Enter age: ");
            int age = sc.nextInt();
        }
    }

