import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

class Passenger {
    String name;
    int age;
    int seatNumber;

    Passenger(String name, int age, int seatNumber) {
        this.name = name;
        this.age = age;
        this.seatNumber = seatNumber;
    }

 
    String toFileString() {
        return seatNumber + "," + name + "," + age;
    }
    
    static Passenger fromFileString(String line) {
        String[] parts = line.split(",");
        return new Passenger(parts[1], Integer.parseInt(parts[2]), Integer.parseInt(parts[0]));
    }
}

public class RailwayReservationSystem {

    static final String FILE_NAME = "tickets.txt";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Passenger> passengers = new ArrayList<>();

        int seatNumber = loadPassengers(passengers);
        int choice;

        do {
            System.out.println("\n--- Railway Reservation System ---");
            System.out.println("1. Book Ticket");
            System.out.println("2. View Booked Tickets");
            System.out.println("3. Cancel Ticket");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            if (choice == 1) {
                sc.nextLine();

                System.out.print("Enter passenger name: ");
                String name = sc.nextLine();

                System.out.print("Enter passenger age: ");
                int age = sc.nextInt();

                Passenger p = new Passenger(name, age, seatNumber);
                passengers.add(p);
                savePassengerToFile(p);

                System.out.println("Ticket booked!");
                System.out.println("Name: " + name);
                System.out.println("Age: " + age);
                System.out.println("Seat Number: " + seatNumber);
                seatNumber++;
            }

            else if (choice == 2) {
                if (passengers.isEmpty()) {
                    System.out.println("No tickets booked.");
                } else {
                    for (Passenger p : passengers) {
                        System.out.println("Seat: " + p.seatNumber +
                                           ", Name: " + p.name +
                                           ", Age: " + p.age);
                    }
                }
            }

            else if (choice == 3) {
                System.out.print("Enter seat number to cancel: ");
                int seat = sc.nextInt();

                boolean removed = passengers.removeIf(p -> p.seatNumber == seat);

                if (removed) {
                    rewriteFile(passengers);
                    System.out.println("Ticket cancelled.");
                } else {
                    System.out.println("Seat not found.");
                }
            }

        } while (choice != 4);
        System.out.println("Thank you for using Railway Reservation System!");
        sc.close();
    }
    
    static int loadPassengers(ArrayList<Passenger> passengers) {
        int maxSeat = 1;

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                Passenger p = Passenger.fromFileString(line);
                passengers.add(p);
                maxSeat = Math.max(maxSeat, p.seatNumber + 1);
            }
        } catch (IOException e) {
         
        }
        return maxSeat;
    }

    static void savePassengerToFile(Passenger p) {
        try (FileWriter fw = new FileWriter(FILE_NAME, true)) {
            fw.write(p.toFileString() + "\n");
        } catch (IOException e) {
            System.out.println("Error saving ticket.");
        }
    }

    static void rewriteFile(ArrayList<Passenger> passengers) {
        try (FileWriter fw = new FileWriter(FILE_NAME)) {
            for (Passenger p : passengers) {
                fw.write(p.toFileString() + "\n");
            }
        } catch (IOException e) {
            System.out.println("Error updating file.");
        }
    }
}
