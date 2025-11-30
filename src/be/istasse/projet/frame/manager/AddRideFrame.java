package be.istasse.projet.frame.manager;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import be.itasse.projet.Manager;
import be.itasse.projet.Ride;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.awt.event.ActionEvent;

public class AddRideFrame extends JFrame {

    private static final long serialVersionUID = 1L;

    private JPanel contentPane;
    private JTextField txtDate;
    private JTextField txtTime;
    private JTextField txtFee;

    public AddRideFrame(Manager user) {

        setTitle("Add Ride");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 420, 300);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        contentPane.setLayout(null);
        setContentPane(contentPane);

       
        JLabel lblTitle = new JLabel("Add a New Ride");
        lblTitle.setFont(new Font("Tahoma", Font.BOLD, 20));
        lblTitle.setBounds(110, 10, 250, 30);
        contentPane.add(lblTitle);

     
        JLabel lblDate = new JLabel("Date (YYYY-MM-DD):");
        lblDate.setBounds(40, 70, 150, 20);
        contentPane.add(lblDate);

      
        txtDate = new JTextField();
        txtDate.setBounds(200, 70, 150, 22);
        contentPane.add(txtDate);


        JLabel lblTime = new JLabel("Time (HH:MM):");
        lblTime.setBounds(40, 110, 150, 20);
        contentPane.add(lblTime);


        txtTime = new JTextField();
        txtTime.setBounds(200, 110, 150, 22);
        contentPane.add(txtTime);

 
        JLabel lblFee = new JLabel("Fee (€):");
        lblFee.setBounds(40, 150, 150, 20);
        contentPane.add(lblFee);


        txtFee = new JTextField();
        txtFee.setBounds(200, 150, 150, 22);
        contentPane.add(txtFee);


        JButton btnAdd = new JButton("Add");
        btnAdd.setBounds(80, 200, 100, 30);
        contentPane.add(btnAdd);

        btnAdd.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
  
                double fee;
                try 
                {
                	
                    fee = Double.parseDouble(txtFee.getText());
                    
                    if (fee < 0) {
                        JOptionPane.showMessageDialog(null, "Fee must be positive.");
                        return;  
                    }
                } 
                catch (Exception ex) 
                {
                    JOptionPane.showMessageDialog(null, "Invalid fee. Must be a number.");
                    return;  
                }

                LocalDateTime dateTime;
                
                try 
                {
                    LocalDate date = LocalDate.parse(txtDate.getText(),DateTimeFormatter.ofPattern("yyyy-MM-dd"));

                    LocalTime time = LocalTime.parse(txtTime.getText(),DateTimeFormatter.ofPattern("HH:mm"));

                    dateTime = LocalDateTime.of(date, time);

                } 
                catch (Exception ex) 
                {
                    JOptionPane.showMessageDialog(null, "Invalid date or time format.");
                    return;
                }
  

                Ride r = new Ride(dateTime, fee, user.getCategory().getCalendar());

                if (r.Create()) {
                    JOptionPane.showMessageDialog(null, "Ride added successfully!");
                    ManageCalendarFrame f = new ManageCalendarFrame(user);
                    f.setVisible(true);
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(null, "An error occurred while adding the ride.");
                }
            }
        });

        JButton btnBack = new JButton("Back");
        btnBack.setBounds(220, 200, 100, 30);
        contentPane.add(btnBack);

        btnBack.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ManageCalendarFrame m = new ManageCalendarFrame(user);
                m.setVisible(true);
                dispose();
            }
        });
    }
}
