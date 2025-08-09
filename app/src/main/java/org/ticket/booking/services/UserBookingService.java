package org.ticket.booking.services;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.ticket.booking.UserServiceUtil.UserServiceUtil;
import org.ticket.booking.entities.Ticket;
import org.ticket.booking.entities.Train;
import org.ticket.booking.entities.User;

import java.io.File;
import java.io.IOException;
import java.time.Instant;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class UserBookingService {
    private List<User> userList; //we have a local db of users in the form of a list, because we are not using a database
    private User user; //we are saving the current user as global so that we can access it in all methods
    private static final String USERS_PATH = "../localDB/users.json";
    private static ObjectMapper objectMapper = new ObjectMapper(); // Jackson ObjectMapper for JSON serialization/deserialization. mapping JSON to Java objects and vice versa
    UserBookingService(User user) throws IOException {
        userList = loadUsers(); // Load the user list from the JSON file
        this.user = user;
    }

    public UserBookingService() throws IOException {
        userList = loadUsers();
    }

    public List<User> loadUsers() throws IOException {
        File users = new File(USERS_PATH);
        return objectMapper.readValue(users, new TypeReference<List<User>>() {});
    }


    public Boolean loginUser(User user){
        try {
            userList.stream().filter(user1 -> {
                return user1.getUserId().equalsIgnoreCase(user.getUserId()) && UserServiceUtil.checkPassword(user.getPassword(), user1.getHashedPassword());
            }).findFirst().orElseThrow(() -> new Exception("User not found or password mismatch"));

            System.out.println("Login Sucessful!");
            return true;
        }
        catch (Exception e) {
            System.out.println("Login failed! "+e.getMessage());
            return false;
        }
    }

    public Boolean signUp(User user){
        if (userList.stream().anyMatch(existingUser -> existingUser.getUserId().equalsIgnoreCase(user.getUserId()))) {
            return false; // User already exists
        }

        user.setHashedPassword(UserServiceUtil.hashPassword(user.getPassword()));
        userList.add(user);

        try {
            objectMapper.writeValue(new File(USERS_PATH), userList);
        } catch (IOException e) {
            e.printStackTrace();
            return false; // Failed to write to file
        }
        return true; // User successfully signed up
    }

    private void saveUserListToFile() throws IOException{
        File users = new File(USERS_PATH);
        objectMapper.writeValue(users, userList);
    }

    //json --> Object(User) --> Serialize
    //Object(User) --> json --> Deserialize

    public void fetchBooking(){
        user.printTicketInfo();
    }

    public void bookTicket(String trainName, String trainId, String source, String destination, String travelDate, int row, int col) throws IOException {
        TrainService trainService = new TrainService();
        try{
            Train train = trainService.getTrainById(trainId);
            train.bookSeat(row, col);
            System.out.println("Seat Booked!");
            Instant instant = Instant.parse(travelDate);
            // Convert Instant to java.util.Date
            Date date = Date.from(instant);
            Ticket ticket = new Ticket(UUID.randomUUID().toString(), user.getUserId(), date, source, destination, train);
            List<Ticket> tickets = user.getTickets();
            tickets.add(ticket);
            user.setTickets(tickets);
            userList = userList.stream().peek(user1 -> {
               if(user1.getUserId().equalsIgnoreCase(user.getUserId())){
                   user1.setTickets(tickets);
               }
            }).toList();
            saveUserListToFile();
        }
        catch (Exception e){
            System.out.println(e.getMessage());
            throw new RuntimeException("Unable to book ticket!");
        }
    }

    public Boolean cancelBooking(String ticketId){
        List<Ticket> tickets = user.getTickets();
        Optional<Ticket> ticketToCancel = tickets.stream().filter(ticket -> ticket.getTicketId().equals(ticketId)).findFirst();
        if(ticketToCancel.isPresent()){
            tickets.remove(ticketToCancel.get());
            user.setTickets(tickets);
            try {
                saveUserListToFile(); //Save updated user list to file
            } catch (IOException e) {
                e.printStackTrace();
                return false; // Failed to write to file
            }
            return true; // Booking successfully cancelled
        } else {
            return false; // Ticket not found
        }
    }

}
