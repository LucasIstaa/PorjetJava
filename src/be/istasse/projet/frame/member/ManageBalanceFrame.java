package be.istasse.projet.frame.member;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

import be.itasse.projet.Member;

public class ManageBalanceFrame extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JLabel lblCurrentBalance;
    private JTextField txtAmount;

    public ManageBalanceFrame(Member user) {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 300);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        lblCurrentBalance = new JLabel("Current Balance: " + user.getBalance() + " €");
        lblCurrentBalance.setBounds(150, 30, 200, 25);
        contentPane.add(lblCurrentBalance);

        txtAmount = new JTextField();
        txtAmount.setBounds(150, 70, 150, 25);
        contentPane.add(txtAmount);

        JButton btnAdd = new JButton("Add");
        btnAdd.setBounds(240, 110, 80, 30);
        contentPane.add(btnAdd);

        JButton btnBack = new JButton("Back");
        btnBack.setBounds(150, 110, 80, 30);
        contentPane.add(btnBack);

        btnAdd.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
               try {
            	double amount =  Double.parseDouble(txtAmount.getText());
               
               if(amount<=0) 
               {
            	   JOptionPane.showMessageDialog(null, "Please enter a valid amount to add to your balance");
            	   return;
               }
               
              if( user.AddToBalance(amount)) 
              {
            	  ManageBalanceFrame f = new ManageBalanceFrame(user);
            	  f.setVisible(true);
            	  dispose();
            	  
              }
              else 
              {
            	  JOptionPane.showMessageDialog(null, "An error occured");
              }
             
            }
               catch(Exception ex) 
               {
            	   JOptionPane.showMessageDialog(null, "Please enter a double for amount");
               }
            }});

        btnBack.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	DashboardMember dbm = new DashboardMember(user);
            	dbm.setVisible(true);
            	dispose();
            }
        });
    }
}
