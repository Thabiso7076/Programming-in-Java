/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
//Question 1.1 Question 1
package ITJVAProject;

/**
 *
 * @author Thabi
 */
public class TrainTicket 
{
    private String passengerName;
    private String destination;
    private String ticketClass;
    private double basePrice;
    
    TrainTicket(String passengerName, String destination, String ticketClass, double basePrice)
    {
       this.passengerName=passengerName;
       this.destination=destination;
       this.ticketClass=ticketClass;
       this.basePrice=basePrice;
    }
    
    public String getPassengerName()
    {
        return passengerName;
    }
   public String getDestination()
   {
       return destination;
   }
   public String getTicketClass()
   {
       return ticketClass;
   }
   public double getBasePrice()
   {
       return basePrice;
   }
   public void printTicket(double finalPrice)
   {
       System.out.println("\n===== Train Ticket Details =====");
       System.out.println("Passenger Name: "+passengerName);
       System.out.println("Destination: "+destination);
       System.out.println("Class "+ticketClass);
       System.out.println("Total Price: R"+finalPrice);
   }
   

public String getTicketDetails()
{
 return "Passenger: "+passengerName+"\n"+ "Destination "+destination+"\n"+"Class: "+ticketClass+"\n"+"Base Price: R"+basePrice; 
}
}
