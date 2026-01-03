import java.util.LinkedList;
import java.util.Queue;
import java.util.List;
import java.util.Scanner;
import java.time.LocalDate;
import models.*;
import models.Patient;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Queue<Patient> waitingQueue = new LinkedList<>();

        int mainChoice;
        do {
            System.out.println("\n===== Hospital Management System =====");
            System.out.println("1. Patient Module");
            System.out.println("2. Doctor Module");
            System.out.println("3. Appointment Module");
            System.out.println("4. Billing Module");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            mainChoice = sc.nextInt();
            sc.nextLine();

            switch (mainChoice) {

                // ================= PATIENT MODULE =================
                case 1 -> {
                    int pChoice;
                    do {
                        System.out.println("\n--- Patient Module ---");
                        System.out.println("1. Add Patient");
                        System.out.println("2. View Patients");
                        System.out.println("3. Update Patient");
                        System.out.println("4. Delete Patient");
                        System.out.println("5. Back");
                        System.out.print("Enter choice: ");
                        pChoice = sc.nextInt();
                        sc.nextLine();

                        switch (pChoice) {
                            case 1 -> {
                                System.out.print("Enter name: ");
                                String name = sc.nextLine();
                                System.out.print("Enter age: ");
                                int age = sc.nextInt();
                                sc.nextLine();
                                System.out.print("Enter gender: ");
                                String gender = sc.nextLine();
                                System.out.print("Enter symptom: ");
                                String symptom = sc.nextLine();
                                PatientDAO.addPatient(new Patient(0, name, age, gender, symptom));
                            }

                            case 2 -> {
                                List<Patient> patients = PatientDAO.getAllPatients();
                                if (patients.isEmpty()) {
                                    System.out.println("No Patients Found!");
                                } else {
                                    System.out.println("\n--- Patients List ---");
                                    for (Patient p : patients) {
                                        System.out.println("ID: " + p.getId() +
                                                "  Name: " + p.getName());
                                    }
                                }
                            }

                            case 3 -> {
                                System.out.print("Enter Patient ID: ");
                                int id = sc.nextInt();
                                sc.nextLine();
                                Patient existing = PatientDAO.getPatientById(id);
                                if (existing == null) {
                                    System.out.println("Invalid ID!");
                                    break;
                                }
                                System.out.print("New Name: ");
                                existing.setName(sc.nextLine());
                                System.out.print("New Age: ");
                                existing.setAge(sc.nextInt());
                                sc.nextLine();
                                System.out.print("New Gender: ");
                                existing.setGender(sc.nextLine());
                                System.out.print("New Symptom: ");
                                existing.setSymptom(sc.nextLine());
                                PatientDAO.updatePatient(existing);
                            }

                            case 4 -> {
                                System.out.print("Enter Patient ID: ");
                                int id = sc.nextInt();
                                PatientDAO.deletePatient(id);
                            }

                            case 5 -> System.out.println("Returning...");
                            default -> System.out.println("Invalid!");
                        }

                    } while (pChoice != 5);
                }

                // ================= DOCTOR MODULE =================
                case 2 -> {
                    int dChoice;
                    do {
                        System.out.println("\n--- Doctor Module ---");
                        System.out.println("1. Add Doctor");
                        System.out.println("2. View Doctors");
                        System.out.println("3. Update Doctor");
                        System.out.println("4. Delete Doctor");
                        System.out.println("5. Back");
                        System.out.print("Enter choice: ");
                        dChoice = sc.nextInt();
                        sc.nextLine();

                        switch (dChoice) {
                            case 1 -> {
                                System.out.print("Name: ");
                                String name = sc.nextLine();
                                System.out.print("Specialization: ");
                                String spec = sc.nextLine();
                                System.out.print("Available Days: ");
                                String days = sc.nextLine();
                                System.out.print("Available Time: ");
                                String time = sc.nextLine();
                                DoctorDAO.addDoctor(new Doctor(0, name, spec, days, time, true));
                            }

                            case 2 -> {
                                System.out.println("\n--- Doctors List ---");
                                for (Doctor doc : DoctorDAO.getAllDoctors()) {
                                    System.out.println("ID: " + doc.getId() +
                                            "  Name: " + doc.getName() +
                                            "  Specialization: " + doc.getSpecialization() +
                                            "  Days: " + doc.getAvailableDays() +
                                            "  Time: " + doc.getAvailableTime());
                                }
                            }

                            case 3 -> {
                                System.out.print("Enter Doctor ID: ");
                                int id = sc.nextInt();
                                sc.nextLine();
                                Doctor d = DoctorDAO.getDoctorById(id);
                                if (d == null) {
                                    System.out.println("Invalid Doctor ID!");
                                    break;
                                }
                                System.out.print("New Name: ");
                                d.setName(sc.nextLine());
                                System.out.print("New Specialization: ");
                                d.setSpecialization(sc.nextLine());
                                System.out.print("New Available Days: ");
                                d.setAvailableDays(sc.nextLine());
                                System.out.print("New Available Time: ");
                                d.setAvailableTime(sc.nextLine());
                                DoctorDAO.updateDoctor(d);
                            }

                            case 4 -> {
                                System.out.print("Enter Doctor ID: ");
                                int id = sc.nextInt();
                                DoctorDAO.softDeleteDoctor(id);
                            }

                            case 5 -> System.out.println("Returning...");
                            default -> System.out.println("Invalid!");
                        }

                    } while (dChoice != 5);
                }

                // ================= APPOINTMENT MODULE =================
                case 3 -> {
                    int aChoice;
                    do {
                        System.out.println("\n--- Appointment Module ---");
                        System.out.println("1. Schedule Appointment");
                        System.out.println("2. View Appointments");
                        System.out.println("3. Delete Appointment");
                        System.out.println("4. Back");
                        System.out.print("Enter choice: ");
                        aChoice = sc.nextInt();
                        sc.nextLine();

                        switch (aChoice) {
                            case 1 -> {
                                System.out.println("\n--- Available Patients ---");
                                for (Patient p : PatientDAO.getAllPatients()) {
                                    System.out.println("ID: " + p.getId() + "  Name: " + p.getName());
                                }

                                System.out.print("Patient ID: ");
                                int pid = sc.nextInt();
                                sc.nextLine();

                                System.out.println("\n--- Available Doctors ---");
                                for (Doctor doc : DoctorDAO.getAllDoctors()) {
                                    if (doc.isActive()) {
                                        System.out.println("ID: " + doc.getId() +
                                                "  Name: " + doc.getName() +
                                                "  Specialization: " + doc.getSpecialization() +
                                                "  Days: " + doc.getAvailableDays() +
                                                "  Time: " + doc.getAvailableTime());
                                    }
                                }

                                System.out.print("Doctor ID: ");
                                int did = sc.nextInt();
                                sc.nextLine();

                                System.out.print("Date (YYYY-MM-DD): ");
                                String date = sc.nextLine();
                                System.out.print("Time: ");
                                String time = sc.nextLine();

                                Patient p = PatientDAO.getPatientById(pid);
                                Doctor d = DoctorDAO.getDoctorById(did);

                                if (p == null || d == null || !d.isActive()) {
                                    System.out.println("Invalid appointment details!");
                                    break;
                                }

                                AppointmentDAO.addAppointment(new Appointment(pid, did, date, time));

                                // ✅ Auto add patient to waiting queue
                                waitingQueue.add(p);
                                System.out.println(p.getName() + " added to waiting queue ✅");
                            }

                            case 2 -> AppointmentDAO.viewAppointments();

                            case 3 -> {
                                System.out.print("Enter Appointment ID: ");
                                int id = sc.nextInt();
                                AppointmentDAO.deleteAppointment(id);
                            }

                            case 4 -> System.out.println("Returning...");
                            default -> System.out.println("Invalid!");
                        }

                    } while (aChoice != 4);
                }

                // ================= BILLING MODULE =================
                case 4 -> {
                    int bChoice;
                    do {
                        System.out.println("\n--- Billing Module ---");
                        System.out.println("1. Generate Bill");
                        System.out.println("2. View Bills");
                        System.out.println("3. Back");
                        System.out.print("Enter choice: ");
                        bChoice = sc.nextInt();
                        sc.nextLine();

                        switch (bChoice) {
                            case 1 -> {
                                AppointmentDAO.viewAppointments();
                                System.out.print("Enter Appointment ID: ");
                                int aid = sc.nextInt();
                                sc.nextLine();

                                Appointment app = AppointmentDAO.getAppointmentById(aid);

                                if (app == null) {
                                    System.out.println("Invalid ID!");
                                    break;
                                }

                                System.out.print("Consultation Fee: ");
                                double c = sc.nextDouble();
                                System.out.print("Medicine Cost: ");
                                double m = sc.nextDouble();
                                System.out.print("Other Charges: ");
                                double o = sc.nextDouble();
                                double total = c + m + o;

                                Bill bill = new Bill(app.getPatientId(), app.getDoctorId(),
                                        total, LocalDate.now());
                                BillDAO.addBill(bill);

                                Patient p = PatientDAO.getPatientById(app.getPatientId());

                                boolean removed = waitingQueue.removeIf(w -> w.getId() == app.getPatientId());

                                System.out.println("\n✅ Bill Generated Successfully!");
                                System.out.println("Total Amount: ₹" + total);

                                if (removed)
                                    System.out.println("Patient " + p.getName() + " consultation completed ✅ Removed from queue");
                                else
                                    System.out.println("Patient was not found in appointment queue ⚠");
                            }

                            case 2 -> BillDAO.getAllBills().forEach(System.out::println);

                            case 3 -> System.out.println("Returning...");
                            default -> System.out.println("Invalid!");
                        }

                    } while (bChoice != 3);
                }

                case 5 -> System.out.println("Exiting System...");
                default -> System.out.println("Invalid Choice!");
            }

        } while (mainChoice != 5);

        sc.close();
    }
}