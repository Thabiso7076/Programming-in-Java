/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
//Question 2
package ITJVAProject;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

/**
 *
 * @author Thabi
 */
public class TrainTicketGUI extends JFrame
{
    private JTextField txtName, txtDestination, txtClass, txtPrice;
    private JTextArea txtDisplay;
    private TrainTicketCollection collection;
    
    public TrainTicketGUI()
    {
        collection=new TrainTicketCollection();
        
        setTitle("Train Ticket Reservation System");
        setSize(500,400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        
        JPanel inputPanel=new JPanel(new GridLayout(5,2,5,5));
        
        inputPanel.add(new JLabel("Passenger Name:"));
        txtName=new JTextField();
        inputPanel.add(txtName);
        
        inputPanel.add(new JLabel("Destination:"));
        txtDestination=new JTextField();
        inputPanel.add(txtDestination);
        
        inputPanel.add(new JLabel("Ticket Class:"));
        txtClass=new JTextField();
        inputPanel.add(txtClass);
        
        inputPanel.add(new JLabel("Base Price:"));
        txtPrice=new JTextField();
        inputPanel.add(txtPrice);
        
        JButton btnAdd=new JButton("Add Ticket");
        inputPanel.add(btnAdd);
        
        add(inputPanel, BorderLayout.NORTH);
        
        txtDisplay=new JTextArea();
        txtDisplay.setEditable(false);
        add(new JScrollPane(txtDisplay), BorderLayout.CENTER);
        
        btnAdd.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {
                try
                {
                    String name=txtName.getText().trim();
                    String destination=txtDestination.getText().trim();
                    String ticketClass=txtClass.getText().trim();
                    double price=Double.parseDouble(txtPrice.getText().trim());
                    
                    if (name.isEmpty() || destination.isEmpty()|| ticketClass.isEmpty())
                    {
                        JOptionPane.showMessageDialog(null,"All fields are required");
                    }
                    if (!ticketClass.equalsIgnoreCase("Economy")&& !ticketClass.equalsIgnoreCase("Business"))
                    {
                        JOptionPane.showMessageDialog(null, "Invalid ticket class");
                    }
                    TrainTicket ticket=new TrainTicket(name, destination,ticketClass,price);
                    
                    collection.addTicket(ticket);
                    
                    updateDisplay();
                    
                    txtName.setText("");
                    txtDestination.setText("");
                    txtClass.setText("");
                    txtPrice.setText("");
                    
                }
                catch(NumberFormatException ex)
                {
                    JOptionPane.showMessageDialog(null,"Invalid price input");
                }
                }
        });
    }
    private void updateDisplay()
    {
        txtDisplay.setText("");
        
        for(TrainTicket t:collection.getTickets())
        {
            txtDisplay.append(t.getTicketDetails()+"\n");
        }
    }
    public static void main(String[] args)
    {
        new TrainTicketGUI().setVisible(true);
    }
}
        
