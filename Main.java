package Main;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ApplicationManager manager = new ApplicationManager();

        System.out.print("Enter your password to create account: ");
        int password = scanner.nextInt();
        scanner.nextLine();

        String citizenId = java.util.UUID.randomUUID().toString();
        Citizen citizen = new Citizen(citizenId, password);

        manager.addCitizen(citizen);

        System.out.println("Citizen created! Your ID: " + citizen.getId());
        System.out.println("Remember your password: " + citizen.getPassword());

        int choice;
        do {
            System.out.println("\n--- Select a service ---");
            System.out.println("1. Birth Certificate");
            System.out.println("2. Death Certificate");
            System.out.println("3. View All Applications");
            System.out.println("4. Approve an Application");
            System.out.println("5. Reject an Application");
            System.out.println("6. Exit");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    citizen.BirthCertificateService(scanner);
                    ServiceApplication birthApp = new ServiceApplication(
                            "Birth Certificate", 1500, citizen
                    );
                    manager.addApplication(birthApp);
                    break;

                case 2:
                    citizen.DeathCertificateService(scanner);
                    ServiceApplication deathApp = new ServiceApplication(
                            "Death Certificate", 1500, citizen
                    );
                    manager.addApplication(deathApp);
                    break;

                case 3:
                    manager.displayAllApplications();
                    break;

                case 4:
                    System.out.print("Enter Application ID to approve: ");
                    String approveId = scanner.nextLine();
                    manager.approveApplication(approveId);
                    break;

                case 5:
                    System.out.print("Enter Application ID to reject: ");
                    String rejectId = scanner.nextLine();
                    manager.rejectApplication(rejectId);
                    break;

                case 6:
                    System.out.println("Exiting... Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again!");
            }

        } while (choice != 6);

        scanner.close();
    }
}
