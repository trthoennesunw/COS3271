import java.util.ArrayList;
import java.util.Scanner;

public class AverageAPP {

    static double averageFromList(ArrayList<Integer> list) {

        if (list.isEmpty()) {

            return 0.0;
        }

        double sum = 0;
        for (int i = 0; i < list.size(); i++) {
            sum += list.get(i);
        }

        return (sum / list.size());
    }


    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String again = "y";

        System.out.println("Enter up to 30 integers.");

        ArrayList<Integer> integers = new ArrayList<>();

        int max = 30;

        while (again.trim().equalsIgnoreCase("y") && integers.size() < max) {


            System.out.println((integers.size() + 1) + ". Add Integer:");

                int integer = scanner.nextInt();

                integers.add(integer);

                scanner.nextLine();


                if (integers.size() < max) {
                    System.out.println("Do you want to add another Integer? (Y/N): ");
                    again = scanner.nextLine();
                } else {
                    System.out.println("Maximum number of integers has been reached: " + "( " + max + ")");
                }
        }
        scanner.close();

        System.out.println("Average");
        System.out.println("------------------------");
        System.out.println(averageFromList(integers));
    }
}
