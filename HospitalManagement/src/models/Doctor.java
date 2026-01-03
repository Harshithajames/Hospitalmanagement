package models;

public class Doctor {
    private int id;
    private String name;
    private String specialization;
    private String availableDays;  // e.g., Mon,Tue,Wed
    private String availableTime;  // e.g., 10:00-16:00
    private boolean isActive;      // for soft delete

    // Default Constructor
    public Doctor() {}

    // Parameterized Constructor
    public Doctor(int id, String name, String specialization,
                  String availableDays, String availableTime, boolean isActive) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
        this.availableDays = availableDays;
        this.availableTime = availableTime;
        this.isActive = isActive;
    }

    // Getters & Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }

    public String getAvailableDays() { return availableDays; }
    public void setAvailableDays(String availableDays) { this.availableDays = availableDays; }

    public String getAvailableTime() { return availableTime; }
    public void setAvailableTime(String availableTime) { this.availableTime = availableTime; }

    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { this.isActive = active; }

    // To display doctor details properly in UI
    @Override
    public String toString() {
        return "\nDoctor ID: " + id +
                "\nName: " + name +
                "\nSpecialization: " + specialization +
                "\nAvailable Days: " + availableDays +
                "\nAvailable Time: " + availableTime +
                "\nActive: " + (isActive ? "Yes" : "No") + "\n";
    }
}
