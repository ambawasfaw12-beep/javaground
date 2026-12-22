// // ther is three importance use of super in java
// // the first and the main use is for constractor
// // the second calling parent method like this super.method()
// // the third one is accesing a parent filed super.name

// // we can use this and supe in on constractor but not the function type this() and super() get me this() this is for calling constracto in the same cllas and this is for declaring globa variable

// class Pet {
//     String name;
//     int age;

//     Pet() {
//         name = "Unknown";
//     }

//     Pet(String name) {
//         this.name = name;
//     }

//     Pet(String name, int age) {
//         this(name);
//         this.age = age;
//     }

//     void makeSound() {
//         System.out.println("pet makes a sound");
//     }

//     void displayInfo() {
//         System.out.println(name);
//         System.out.println(age);
//     }
// }

// class Dog extends Pet {

//     String name = "Bobby";

//     Dog() {
//     }// in this casse we using the parent no-arg constractor

//     Dog(String name) {
//         super(name);
//         this.name = name;
//     }// in this one we using one arg constractor

//     Dog(String name, int age) {
//         super(name, age);
//     }// and in this case we suing the two arg constracor

//     @Override
//     void makeSound() {
//         System.out.println("Dog barks");
//         super.makeSound();// This explicitly calls the parent implementation, even when the child
//                           // overrides that method
//         // and if we did call makesund() this will create infine recurison
//     }

//     @Override
//     void displayInfo() {
//         System.out.println("Dog Information:");
//         super.displayInfo();
//         System.out.println("this is dog");
//     }

//     void showName() {
//         System.out.println(this.name);
//         System.out.println(super.name);
//     }
// }

// class Cat extends Pet {

//     Cat() {
//     }// in this casse we using the parent no-arg constractor

//     Cat(String name) {
//         super(name);
//     }// in this one we using one arg constractor

//     Cat(String name, int age) {
//         super(name, age);
//     }// and in this case we suing the two arg constracor

//     @Override
//     void makeSound() {
//         System.out.println("Cat meows");
//         super.makeSound();// This explicitly calls the parent implementation, even when the child
//                           // overrides that method
//     }

// }

// public class Animal {
//     public static void main(String[] args) {

//         // Dog dog2 = new Dog("bobby", 3);
//         // dog2.displayInfo();

//         // Dog dog = new Dog();
//         // Cat cat = new Cat();
//         // dog.makeSound();
//         // cat.makeSound();
//         // dog.showName();

//         // Dog dog3 = new Dog("spricle");
//         // dog3.showName();

//         // there is new thing to learn that called runtime polymorphism
//         // what is this it let us to create object from the parent type and with the
//         // child type object example

//         Pet myPet = new Dog();
//         Pet myPet2 = new Cat();
//         // Reference type: Pet
//         // Actual object type: Dog

//         // Java executes Dog's version of makeSound(), not Pet's.
//         // Why? Because Java determines which overridden method to execute using the
//         // actual object's type at runtime. That's runtime polymorphism.
//         myPet.makeSound();
//         myPet2.makeSound();
//     }
// }


class Animal {
    String name;

    Animal(){
        
    }

    Animal(String name) {
        this.name = name;
    }
}

class Dog extends Animal {
    String breed;

    // 1. No-argument constructor chains to the 2-argument constructor
    Dog() {
        this("Unknown", "Mixed");
    }

    // 2. One-argument constructor also chains to the 2-argument constructor
    Dog(String name) {
        this(name, "Mixed");
    }

    // 3. Main constructor chains up to Animal's constructor
    Dog(String name, String breed) {
        super(name);
        this.breed = breed;
    }

    public static void main(String[] args) {
        Dog dog = new Dog();
        Dog dog2 = new  Dog("papy");
        Dog dog3 = new Dog("scuby", "mixed");
    }
}
