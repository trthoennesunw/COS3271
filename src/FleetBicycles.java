import java.util.Scanner;

public class FleetBicycles {

        static Scanner userinput = new Scanner(System.in);

        public static void main(String[] args) {
            int count = 0;
            while (count < 1 || count > 6) {
                System.out.print("How many bikes do you want to add? (1-6): ");
                count = userinput.nextInt();
                userinput.nextLine();
            }

            Bicycle[] bicycles = new Bicycle[count];

            for (int i = 0; i < bicycles.length; i++) {
                System.out.println("\nBike #" + (i + 1) + " Setup:");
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
                userinput.nextLine();

                bicycles[i] = new Bicycle(cadence, speed, gear, type, owner);
            }

            System.out.print("\nHow much riding are you going to do? (In Minutes): ");
            int minutes = userinput.nextInt();
            double hour = minutes / 60.0;

            System.out.println("\n=== Workout Summary & Info for Your " + bicycles.length + " Bike(s) ===");

            for (int i = 0; i < bicycles.length; i++) {
                Bicycle currentBike = bicycles[i];
                double miles = currentBike.speed * hour;
                double caloriesPerHour;

                if (currentBike.speed < 12) {
                    caloriesPerHour = 300;
                } else if (currentBike.speed <= 16) {
                    caloriesPerHour = 500;
                } else {
                    caloriesPerHour = 700;
                }

                double totalCalories = caloriesPerHour * hour;

                System.out.println("\n[Bike #" + (i + 1) + "]");
                System.out.println(currentBike.getInfo());
                System.out.printf("Workout Duration: %d minutes at %d MPH%n", minutes, currentBike.speed);
                System.out.printf("Estimated Distance: %.2f miles%n", miles);
                System.out.printf("Estimated Burn: %.0f kcal%n", totalCalories);
                System.out.println("--------------------------------------------------------");
            }

            userinput.close();
        }
    }
