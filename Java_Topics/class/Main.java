class car {
    String brand;
    int speed;
    void displayDetails(){
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed + " km/h");

    }
}
public class Main {
    public static void main(String[]args){
        car myCar = new car();
        myCar.brand = "Tata";
        myCar.speed = 120 ;
        myCar.displayDetails();
    }
}