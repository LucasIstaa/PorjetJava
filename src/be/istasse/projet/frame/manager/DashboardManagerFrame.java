package be.istasse.projet.frame.manager;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import be.itasse.projet.Manager;
import be.itasse.projet.Member;
import be.itasse.projet.Person;

public class DashboardManagerFrame extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;

    public DashboardManagerFrame(Manager user) {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 300);
        setTitle("Manager");

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        
        JButton btnManageCalendar = new JButton("Manage Calendar");
        btnManageCalendar.setBounds(150, 200, 150, 30);
        contentPane.add(btnManageCalendar);

        
        btnManageCalendar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
           
                ManageCalendarFrame calendarFrame = new ManageCalendarFrame(user);
                calendarFrame.setVisible(true);
                dispose(); 
            }
        });
    }
}
