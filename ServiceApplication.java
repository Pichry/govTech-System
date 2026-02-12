package Main;

import javax.management.InvalidAttributeValueException;
import java.util.UUID;

public class ServiceApplication {

    private String applicationID;
    private final Citizen citizen;
    private final String serviceType;
    private final int fee;
    private String status;

    public ServiceApplication(String serviceType, int fee, Citizen citizen) {
        this.applicationID = UUID.randomUUID().toString();
        this.serviceType = serviceType;
        this.fee = fee;
        this.citizen = citizen;
        this.status = "Pending";
    }

    public String getApplicationID() { return applicationID; }
    public Citizen getCitizen() { return citizen; }
    public String getServiceType() { return serviceType; }
    public int getFee() { return fee; }
    public String getStatus() { return status; }

    public void approve() throws InvalidAttributeValueException {
        if ("APPROVED".equalsIgnoreCase(status)) throw new InvalidAttributeValueException("Already approved");
        status = "APPROVED";
    }

    public void reject() throws InvalidAttributeValueException {
        if ("REJECTED".equalsIgnoreCase(status)) throw new InvalidAttributeValueException("Already rejected");
        status = "REJECTED";
    }

    public void view() {
        System.out.println("Application Id: " + applicationID);
        System.out.println("Citizen Id: " + citizen.getId());
        System.out.println("Service: " + serviceType);
        System.out.println("Fee: " + fee);
        System.out.println("Status: " + status);
    }
}
