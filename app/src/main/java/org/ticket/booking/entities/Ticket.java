package org.ticket.booking.entities;

import java.util.Date;

public class Ticket    {
     private String ticketId;
     private String userId;
     private Date dateOfTravel;
     private String source;
     private String destination;
     private Train train;

     public String getTicketInfo() {
          return "Ticket{" +
                  "ticketId='" + ticketId + '\'' +
                  ", userId='" + userId + '\'' +
                  ", dateOfTravel=" + dateOfTravel +
                  ", source='" + source + '\'' +
                  ", destination='" + destination + '\'' +
                  '}';
     }

     public Ticket(String ticketId, String userId, Date dateOfTravel, String source, String destination, Train train) {
          this.ticketId = ticketId;
          this.userId = userId;
          this.dateOfTravel = dateOfTravel;
          this.source = source;
          this.destination = destination;
          this.train = train;
     }

     public String getTicketId() {
          return ticketId;
     }

     public void setTicketId(String ticketId) {
          this.ticketId = ticketId;
     }

     public String getUserId() {
          return userId;
     }

     public void setUserId(String userId) {
          this.userId = userId;
     }

     public Date getDateOfTravel() {
          return dateOfTravel;
     }

     public void setDateOfTravel(Date dateOfTravel) {
          this.dateOfTravel = dateOfTravel;
     }

     public String getSource() {
          return source;
     }

     public void setSource(String source) {
          this.source = source;
     }

     public String getDestination() {
          return destination;
     }

     public void setDestination(String destination) {
          this.destination = destination;
     }

     public Train getTrain() {
          return train;
     }

     public void setTrain(Train train) {
          this.train = train;
     }
}
