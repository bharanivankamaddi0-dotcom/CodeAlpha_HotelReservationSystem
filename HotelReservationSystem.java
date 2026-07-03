import java.util.Scanner;

public class HotelReservationSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] roomNumbers = {101, 102, 103, 104, 105};
        boolean[] booked = {false, false, false, false, false};
        String[] customerNames = {"", "", "", "", ""};

        int choice = 0;

        do {

            System.out.println("\n=================================");
            System.out.println("   HOTEL RESERVATION SYSTEM");
            System.out.println("=================================");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. View Bookings");
            System.out.println("5. Exit");
            System.out.println("=================================");

            System.out.print("Enter your choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid input!");
                sc.next();
                continue;
            }

            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.println("\nAvailable Rooms");
                    System.out.println("-------------------------");

                    boolean available = false;

                    for (int i = 0; i < roomNumbers.length; i++) {

                        if (!booked[i]) {
                            System.out.println("Room " + roomNumbers[i]);
                            available = true;
                        }

                    }

                    if (!available) {
                        System.out.println("No rooms available.");
                    }

                    break;

                case 2:

                    System.out.print("\nEnter Room Number: ");
                    int room = sc.nextInt();

                    int index = -1;

                    for (int i = 0; i < roomNumbers.length; i++) {

                        if (roomNumbers[i] == room) {
                            index = i;
                            break;
                        }

                    }

                    if (index == -1) {

                        System.out.println("Invalid Room Number.");

                    } else if (booked[index]) {

                        System.out.println("Room already booked.");

                    } else {

                        sc.nextLine();

                        System.out.print("Enter Customer Name: ");
                        customerNames[index] = sc.nextLine();

                        booked[index] = true;

                        System.out.println("Room booked successfully!");

                    }

                    break;

                case 3:

                    System.out.print("\nEnter Room Number to Cancel: ");
                    int cancelRoom = sc.nextInt();

                    int cancelIndex = -1;

                    for (int i = 0; i < roomNumbers.length; i++) {

                        if (roomNumbers[i] == cancelRoom) {
                            cancelIndex = i;
                            break;
                        }

                    }

                    if (cancelIndex == -1) {

                        System.out.println("Invalid Room Number.");

                    } else if (!booked[cancelIndex]) {

                        System.out.println("Room is not booked.");

                    } else {

                        booked[cancelIndex] = false;
                        customerNames[cancelIndex] = "";

                        System.out.println("Booking cancelled successfully!");

                    }

                    break;

                case 4:

                    System.out.println("\nCurrent Bookings");
                    System.out.println("-------------------------");

                    boolean found = false;

                    for (int i = 0; i < roomNumbers.length; i++) {

                        if (booked[i]) {

                            System.out.println("Room " + roomNumbers[i] +
                                    " -> " + customerNames[i]);

                            found = true;

                        }

                    }

                    if (!found) {

                        System.out.println("No bookings found.");

                    }

                    break;

                case 5:

                    System.out.println("\nThank you for using Hotel Reservation System!");
                    break;

                default:

                    System.out.println("Invalid Choice!");

            }

        } while (choice != 5);

        sc.close();
    }
}