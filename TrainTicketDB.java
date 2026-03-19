/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
//Question 3
package ITJVAProject;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

/**
 *
 * @author Thabi
 */
public class TrainTicketDB 
{
  public static void insertTicket(TrainTicket ticket)
  {
      String url;
      String user="root";
      String password="";
  
      
      try
      {
          Class.forName();
      
      Connection conn=DriverManager.getConnection(url, user, password);
      
      PreparedStatement ps=conn.prepareStatement(query);
      ps.setString(1, ticket.getPassengerName());
      ps.setString(2,ticket.getDestination());
      ps.setString(3, ticket.getTicketClass());
      ps.setDouble(4, ticket.getBasePrice());
      
      ps.executeUpdate();
      
      System.out.println("Ticket inserted successfully");
     
