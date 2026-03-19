/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ITJVAProject;

import java.util.ArrayList;

/**
 *
 * @author Thabi
 */
public class TrainTicketCollection 
{
   ArrayList<TrainTicket>tickets=new ArrayList<>();
   
   public void addTicket(TrainTicket ticket)
   {
       tickets.add(ticket);
   }
   public void displayTickets()
   {
       if (tickets.isEmpty())
       {
           System.out.println("No tickets available");
       }
       for(TrainTicket t:tickets)
       {
           System.out.println(t.getTicketDetails());
       }
   }
   public ArrayList<TrainTicket>getTickets()
   {
       return tickets;
   }
}
