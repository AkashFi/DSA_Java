public class AbstractionClass {
    public static void main(String[] args) {
        Horse h = new Horse();
        h.eat();
        h.walks();

        Chicken c = new Chicken();
        c.eat();
        c.walks();
    }
}
abstract class Animal{
    void eat(){
        System.out.println("animal eat");
    }
    abstract void walks();
}
class Horse extends Animal{
    void walks(){
        System.out.println("walks on 4 legs");
    }
}
class Chicken extends Animal{
    void walks(){
        System.out.println("walks on 2 legs");
    }
}
