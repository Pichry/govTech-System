package Main;

import javax.management.InvalidAttributeValueException;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ApplicationManager {

    private final List<ServiceApplication> applications = new ArrayList<>();
    private final List<Citizen> citizens = new ArrayList<>();
    private final String FILE_NAME = "myapp.txt";

    public ApplicationManager() {
        loadFromFile();
    }

    public void addCitizen(Citizen citizen) {
        citizens.add(citizen);
        saveToFile();
    }

    public void addApplication(ServiceApplication app) {
        applications.add(app);
        saveToFile();
    }

    public ServiceApplication findApplication(String id) {
        return applications.stream()
                .filter(app -> app.getApplicationID().equals(id))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Application not found"));
    }

    public void approveApplication(String id) {
        try {
            ServiceApplication app = findApplication(id);
            app.approve();
            saveToFile();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void rejectApplication(String id) {
        try {
            ServiceApplication app = findApplication(id);
            app.reject();
            saveToFile();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void displayAllApplications() {
        if (applications.isEmpty()) System.out.println("No applications found.");
        applications.forEach(ServiceApplication::view);
    }

    private void saveToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Citizen c : citizens) {
                writer.println("C|" + c.getId() + "|" + c.getPassword());
            }
            for (ServiceApplication app : applications) {
                writer.println("A|" + app.getApplicationID() + "|" + app.getCitizen().getId() + "|" +
                        app.getServiceType() + "|" + app.getFee() + "|" + app.getStatus());
            }
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }

    private void loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts[0].equals("C")) {
                    Citizen c = new Citizen(parts[1], Integer.parseInt(parts[2]));
                    citizens.add(c);
                } else if (parts[0].equals("A")) {
                    Citizen citizen = citizens.stream().filter(c -> c.getId().equals(parts[2]))
                            .findFirst().orElse(new Citizen(parts[2], 0));
                    ServiceApplication app = new ServiceApplication(parts[3], Integer.parseInt(parts[4]), citizen);
                    java.lang.reflect.Field fieldId = ServiceApplication.class.getDeclaredField("applicationID");
                    fieldId.setAccessible(true);
                    fieldId.set(app, parts[1]);
                    java.lang.reflect.Field fieldStatus = ServiceApplication.class.getDeclaredField("status");
                    fieldStatus.setAccessible(true);
                    fieldStatus.set(app, parts[5]);
                    applications.add(app);
                }
            }
        } catch (Exception e) {
            System.out.println("Error loading file: " + e.getMessage());
        }
    }
}
