package be.istasse.projet.frame.treasurer;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import be.itasse.projet.Category;
import be.itasse.projet.Member;
import be.itasse.projet.Treasurer;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class ViewMembersFrame extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;

    public ViewMembersFrame(Treasurer user) {

        setTitle("View Members");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 600, 400);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        contentPane.setLayout(null);
        setContentPane(contentPane);

        JLabel lblTitle = new JLabel("Members Overview");
        lblTitle.setFont(new Font("Tahoma", Font.BOLD, 20));
        lblTitle.setBounds(200, 10, 250, 30);
        contentPane.add(lblTitle);

        String[] columns = {"ID", "Name", "Username", "Balance", "Categories"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);

        List<Member> members = user.getAllMembers();

        for (Member m : members) {
            
            String categories  = "";
            for(Category c : m.getCategories()) 
            {
            	categories += c.getClass().getSimpleName() + ", ";
            }
            
            model.addRow(new Object[]{m.getId(),m.getFirstname() + " " + m.getName(),m.getUsername(),m.getBalance(),categories});
        }
        
        JTable table = new JTable(model);
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBounds(20, 60, 550, 250);
        contentPane.add(scroll);

        JButton btnBack = new JButton("Back");
        btnBack.setBounds(240, 320, 100, 30);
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
