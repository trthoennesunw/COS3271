import java.util.Scanner;

public class CreateStudent {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("What is the first name: ");
        String firstName = scanner.nextLine();
        System.out.println("What is the last name: ");
        String lastName = scanner.nextLine();
        System.out.println("What is the age: ");
        int age = Integer.parseInt(scanner.nextLine());
        System.out.println("What is the major: ");
        String major = scanner.nextLine();
        System.out.println("What is the class rank (freshman, sophomore, junior, senior): ");
        String classRank = scanner.nextLine();
        System.out.println("What is the email: ");
        String email = scanner.nextLine();

        StudentAPP student = new StudentAPP(firstName, lastName, age, major, classRank, email);

        boolean running = true;
        while (running) {
            System.out.println("--- Menu ---");
            System.out.println("1. Get attributes");
            System.out.println("2. Set major");
            System.out.println("3. Set class rank");
            System.out.println("4. Set email");
            System.out.println("5. Greeting");
            System.out.println("6. Go to class");
            System.out.println("7. Eat something");
            System.out.println("8. Nap");
            System.out.println("9. Pray");
            System.out.println("0. Quit");
            System.out.print("Choose: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    System.out.println("Name: " + student.getFirstName() + " " + student.getLastName());
                    System.out.println("Age: " + student.getAge());
                    System.out.println("Major: " + student.getMajor());
                    System.out.println("Class rank: " + student.getClassRank());
                    System.out.println("Email: " + student.getEmail());
                    break;
                case "2":
                    System.out.print("New major: ");
                    student.setMajor(scanner.nextLine());
                    break;
                case "3":
                    System.out.print("New class rank: ");
                    student.setClassRank(scanner.nextLine());
                    break;
                case "4":
                    System.out.print("New email: ");
                    student.setEmail(scanner.nextLine());
                    break;
                case "5":
                    student.greeting();
                    break;
                case "6":
                    System.out.print("Which class? ");
                    student.goToClass(scanner.nextLine());
                    break;
                case "7":
                    break;
                case "8":
                    student.nap();
                    break;
                case "9":
                    student.prayer();
                    break;
                case "0":
                    running = false;
                    System.out.println("You have exited the menu.");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
        scanner.close();

    }
}
