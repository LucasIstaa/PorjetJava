package be.istasse.projet.frame.treasurer;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import be.itasse.projet.Treasurer;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ViewHistoryFrame extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;

    public ViewHistoryFrame(Treasurer user) {

        setTitle("Payment History");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 600, 400);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        contentPane.setLayout(null);
        setContentPane(contentPane);

        JLabel lblTitle = new JLabel("Payment History");
        lblTitle.setFont(new Font("Tahoma", Font.BOLD, 20));
        lblTitle.setBounds(200, 10, 300, 30);
        contentPane.add(lblTitle);

        JLabel lblMember = new JLabel("Select Member:");
        lblMember.setBounds(20, 60, 150, 25);
        contentPane.add(lblMember);

        JComboBox<String> comboMembers = new JComboBox<>();
        comboMembers.setBounds(130, 60, 200, 25);
        contentPane.add(comboMembers);

        String[] cols = {"Date", "Amount", "Description"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);

        JTable table = new JTable(model);
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBounds(20, 100, 550, 220);
        contentPane.add(scroll);

        JButton btnBack = new JButton("Back");
        btnBack.setBounds(240, 330, 120, 30);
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
