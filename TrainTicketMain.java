/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
//Question 1.2
package ITJVAProject;

/**
 *
 * @author Thabi
 */
import java.util.Scanner;

public class TrainTicketMain 
{
 public static void main(String[] args)
 {
     Scanner input = new Scanner(System.in);
     
     String passengerName;
     String destination;
     String ticketClass;
     double basePrice=0;
     double finalPrice=0;
     
     System.out.print("Enter passenger name: ");
     passengerName=input.nextLine();
     
     System.out.print("Enter destination: ");
     destination=input.nextLine();
     
     System.out.print("Enter ticket class (Economy/Business): ");
     ticketClass=input.nextLine();
    
     while(true)
     {
         try
         {
             System.out.print("Enter base price: ");
             basePrice=input.nextDouble();
             break;
            
         }
         catch(Exception e)
         {
             System.out.println("Invalid input. Please enter a number.");
             input.next();
         }
     }
             
     
     if(ticketClass.equalsIgnoreCase("Economy"))
     {
         finalPrice=basePrice;
     }
     else if (ticketClass.equalsIgnoreCase("Business"))
     {
         finalPrice=basePrice*1.5;
     }
     else
     {
         System.out.println("You entered an invalid ticket class");
         return;
     }
        TrainTicket ticket=new TrainTicket(passengerName, destination, ticketClass, finalPrice);
        
        ticket.printTicket(finalPrice);
         
     
     
         }
     }
         
         
         
     
 

