package service;

import model.*;
import java.util.*;

public class ReservationService {
    private static final ReservationService instance = new ReservationService();

    private Map<String, IRoom> rooms = new HashMap<>();
    private Map<String, Collection<Reservation>> reservations = new HashMap<>();

    // Singleton
    private ReservationService() {

    }

    public void reserveRoom(Customer customer, IRoom room, Date checkInDate, Date checkOutDate) {

        Reservation reservation = new Reservation(customer, room, checkInDate, checkOutDate);

        Collection<Reservation> customerReservations = reservations.get(customer.getEmail());

        if (customerReservations == null) {
            customerReservations = new ArrayList<>();
            reservations.put(customer.getEmail(), customerReservations);
        }
        for (Reservation r : customerReservations) {
            if (r.getRoom().getRoomNumber().equals(room.getRoomNumber())
                    && r.getCheckInDate().equals(checkInDate)
                    && r.getCheckOutDate().equals(checkOutDate)) {

                System.out.println("Duplicate reservation not allowed!");
                return;
            }
        }

        customerReservations.add(reservation);
        reservations.put(customer.getEmail(), customerReservations);
    }

    public Collection<Reservation> getCustomersReservation(String customerEmail) {
        return reservations.getOrDefault(customerEmail, new ArrayList<>());
    }


    public Collection<IRoom> findRooms(Date checkInDate, Date checkOutDate) {

        Collection<IRoom> availableRooms = new ArrayList<>(rooms.values());

        for (Collection<Reservation> reservationList : reservations.values()) {
            for (Reservation reservation : reservationList) {

                if (!(checkOutDate.before(reservation.getCheckInDate()) ||
                        checkInDate.after(reservation.getCheckOutDate()))) {

                    availableRooms.remove(reservation.getRoom());
                }
            }
        }

        return availableRooms;
    }


    public Collection<IRoom> getAllRooms() {

        return rooms.values();
    }

    public void addRoom(IRoom room) {

        rooms.put(room.getRoomNumber(), room);
    }

    public IRoom getARoom(String roomId) {

        return rooms.get(roomId);
    }

    public static ReservationService getInstance() {
        return instance;
    }

    public void printAllReservation() {
        for (Collection<Reservation> reservationList : reservations.values()) {
            for (Reservation reservation : reservationList) {
                System.out.println(reservation);
            }
        }
    }

    public Collection<IRoom> findRecommendedRooms(Date checkIn, Date checkOut) {

        Calendar cal = Calendar.getInstance();

        // add 7 days to check-in
        cal.setTime(checkIn);
        cal.add(Calendar.DATE, 7);
        Date newCheckIn = cal.getTime();

        // add 7 days to check-out
        cal.setTime(checkOut);
        cal.add(Calendar.DATE, 7);
        Date newCheckOut = cal.getTime();

        return findRooms(newCheckIn, newCheckOut);
    }

}
