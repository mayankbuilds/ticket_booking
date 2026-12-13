package com.example.ticket_booking.entities;

import java.util.List;

public class User {
    private String name;
    private String password;
    private String hashPassword;
    private List<Ticket> ticketBooked;
    private String userId;

    public User(){}

    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name=name;
    }
    public String getPassword(){
        return password;
    }
    public void setPassword(String password){
        this.password=password;
    }
    public String getHashPassword(){
        return hashPassword;
    }
    public void setHashPassword(String hashPassword){
        this.hashPassword=hashPassword;
    }
    public List<Ticket> getTicketBooked(){
        return ticketBooked;
    }
    public void setTicketBooked(List<Ticket> ticketBooked){
        this.ticketBooked=ticketBooked;
    }
    public String getUserId(){
        return userId;
    }
    public void setTicketBooked(String userId){
        this.userId=userId;
    }
    public void printTickets(){
        for (Ticket ticket : ticketBooked) {
            System.out.println(ticket.getTIcketInfo());
        }
    }
}
