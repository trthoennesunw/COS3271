import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Scanner;

public class MetalsAPP {

    static double convertFromCelcius (String to, double temp) {
        double answer = temp;
        if (to.charAt(0) == 'f'){

            answer = (9.0/5) * answer + 32;
        }
        if (to.charAt(0) == 'r'){

            answer = (9.0/5) * answer + 492;
        }

        if (to.charAt(0) == 'k') {
            answer = answer + 273;
        }

        return answer;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ArrayList<String> names = new ArrayList<>();
        ArrayList<Double> densities = new ArrayList<>();
        ArrayList<Double> melts = new ArrayList<>();     // Celsius
        ArrayList<Double> boils = new ArrayList<>();     // Celsius
        ArrayList<Double> hardness = new ArrayList<>();

        String quit = "y";

        while (quit.trim().equalsIgnoreCase("y")) {
            System.out.println("What is the metal name: ");
            names.add(scanner.nextLine().trim());

            System.out.println("Density of the item (g/cm^3): ");
            densities.add(scanner.nextDouble());

            System.out.println("Melting point of the item (Celsius): ");
            melts.add(scanner.nextDouble());

            System.out.print("Boiling point (Celsius): ");
            boils.add(scanner.nextDouble());

            System.out.println("Hardness 0 to 10: ");

            double hardnesses = scanner.nextDouble();

            while (hardnesses < 0 || hardnesses > 10) {
                System.out.println("Hardness needs to be between 0 - 10");
                System.out.println("Hardness 0 to 10: ");
                hardnesses = scanner.nextDouble();

            }
            hardness.add(hardnesses);
            scanner.nextLine();

            System.out.println("Do you want to add another metal? (y/n): ");
            quit = scanner.nextLine();
            System.out.println();

        }

        System.out.println("Name "+ "Dens g/cm3 " + "Melt (F) " + "Boil (F) " + "Hardness");
        System.out.println("-------------------------------------------------------------------");

        for (int i = 0; i < names.size(); i++) {
            System.out.println(names.get(i) + " " + densities.get(i) + " " + convertFromCelcius("f",
                            melts.get(i)) + " " +  convertFromCelcius("f", boils.get(i)) + " " + hardness.get(i));
        }

        scanner.close();

    }


}
