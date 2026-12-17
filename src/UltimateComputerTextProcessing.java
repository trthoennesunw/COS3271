import java.util.Scanner;

public class UltimateComputerTextProcessing {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        boolean run = true;

        while (run) {
            System.out.println("Which one do you want to run? (1-9) Exit (0): ");
            System.out.println();
            System.out.println("1. Display APP");
            System.out.println("2. Text Art APP");
            System.out.println("3. Encouragement APP");
            System.out.println("4. Oppish APP");
            System.out.println("5. Calculator APP");
            System.out.println("6. Binary Calculator APP");
            System.out.println("7. Dice APP");
            System.out.println("8. Fibonacci APP");
            System.out.println("9. Double Factorial APP");
            System.out.println("0. Exit");


            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                choice = -1;
            }

            System.out.println();
            switch (choice) {
                case 0:
                    run = false;
                    break;
                case 1:
                    displayAPP();
                    break;
                case 2:
                    textArt();
                    break;
                case 3:
                    encouragementAPP(scanner);
                    break;
                case 4:
                    oppishAPP(scanner);
                    break;
                case 5:
                    calculatorAPP(scanner);
                    break;
                case 6:
                    binaryCalculatorAPP(scanner);
                    break;
                case 7:
                    diceAPP(scanner);
                    break;
                case 8:
                    fibonacciSquares(scanner);
                    break;
                case 9:
                    doubleFactorialAPP(scanner);
                    break;
                default:
                    System.out.println("Invalid selection. Please enter a number from 0 to 9.");
                    break;
            }
            System.out.println();
        }
        scanner.close();
    }

    public static void displayAPP() {
        System.out.println("*****************************");
        System.out.println("*  Welcome to my Ultimate   *");
        System.out.println("*         Computer!         *");
        System.out.println("*****************************");
    }


    public static void textArt() {
        String s = """
        ┼┼┼┼┼┼┼┼┼┼┼┼████████████████
        ┼┼┼┼┼┼┼┼┼┼┼┼██▒██▒███▒██▒███
        ┼┼┼┼┼┼┼┼┼┼┼███████▒█▒████████
        ┼┼┼┼┼┼┼┼┼┼┼████████▒█████▒█▒█
        ┼┼┼┼┼┼┼┼┼┼████████▒█▒█████▒███
        ┼┼┼┼┼┼┼┼┼┼████▒██▒███▒███▒█▒██
        ┼┼┼┼┼┼┼┼┼████▒▒▒███████████████
        ┼┼┼┼┼┼┼┼┼████▒▒▒████████████▒██
        ┼┼┼┼┼┼┼┼████▒▒▒▒▒███▒█▒█████████
        ┼┼┼┼┼┼┼┼████▒▒▒▒▒████▒███▒██▒███
        ┼┼┼┼┼┼┼┼████▒▒▒▒▒▒▒██▒█▒███▒█▒████
        ┼┼┼┼┼┼┼┼████▒▒▒▒▒▒▒█████████▒█████
        ┼┼┼┼┼┼████▒▒▒▒▒▒▒▒▒███████▒█▒█████
        ┼┼┼┼┼┼████▒▒▒▒▒▒▒▒▒███▒██▒███▒████
        ┼┼┼┼┼████▒▒▒▒▒▒▒▒▒▒▒███████████████
        ┼┼┼┼┼████▒▒▒▒▒▒▒▒▒▒▒███████▒███▒███
        ┼┼┼┼████▒▒▒███████▒▒▒███████████████
        ┼┼┼┼████▒▒▒█░░█░░█▒▒▒████▒███▒██████
        ┼┼┼┼████▒▒▒▒█░░█░░█▒▒▒▒████▒█▒███▒█▒██
        ┼┼┼┼████▒▒▒▒███████▒▒▒▒█████▒█████▒███
        ┼┼████▒▒▒▒▒█░░█░░█▒▒▒▒▒███▒█▒███▒█▒███
        ┼┼████▒▒▒▒▒█░░█░░█▒▒▒▒▒██▒███▒████████
        ┼████▒▒▒▒▒▒███████▒▒▒▒▒▒████████████▒██
        ┼████▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒███▒███████████
        █████▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒███████████████
        █████▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒███████████████
        ┼┼┼┼█▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒██▒█▒█▒█▒█▒█▒█
        ┼┼┼┼█▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒██████████████
        ┼┼┼┼█▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒██████████████
        ┼┼┼┼█▒▒▒█░█░█░█░█░█░█▒▒▒████▒▒▒▒▒▒▒███
        ┼┼┼┼█▒▒▒█████████████▒▒▒████▒░░▒░░▒███
        ┼┼┼┼█▒▒▒█░█░░░█░░░█░█▒▒▒████▒░░▒░░▒███
        ┼┼┼┼█▒▒▒███░░░█░░░███▒▒▒████▒░░▒░░▒███
        ┼┼┼┼█▒▒▒█░█░░░█░░░█░█▒▒▒████▒░░▒░░▒███
        ┼┼┼┼█▒▒▒█████████████▒▒▒████▒▒▒▒▒▒▒███
        ┼┼┼┼█▒▒▒█░█░░░█░░░█░█▒▒▒████▒░░▒░░▒███
        ┼┼┼┼█▒▒▒███░░░█░░░███▒▒▒████▒░░▒░░▒███
        ┼┼┼┼█▒▒▒█░█░░░█░░░█░█▒▒▒████▒░░▒░░▒███
        ┼┼┼┼█▒▒▒█████████████▒▒▒████▒░░▒░░▒███
        ┼┼┼┼█▒▒▒█░█░░░█░░░█░█▒▒▒████▒▒▒▒▒▒▒███
        ┼┼┼┼█▒▒▒███░░░█░░░███▒▒▒██████████████
        ┼┼┼┼█▒▒▒█░█░░░█░░░█░█▒▒▒██████████████
        ┼┼┼┼█▒▒▒█████████████▒▒▒██████████████
        ┼┼┼┼█▒▒▒█░█████████░█▒▒▒██████████████
        ┼┼┼┼█▒▒▒█████████████▒▒▒██████████████
        ┼┼┼┼█▒▒▒█░█████████░█▒▒▒██████████████
        ┼┼┼┼█▒▒▒█████████████▒▒▒██████████████
        ┼┼┼┼█▒▒▒█░█████████░█▒▒▒██████████████
        """;
        System.out.println(s);
    }

    public static void encouragementAPP(Scanner scanner) {
        int age;
        String response;
        System.out.println("How old are you?");
        age = scanner.nextInt();
        scanner.nextLine();
        System.out.println("How are you doing today?");
        response = scanner.nextLine().trim();

        if (age >= 18 && response.equalsIgnoreCase("good")) {
            System.out.println("Your an adult and I am glad your day is going good!");

        } else if (age <= 18 && response.equalsIgnoreCase("good") ) {
            System.out.println("Your young, you will have more good days ahead of you.");
        } else if (age <= 18 && response.equalsIgnoreCase("bad")) {
            System.out.println("Sorry to hear, your young, you will have a good day soon.");
        } else if (age >= 18 && response.equalsIgnoreCase("bad")) {
            System.out.println("Adult life is busy! Keep your head high");
        } else {
            System.out.println("Invalid input. Keep on going!");
        }
    }

    public static void oppishAPP(Scanner scanner) {
        System.out.println("Type a sentence:");
        String s = scanner.nextLine();

        String vowels = "aieouyAEIOUY";

        System.out.println("Oppish: ");

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            System.out.print(c);

            //Is letter filters out underscores and checks if it is not a vowel.

            if (Character.isLetter(c) && vowels.indexOf(c) < 0) {

                if (i + 1 < s.length() && vowels.indexOf(s.charAt(i + 1)) >= 0) {
                    System.out.print("opp");
                }
            }
        }
        System.out.println();
    }

    public static void calculatorAPP(Scanner scanner) {
        double x, y;

        System.out.println("Enter the first decimal: ---> (This will not be the base)");
        x = scanner.nextDouble();
        System.out.println("Enter the last decimal: ---> (This will be the base)");
        y = scanner.nextDouble();
        scanner.nextLine();

        System.out.format(x + "+" + y + " = " + "%.3f\n", x + y);
        System.out.format(x + "*" + y + " = " + "%.3f\n", x * y);
        System.out.format(x + "/" + y + " = " + "%.3f\n", x / y);
        System.out.format(x + "^" + y + " = " + "%.3f\n", Math.pow(x,y));
        System.out.format("Log " + y +"(" + x + ")" + " = " + "%.3f\n", Math.log(x)/Math.log(y));
    }


    public static void binaryCalculatorAPP(Scanner scanner) {
        System.out.print ("Enter a Binary (x)-->");
        String strX = scanner.nextLine();
        System.out.print ("Enter a Binary (y)-->");
        String strY = scanner.nextLine();

        int x = Integer.parseInt(strX, 2);
        int y = Integer.parseInt(strY, 2);

        int addition = x + y;
        int sub = x - y;
        int multiply = x * y;

        System.out.println("x + y = " + Integer.toBinaryString(addition));
        System.out.println("x - y = " + Integer.toBinaryString(sub));
        System.out.println("x * y = " + Integer.toBinaryString(multiply));

        if (y != 0) {
            int quot = x / y;
            System.out.println("x / y = " + Integer.toBinaryString(quot));
        } else {
            System.out.println("x / y = Undefined (Division by zero)");
        }
    }

    // 7. Dice APP -- replace with your Week 5 code
    public static void diceAPP(Scanner scanner) {
        int diceOne, diceTwo, sum;
        String end;

        end = "";
        while (!end.equalsIgnoreCase("stop")) {

            System.out.println("Rolling the first dice...");
            diceOne = (int) (6* Math.random()) + 1;
            System.out.println(diceOne);
            System.out.println(" ");
            System.out.println("Rolling the second dice...");
            diceTwo = (int) (6 * Math.random()) + 1;
            System.out.println(diceTwo);
            sum = diceOne + diceTwo;
            System.out.println("You rolled a " + diceOne + " and a " + diceTwo + ". The sum adds up to: " + sum +"\n");

            System.out.println("Do you want to continue playing? Type Stop if you want to end the game.");
            end = scanner.nextLine().trim();

        }
        //While loop ends
        System.out.println("You have ended the game.");
    }

    public static void fibonacciSquares(Scanner scanner) {
        int numbers;


        System.out.println("What number do you want to choose from 1 to 32: ");
        numbers = scanner.nextInt();
        scanner.nextLine();

        int[] fibonacci = new int[numbers];

        for (int i = 0; i < numbers; i++) {
            if (i == 0 || i == 1) {
                fibonacci[i] = 1;
            } else {

                fibonacci[i] = fibonacci[i - 1] + fibonacci[i - 2];
            }

        }
        for (int i = 0; i < numbers; i++) {
            System.out.print(fibonacci[i]);


            if (i < numbers - 1) {
                System.out.print(",");
            }
        }

        System.out.println();
    }


    public static void doubleFactorialAPP(Scanner scanner) {
        int choice;

        System.out.print("Enter a number from 0-20: ");

        while(!scanner.hasNextInt()) {
            System.out.print("Invalid input. Enter a number from 0-20: ");
            scanner.next();
        }
        choice = scanner.nextInt();

        while (choice < 0 || choice > 20) {
            System.out.println("Invalid input. Enter a number from 0-20:");
            choice = scanner.nextInt();
        }
        scanner.nextLine();
        System.out.println(computeDoubleFactorial(choice));

    }

    public static int computeDoubleFactorial(int number) {

        if (number == 1 || number == 0) {
            return 1;
        }
        return number * computeDoubleFactorial(number - 2);

    }
}