public class  HybridaInheritance {
    public static void main(String[] args) {
        Fish tuna = new Fish();
        tuna.eat();
        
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
class Fish extends Animal{
    void swim(){
        System.out.println("swim");
    }
}
class Tuna extends Fish{
    void disp(){
        System.out.println("tuna");
    }
}
class Shark extends Fish{
    void shark(){
        System.out.println("shark");
    }
}