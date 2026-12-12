import java.util.HashMap;
import java.util.PriorityQueue;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HospitalDAO dao = new HospitalDAO();
        HashMap<String, QueueTicket> phoneLookup = new HashMap<>();

        while (true) {
            System.out.println("\n=== SMART HOSPITAL & OPD QUEUE MANAGER ===");
            System.out.println("1. Register Patient & Add to Triage Queue");
            System.out.println("2. View Live Priority Queue (Critical First)");
            System.out.println("3. Call Next Patient for Consultation");
            System.out.println("4. Fast Search Patient Ticket by Phone (HashMap)");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            if (choice == 1) {
                System.out.print("Patient Full Name: ");
                String name = sc.nextLine();
                System.out.print("Age: ");
                int age = sc.nextInt();
                sc.nextLine();
                System.out.print("Phone Number: ");
                String phone = sc.nextLine();

                dao.showDoctors();
                System.out.print("Select Doctor ID: ");
                int doctorId = sc.nextInt();
                sc.nextLine();

                System.out.print("Symptoms: ");
                String symptoms = sc.nextLine();
                System.out.print("Severity (1 = Critical, 2 = Urgent, 3 = Normal OPD): ");
                int severity = sc.nextInt();
                sc.nextLine();

                dao.bookAppointment(name, age, phone, doctorId, symptoms, severity);

            } else if (choice == 2) {
                PriorityQueue<QueueTicket> pq = dao.loadWaitingQueue(phoneLookup);
                if (pq.isEmpty()) {
                    System.out.println("\nNo patients currently waiting.");
                } else {
                    System.out.println("\n--- Live Triage Queue (Ordered by Priority) ---");
                    while (!pq.isEmpty()) {
                        System.out.println(pq.poll());
                    }
                }

            } else if (choice == 3) {
                PriorityQueue<QueueTicket> pq = dao.loadWaitingQueue(phoneLookup);
                if (pq.isEmpty()) {
                    System.out.println("\nQueue is empty! No patients to call.");
                } else {
                    QueueTicket nextPatient = pq.poll();
                    dao.markCompleted(nextPatient.getAppointmentId());
                    System.out.println("\n>>> CALLING NEXT PATIENT: " + nextPatient);
                    System.out.println("Status updated to COMPLETED in MySQL.");
                }

            } else if (choice == 4) {
                dao.loadWaitingQueue(phoneLookup);
                System.out.print("Enter Patient Phone Number: ");
                String searchPhone = sc.nextLine();
                QueueTicket found = phoneLookup.get(searchPhone);
                if (found != null) {
                    System.out.println("Ticket Found: " + found);
                } else {
                    System.out.println("No waiting ticket found for phone: " + searchPhone);
                }

            } else if (choice == 5) {
                System.out.println("Exiting system. Goodbye!");
                break;
            } else {
                System.out.println("Invalid option. Try again.");
            }
        }
        sc.close();
    }
}
