package be.istasse.projet.frame.treasurer;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import be.istasse.projet.frame.IndexFrame;
import be.itasse.projet.Treasurer;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DashboardTreasurerFrame extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;

    public DashboardTreasurerFrame(Treasurer user) {

        setTitle("Treasurer Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 350);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        contentPane.setLayout(null);
        setContentPane(contentPane);

        JLabel lblTitle = new JLabel("Treasurer Dashboard");
        lblTitle.setFont(new Font("Tahoma", Font.BOLD, 22));
        lblTitle.setBounds(90, 10, 300, 40);
        contentPane.add(lblTitle);

        JButton btnViewMembers = new JButton("View Members");
        btnViewMembers.setBounds(120, 70, 200, 35);
        contentPane.add(btnViewMembers);

        JButton btnAddBalance = new JButton("Add Balance To Member");
        btnAddBalance.setBounds(120, 120, 200, 35);
        contentPane.add(btnAddBalance);

        JButton btnManageFees = new JButton("Manage Monthly Fees");
        btnManageFees.setBounds(120, 170, 200, 35);
        contentPane.add(btnManageFees);

        JButton btnViewHistory = new JButton("View Payment History");
        btnViewHistory.setBounds(120, 220, 200, 35);
        contentPane.add(btnViewHistory);

        btnViewHistory.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		ViewHistoryFrame f = new ViewHistoryFrame(user);
        		f.setVisible(true);
        		dispose();
        	}
        	});
        
        btnViewMembers.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		ViewMembersFrame f = new ViewMembersFrame(user);
        		f.setVisible(true);
        		dispose();
        	}
        	});
        
        btnManageFees.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		ManageFeesFrame f = new ManageFeesFrame (user);
        		f.setVisible(true);
        		dispose();
        	}
        	});
        
        btnAddBalance.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		AddBalanceFrame f= new AddBalanceFrame(user);
        		f.setVisible(true);
        		dispose();
        	}
        	});
        
    }
}
