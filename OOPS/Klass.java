package OOPS;

public class Klass {
   public static void main(String[] args) {
    
    Car car1 = new Car();
    car1.color = "Black";
    car1.Model = "Safari";
    car1.brand = "Tata";
    car1.speed = 40;
    car1.year = 2024;
    
    car1.accelerate(1);
    System.out.println(car1.speed);
   }

}
class Car{
String color;
String Model;
 String  brand;
int speed;
 int year;
void accelerate(int increment){
   speed += increment;
}

void brake(int decrement){
    speed -= decrement;
 }
}
// Getters and Setters => through methods

