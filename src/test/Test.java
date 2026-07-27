package test;

public class Test {
    public static void main(String[] args){
        Car car = new Car();
        car.color = "Blue";
        car.speed = 70;
        car.brand = "Tata";
        car.year = 2020;
        car.model="Safari";

        car.accelerate(1) ;
        System.out.println(car.speed);






    }
}
