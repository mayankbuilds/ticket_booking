package com.example.ticket_booking.entities;
import java.util.List;
public class User {
    private String name;
    private String password;
    private String hashPassword;
    private List<Ticket> ticketBooked;
    private String userId;
}
