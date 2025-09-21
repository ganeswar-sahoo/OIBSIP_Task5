import java.util.ArrayList;
import java.util.Scanner;

class Reservation {
    private static int pnrCounter = 1000; // auto PNR generator
    private int pnr;
    private String name;
    private String trainNo;
    private String classType;
    private String date;
    private String from;
    private String to;

    public Reservation(String name, String trainNo, String classType, String date, String from, String to) {
        this.pnr = pnrCounter++;
        this.name = name;
        this.trainNo = trainNo;
        this.classType = classType;
        this.date = date;
        this.from = from;
        this.to = to;
    }

    public int getPnr() {
        return pnr;
    }

    @Override
    public String toString() {
        return "\n--- Ticket Details ---\n" +
                "PNR: " + pnr +
                "\nName: " + name +
                "\nTrain No: " + trainNo +
                "\nClass: " + classType +
                "\nDate: " + date +
                "\nFrom: " + from +
                "\nTo: " + to;
    }
}

public class OnlineReservationSystem {
    private static final String USERNAME = "user123";
    private static final String PASSWORD = "1234";
    private static ArrayList<Reservation> reservations = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Login
        System.out.print("Enter Username: ");
        String uname = sc.nextLine();
        System.out.print("Enter Password: ");
        String pwd = sc.nextLine();

        if (!uname.equals(USERNAME) || !pwd.equals(PASSWORD)) {
            System.out.println("Invalid Login! Exiting...");
            sc.close();
            return;
        }

        int choice;
        do {
            System.out.println("\n===== Online Reservation System =====");
            System.out.println("1. Reserve Ticket");
            System.out.println("2. Cancel Ticket");
            System.out.println("3. Display All Reservations");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Train No: ");
                    String trainNo = sc.nextLine();
                    System.out.print("Enter Class Type (Sleeper/AC): ");
                    String classType = sc.nextLine();
                    System.out.print("Enter Date (dd-mm-yyyy): ");
                    String date = sc.nextLine();
                    System.out.print("Enter From: ");
                    String from = sc.nextLine();
                    System.out.print("Enter To: ");
                    String to = sc.nextLine();

                    Reservation r = new Reservation(name, trainNo, classType, date, from, to);
                    reservations.add(r);
                    System.out.println("Reservation successful! Your PNR is: " + r.getPnr());
                    break;

                case 2:
                    System.out.print("Enter PNR to cancel: ");
                    int pnr = sc.nextInt();
                    boolean found = false;
                    for (Reservation res : reservations) {
                        if (res.getPnr() == pnr) {
                            reservations.remove(res);
                            System.out.println("Reservation with PNR " + pnr + " cancelled.");
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("No reservation found with PNR " + pnr);
                    }
                    break;

                case 3:
                    if (reservations.isEmpty()) {
                        System.out.println("No reservations found.");
                    } else {
                        for (Reservation res : reservations) {
                            System.out.println(res);
                        }
                    }
                    break;

                case 4:
                    System.out.println("Thank you for using Online Reservation System!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 4);

        sc.close();
    }
}
