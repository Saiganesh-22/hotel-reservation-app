package ui;

import api.HotelResource;
import java.util.Scanner;
import model.Reservation;
import java.util.Collection;
import java.text.SimpleDateFormat;
import java.util.Date;

import model.IRoom;
import api.AdminResource;
import model.*;
import java.util.*;

public class MainMenu {
    public static void main(String[] args) {
        startMenu();
    }
    private static final HotelResource hotelResource = HotelResource.getInstance();



    public static void startMenu() {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nMain Menu");
            System.out.println("1. Find and reserve a room");
            System.out.println("2. See my reservations");
            System.out.println("3. Create an account");
            System.out.println("4. Admin");
            System.out.println("5. Exit");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    System.out.println("Enter Check-In Date (yyyy-MM-dd):");
                    String checkIn = scanner.nextLine();

                    System.out.println("Enter Check-Out Date (yyyy-MM-dd):");
                    String checkOut = scanner.nextLine();


                    try {
                        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

                        Date checkInDate = sdf.parse(checkIn);
                        Date checkOutDate = sdf.parse(checkOut);

                        if (!checkOutDate.after(checkInDate)) {
                            System.out.println("Check-out date must be after check-in date!");
                            break;
                        }

                        Collection<IRoom> availableRooms = hotelResource.findRoom(checkInDate, checkOutDate);

                        if (availableRooms.isEmpty()) {

                            System.out.println("No rooms available. Checking recommended rooms...");

                            Collection<IRoom> recommendedRooms =
                                    hotelResource.findRecommendedRooms(checkInDate, checkOutDate);

                            if (!recommendedRooms.isEmpty()) {
                                System.out.println("Recommended rooms (7 days later):");
                                for (IRoom room : recommendedRooms) {
                                    System.out.println(room);
                                }
                            } else {
                                System.out.println("No recommended rooms available.");
                            }

                        }
                        else {
                            for (IRoom room : availableRooms) {
                                System.out.println(room);
                            }
                            System.out.println("Do you want to book a room? (yes/no)");
                            String answer = scanner.nextLine();

                            if (answer.equalsIgnoreCase("yes")) {
                                System.out.println("Enter your email:");
                                String email = scanner.nextLine();

                                System.out.println("Enter room number:");
                                String roomNumber = scanner.nextLine();

                                IRoom room = hotelResource.getRoom(roomNumber);

                                if (room != null) {
                                    hotelResource.bookRoom(email, room, checkInDate, checkOutDate);
                                    System.out.println("Reservation successful!");
                                } else {
                                    System.out.println("Room not found.");
                                }
                            }
                        }
                    }
                    catch (Exception e) {
                        System.out.println("Invalid date format.");
                    }
                    break;
                case "2":
                    System.out.println("Enter your email:");
                    String email2 = scanner.nextLine();

                    Collection<Reservation> reservations = hotelResource.getCustomersReservations(email2);

                    if (reservations == null || reservations.isEmpty()) {
                        System.out.println("No reservations found.");
                    }
                    else {
                        for (Reservation reservation : reservations) {
                            System.out.println(reservation);
                        }
                    }
                    break;
                case "3":
                    System.out.println("Enter Email:");
                    String email = scanner.nextLine();

                    System.out.println("Enter First Name:");
                    String firstName = scanner.nextLine();

                    System.out.println("Enter Last Name:");
                    String lastName = scanner.nextLine();

                    try {
                        hotelResource.createCustomer(email, firstName, lastName);
                        System.out.println("Account created successfully!");
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case "4":
                    adminMenu(scanner);
                    break;
                case "5":
                    System.out.println("Thank you!");
                    return;
                default:
                    System.out.println("Invalid option");
            }
        }
    }

    public static void adminMenu(Scanner scanner) {

        while (true) {
            System.out.println("\nAdmin Menu");
            System.out.println("1. View all customers");
            System.out.println("2. View all rooms");
            System.out.println("3. View all reservations");
            System.out.println("4. Add a room");
            System.out.println("5. Back to main menu");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    for (Customer customer : AdminResource.getInstance().getAllCustomers()) {
                        System.out.println(customer);
                    }
                    break;

                case "2":
                    for (IRoom room : AdminResource.getInstance().getAllRooms()) {
                        System.out.println(room);
                    }
                    break;

                case "3":
                    AdminResource.getInstance().displayAllReservations();
                    break;

                case "4":
                    addRoomMenu(scanner);
                    break;

                case "5":
                    return;

                default:
                    System.out.println("Invalid option");
            }
        }
    }

    public static void addRoomMenu(Scanner scanner) {

        while (true) {
            try {
                System.out.println("Enter room number:");
                String roomNumber = scanner.nextLine();

                System.out.println("Enter price:");
                double price = Double.parseDouble(scanner.nextLine());

                System.out.println("Enter room type (1 for SINGLE, 2 for DOUBLE):");
                int type = Integer.parseInt(scanner.nextLine());

                RoomType roomType = (type == 1) ? RoomType.SINGLE : RoomType.DOUBLE;

                IRoom room;

                if (price == 0) {
                    room = new FreeRoom(roomNumber, roomType);
                } else {
                    room = new Room(roomNumber, price, roomType);
                }

                boolean added = AdminResource.getInstance().addRoom(room);

                if (!added) {
                    System.out.println("Room already exists!");
                }
                else {
                    System.out.println("Room added successfully!");
                }

                System.out.println("Add another room? (yes/no)");
                String answer = scanner.nextLine();

                if (!answer.equalsIgnoreCase("yes")) {
                    break;
                }

            } catch (Exception e) {
                System.out.println("Invalid input, try again.");
            }
        }
    }

}
