package be.istasse.projet.frame.member;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import be.itasse.projet.*;

public class ManageFeeFrame extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	
	  public ManageFeeFrame(Member user) {

	        setTitle("Manage Fee");
	        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	        setBounds(100, 100, 600, 500);
	        contentPane = new JPanel();
	        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
	        contentPane.setLayout(null);
	        setContentPane(contentPane);

	 
	        JLabel lblInscription = new JLabel("Inscription Date : ");
	        lblInscription.setBounds(30, 30, 150, 20);
	        contentPane.add(lblInscription);

	        JLabel lblInscriptionValue = new JLabel(user.getInscriptionDate().toString());
	        lblInscriptionValue.setBounds(180, 30, 200, 20);
	        contentPane.add(lblInscriptionValue);

	    
	        JLabel lblNextPayment = new JLabel("Next Payment Date : ");
	        lblNextPayment.setBounds(30, 70, 150, 20);
	        contentPane.add(lblNextPayment);

	        LocalDate today = LocalDate.now();
	        LocalDate nextPayment = today.getDayOfMonth() > 28 ?
	                today.plusMonths(1).withDayOfMonth(28) :
	                today.withDayOfMonth(28);

	        JLabel lblNextPaymentValue = new JLabel(nextPayment.toString());
	        lblNextPaymentValue.setBounds(180, 70, 200, 20);
	        contentPane.add(lblNextPaymentValue);

	 
	        JLabel lblBalance = new JLabel("Current Balance : ");
	        lblBalance.setBounds(30, 110, 150, 20);
	        contentPane.add(lblBalance);

	        JLabel lblBalanceValue = new JLabel(user.getBalance() + " €");
	        lblBalanceValue.setBounds(180, 110, 150, 20);
	        contentPane.add(lblBalanceValue);

	     
	        JLabel lblChosenCat = new JLabel("Chosen Categories : ");
	        lblChosenCat.setBounds(30, 160, 150, 20);
	        contentPane.add(lblChosenCat);

	        List<String> chosenList = new ArrayList<>();
	        for (Category c : user.getCategories()) {
	            chosenList.add(c.getClass().getSimpleName());
	        }

	        JList<String> Chosen = new JList<>(chosenList.toArray(new String[0]));
	        JScrollPane scrollChosen = new JScrollPane(Chosen);
	        scrollChosen.setBounds(30, 190, 200, 150);
	        contentPane.add(scrollChosen);

	   
	        JLabel lblNotChosenCat = new JLabel("Other Categories : ");
	        lblNotChosenCat.setBounds(380, 160, 150, 20);
	        contentPane.add(lblNotChosenCat);

	        List<String> allCategories = List.of("Cross", "Downhill", "Trial", "RoadBike");
	        List<String> notChosenList = new ArrayList<>();

	        for (String cat : allCategories) {
	            if (!chosenList.contains(cat)) {
	                notChosenList.add(cat);
	            }
	        }

	        JList<String> NotChosen = new JList<>(notChosenList.toArray(new String[0]));
	        JScrollPane scrollNotChosen = new JScrollPane(NotChosen);
	        scrollNotChosen.setBounds(380, 190, 200, 150);
	        contentPane.add(scrollNotChosen);

	     
	        JButton btnAdd = new JButton("Add >>");
	        btnAdd.setBounds(240, 230, 130, 25);
	        contentPane.add(btnAdd);

	        JButton btnDelete = new JButton("<< Remove");
	        btnDelete.setBounds(240, 270, 130, 25);
	        contentPane.add(btnDelete);

	        JButton btnBack = new JButton("Back");
	        btnBack.setBounds(30, 370, 100, 30);
	        contentPane.add(btnBack);

	
	        btnBack.addActionListener(new ActionListener() {
	        	public void actionPerformed(ActionEvent e) {
	        		DashboardMember dm = new DashboardMember(user);
	        		dm.setVisible(true);
	        		dispose();
	        		
	        	}});
	        
	        btnAdd.addActionListener(new ActionListener() {
	        	public void actionPerformed(ActionEvent e) {
	        		List<String> choiceAdd = NotChosen.getSelectedValuesList();
	        		List<Category> categories = new ArrayList<Category>();
	        		
	        		if(choiceAdd.isEmpty()) 
	        		{
	        			JOptionPane.showMessageDialog(null, "No category selected");
	        			return;
	        		}
	        		
	        		for(String st : choiceAdd)
	        		{
	        			switch(st) 
		        		{
		        		case "Cross":
		        			categories.add(new Cross());
		        			break;
		        		case "Downhill":
		        			categories.add(new Downhill());
		        			break;
		        		case "Trial":
		        			categories.add(new Trial());
		        			break;
		        		case "RoadBike":
		        			categories.add(new RoadBike());
		        			break;
		        		}
	        		}
	        		
	        		for(Category c : categories) 
	        		{
	        			user.addCategory(c);
	        		}
	        		
	        		if(user.RegisterCategory()) 
	        		{
	        			
	        			ManageFeeFrame mf = new ManageFeeFrame(user);
	        			mf.setVisible(true);
	        			dispose();
	        		} 
	        		else 
	        		{
	        			JOptionPane.showMessageDialog(null, "An error occured");
	        		}
	        		
	        		
	        	}});
	        
	        btnDelete.addActionListener(new ActionListener() {
	        	public void actionPerformed(ActionEvent e) {
	        		List<String> delete = Chosen.getSelectedValuesList();
	        		List<Category> categories = new ArrayList<Category>();
	        		
	        		if(delete.isEmpty()) 
	        		{
	        			JOptionPane.showMessageDialog(null, "No category selected");
	        			return;
	        		}
	        		
	        		for(String st : delete)
	        		{
	        			switch(st) 
		        		{
		        		case "Cross":
		        			categories.add(new Cross());
		        			break;
		        		case "Downhill":
		        			categories.add(new Downhill());
		        			break;
		        		case "Trial":
		        			categories.add(new Trial());
		        			break;
		        		case "RoadBike":
		        			categories.add(new RoadBike());
		        			break;
		        		}
	        		}
	        		
	        		
	        		if(user.DeleteCategory(categories)) 
	        		{
	        			for(Category c : categories) 
		        		{
		        			user.removeCategory(c);
		        		}
	        			ManageFeeFrame mf = new ManageFeeFrame(user);
	        			mf.setVisible(true);
	        			dispose();
	        		} 
	        		else 
	        		{
	        			JOptionPane.showMessageDialog(null, "An error occured");
	        		}
	        		
	        		
	        	}});
	    }
	  }



