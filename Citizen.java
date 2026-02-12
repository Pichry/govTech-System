package Main;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Citizen implements GovernmentService {

    private final String id;
    private final int password;

    public Citizen(String id, int password) {
        this.id = id;
        this.password = password;
    }

    public String getId() {
        return id;
    }

    public int getPassword() {
        return password;
    }

    @Override
    public void BirthCertificateService(Scanner input) {
        System.out.print("Enter your name: ");
        String name = input.nextLine();

        System.out.print("Enter birthplace (Country-District-Sector): ");
        String birthplace = input.nextLine();

        System.out.print("Enter Birthdate (YYYY-MM-DD): ");
        String birthdateStr = input.nextLine();

        LocalDate birthdate;
        try {
            birthdate = LocalDate.parse(birthdateStr);
        } catch (DateTimeParseException e) {
            birthdate = LocalDate.now();
        }

        System.out.println("Name: " + name);
        System.out.println("Birthdate: " + birthdate);
        System.out.println("Birthplace: " + birthplace);
    }

    @Override
    public void DeathCertificateService(Scanner input) {
        System.out.print("Enter name of deceased: ");
        String name = input.nextLine();

        System.out.print("Enter death place (Country-District-Sector): ");
        String deathPlace = input.nextLine();

        System.out.print("Enter Birthdate of deceased (YYYY-MM-DD): ");
        String birthdateStr = input.nextLine();

        System.out.print("Enter cause of death: ");
        String deathCause = input.nextLine();

        LocalDate birthdate;
        try {
            birthdate = LocalDate.parse(birthdateStr);
        } catch (DateTimeParseException e) {
            birthdate = LocalDate.now();
        }

        System.out.println("Name: " + name);
        System.out.println("Birthdate: " + birthdate);
        System.out.println("Deathplace: " + deathPlace);
        System.out.println("Deathcause: " + deathCause);
    }
}
