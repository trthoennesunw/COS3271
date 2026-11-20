import java.util.Scanner;

public class ExampleBicycleHandler {


    static Scanner userinput = new Scanner(System.in);

    public static void main(String[] args) {


        int count = 0;
        System.out.println("How many bikes do you want to add? (1-6): ");
        count = userinput.nextInt();


        System.out.println("Cycling Workout:");
        System.out.println("----------------------");

        System.out.print("Enter rider's name: ");

        String owner = userinput.nextLine();

        System.out.print("Enter bicycle brand (Schwinn, Trek): ");

        String type = userinput.nextLine();

        System.out.print("Enter starting gear (1-21): ");

        int gear = userinput.nextInt();

        System.out.print("Enter starting cadence (RPM): ");

        int cadence = userinput.nextInt();

        System.out.print("Enter starting speed (MPH): ");

        int speed = userinput.nextInt();

        Bicycle myBike = new Bicycle(cadence,speed, gear, type, owner);

       System.out.println("How much riding are you going to do? (In Minutes)");
       int minutes = userinput.nextInt();

       double hour = minutes / 60.0;
       double miles = myBike.speed * hour;
       double caloriesPerHouse;
       if (myBike.speed < 12) {
           caloriesPerHouse = 300;

       } else if (myBike.speed <= 16) {
           caloriesPerHouse = 500;

       } else {
           caloriesPerHouse = 700;
       }
       double totalCalories = caloriesPerHouse * hour;

        System.out.println("\n--- Workout Summary for " + myBike.owner + " ---");
        System.out.printf("Duration: %d minutes at %d MPH%n", minutes, myBike.speed);
        System.out.printf("Estimated Distance: %.2f miles%n", miles);
        System.out.printf("Estimated Burn: %.0f kcal%n", totalCalories);
        System.out.println("--------------------------------------------------------");
    }
}
