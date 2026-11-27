package Absatrction_Design;

abstract class Bird {
    abstract void fly();
    abstract void eat();
    abstract void drink();
}
class Sparrow extends Bird{
    @Override
    void fly() {
        System.out.println("Sparrow is flying ");
    }
//        void eat(){
//            System.out.println("Sparrow is eating ");
    @Override
    void eat() {
            System.out.println("Sparrow is eating");
        }

    @Override
    void drink() {

    }

}
    class Crow extends Bird{
    void fly(){
        System.out.println("Crow is Flying!");
    }
    void eat (){
        System.out.println("Crow is Eating!");
    }

        @Override
        void drink() {

        }
    }
    class Pigeon extends Bird{

        @Override
        void fly() {

        }

        void eat(){
        System.out.println("Pigeon is Eating grains!");
    }
    void drink(){
        System.out.println("Pigeon is Drinking Water!");
    }
    }

public class Main {
    static void main(String[] args) {
        Bird v = new Sparrow();
        v.eat();
        v.fly();

        v = new Crow();
        v.eat();
        v.fly();

        v = new Pigeon();
        v.eat();
        v.drink();

    }
}

