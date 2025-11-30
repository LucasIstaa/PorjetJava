package be.istasse.projet.frame.treasurer;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import be.itasse.projet.Treasurer;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ManageFeesFrame extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;

    public ManageFeesFrame(Treasurer user) {

        setTitle("Manage Monthly Fees");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 650, 450);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        contentPane.setLayout(null);
        setContentPane(contentPane);

        JLabel lblTitle = new JLabel("Monthly Fees Management");
        lblTitle.setFont(new Font("Tahoma", Font.BOLD, 20));
        lblTitle.setBounds(170, 10, 400, 40);
        contentPane.add(lblTitle);

        String[] columns = {"Member", "Categories", "Balance", "Next Payment"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);

        JTable table = new JTable(model);
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBounds(20, 60, 600, 250);
        contentPane.add(scroll);

        JButton btnCharge = new JButton("Charge Fee");
        btnCharge.setBounds(140, 330, 150, 30);
        contentPane.add(btnCharge);

        JButton btnBack = new JButton("Back");
        btnBack.setBounds(330, 330, 150, 30);
        contentPane.add(btnBack);
        
        btnBack.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		DashboardTreasurerFrame f = new DashboardTreasurerFrame(user);
        		f.setVisible(true);
        		dispose();
        	}
        	});
    }
}
