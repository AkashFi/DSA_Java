public class  Hierachialinheritance {
    public static void main(String[] args) {
        Fish shark = new Fish();
        shark.color = "red";
        System.out.println(shark.color);
        shark.eat();
    }
}
// Base Class
class Animal{
    String color;

    void eat(){
        System.out.println("eats");
    }
    void breathe(){
        System.out.println("breathes");
    }
}
class Mammal extends Animal{
    void walk(){
        System.out.println("walks");
    }
}
class Fish extends Animal{
    void swim(){
        System.out.println("swim");
    }
}
class Bird extends Animal{
    void fly(){
        System.out.println("fly");
    }
}