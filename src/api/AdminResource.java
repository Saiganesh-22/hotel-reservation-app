package api;

import model.IRoom;
import model.Customer;
import service.CustomerService;
import service.ReservationService;
import java.util.Collection;

public class AdminResource {
    private static final AdminResource instance = new AdminResource();

    private CustomerService customerService = CustomerService.getInstance();
    private ReservationService reservationService = ReservationService.getInstance();

    private AdminResource() {}

    public static AdminResource getInstance() {
        return instance;
    }

    public Customer getCustomer(String email) {
        return customerService.getCustomer(email);
    }

    public boolean addRoom(IRoom room) {
        if (reservationService.getARoom(room.getRoomNumber()) != null) {
            return false;
        }
        reservationService.addRoom(room);
        return true;
    }

    public Collection<IRoom> getAllRooms() {
        return reservationService.getAllRooms();
    }

    public Collection<Customer> getAllCustomers() {
        return customerService.getAllCustomers();
    }

    public void displayAllReservations() {
        reservationService.printAllReservation();
    }
}
