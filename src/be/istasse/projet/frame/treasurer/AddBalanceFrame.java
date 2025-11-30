package be.istasse.projet.frame.treasurer;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import be.itasse.projet.Member;
import be.itasse.projet.Treasurer;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AddBalanceFrame extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;

    public AddBalanceFrame(Treasurer user) {

        setTitle("Add Balance");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 400, 300);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        contentPane.setLayout(null);
        setContentPane(contentPane);

        JLabel lblTitle = new JLabel("Add Balance");
        lblTitle.setFont(new Font("Tahoma", Font.BOLD, 20));
        lblTitle.setBounds(130, 10, 200, 40);
        contentPane.add(lblTitle);

        JLabel lblMember = new JLabel("Select Member:");
        lblMember.setBounds(30, 70, 150, 25);
        contentPane.add(lblMember);

        JComboBox<Member> comboMembers = new JComboBox<>();
        comboMembers.setBounds(160, 70, 600, 25);
        contentPane.add(comboMembers);
        
        for(Member m : user.getAllMembers()) 
        {
        	comboMembers.addItem(m);
        }

        JLabel lblAmount = new JLabel("Amount:");
        lblAmount.setBounds(30, 120, 150, 25);
        contentPane.add(lblAmount);

        JTextField txtAmount = new JTextField();
        txtAmount.setBounds(160, 120, 200, 25);
        contentPane.add(txtAmount);

        JButton btnSubmit = new JButton("Submit");
        btnSubmit.setBounds(60, 180, 120, 30);
        contentPane.add(btnSubmit);

        JButton btnBack = new JButton("Back");
        btnBack.setBounds(210, 180, 120, 30);
        contentPane.add(btnBack);
        
        btnBack.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		DashboardTreasurerFrame f = new DashboardTreasurerFrame(user);
        		f.setVisible(true);
        		dispose();
        	}
        	});
        
        btnSubmit.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		double amount = 0;
        		Member m = (Member) comboMembers.getSelectedItem();
        		try 
        		{
        			amount =  Double.parseDouble(txtAmount.getText());
        			
        			if(amount<0) 
        			{
        				throw new Exception();
        			}
        		}
        		 catch(Exception ex) 
        		{
        			 	JOptionPane.showMessageDialog(null, "Enter a valid amount");
        			 	return;
        		}
        		
        		if(m.AddToBalance(amount)) 
        		{
        			JOptionPane.showMessageDialog(null, "Amount added");
        			AddBalanceFrame f = new AddBalanceFrame(user);
        			f.setVisible(true);
        			dispose();
        		}
        		else 
        		{
        			JOptionPane.showMessageDialog(null, "An error occured");
        		}
        	}
        	});
    }
}
