package be.istasse.projet.frame;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import be.itasse.projet.Member;
import be.itasse.projet.Vehicle;
import be.itasse.projet.DAO.MemberDAO;
import be.itasse.projet.DAO.ProjetConnection;

public class AddVehicleFrame extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	public AddVehicleFrame(Member user) {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		 contentPane.setLayout(null);
		
		 JLabel lblTitle = new JLabel("Current Vehicle");
		 lblTitle.setBounds(170, 10, 200, 30);
	     lblTitle.setFont(lblTitle.getFont().deriveFont(20f));
	     contentPane.add(lblTitle);
		 
        JLabel lblBrand = new JLabel("Marque :");
        lblBrand.setBounds(50, 50, 120, 20);
        contentPane.add(lblBrand);

        JLabel lblSeats = new JLabel("Places passagers :");
        lblSeats.setBounds(50, 110, 150, 20);
        contentPane.add(lblSeats);

        JLabel lblBikeNumber = new JLabel("Places vélos :");
        lblBikeNumber.setBounds(50, 170, 150, 20);
        contentPane.add(lblBikeNumber);

        JTextField txtBrand = new JTextField();
        txtBrand.setBounds(200, 50, 150, 20);
        contentPane.add(txtBrand);

        JTextField txtSeats = new JTextField();
        txtSeats.setBounds(200, 110, 150, 20);
        contentPane.add(txtSeats);

        JTextField txtBikeNumber = new JTextField();
        txtBikeNumber.setBounds(200, 170, 150, 20);
        contentPane.add(txtBikeNumber);
		
        JButton btnBack = new JButton("Back");
        btnBack.setBounds(30, 320, 100, 30);
        contentPane.add(btnBack);


        JButton btnDelete = new JButton("Delete Vehicle");
        btnDelete.setBounds(160, 320, 150, 30);
        contentPane.add(btnDelete);


        JButton btnAdd = new JButton("Add Vehicle");
        btnAdd.setBounds(330, 320, 120, 30);
        contentPane.add(btnAdd);
        
		//code
        
        btnBack.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		dispose();
        		DashboardMember dbm = new DashboardMember(user);
        		dbm.setVisible(true);
        		
        	}});
		
		if(user.getVehicleDataBase()) 
		{
			
			txtBrand.setText(user.getVehicle().getBrand());
			txtSeats.setText(String.valueOf(user.getVehicle().getSeatNumber()));
			txtBikeNumber.setText(String.valueOf(user.getVehicle().getBikeSpotNumber()));
			
			
			btnDelete.addActionListener(new ActionListener() {
	        	public void actionPerformed(ActionEvent e) {
	        		if(user.getVehicle().delete()) 
	        		{
	        			dispose();
	        			AddVehicleFrame avf = new AddVehicleFrame(user);
	        			avf.setVisible(true);
	        		}
	        		else 
	        		{
	        			JOptionPane.showMessageDialog(null, "An error occured");
	        		}
	        		
	        	}});
			
			btnAdd.addActionListener(new ActionListener() {
	        	public void actionPerformed(ActionEvent e) {
	        		JOptionPane.showMessageDialog(null, "You already have a vehicle registered");
	        		
	        	}});
			
			
		}
		else 
		{
			txtBrand.setText("No vehicle registered");
			txtSeats.setText("No vehicle registered");
			txtBikeNumber.setText("No vehicle registered");
			
			btnDelete.addActionListener(new ActionListener() {
	        	public void actionPerformed(ActionEvent e) {
	        		JOptionPane.showMessageDialog(null, "You have no vehicle registered");
	        		
	        	}});
			
			btnAdd.addActionListener(new ActionListener() {
	        	public void actionPerformed(ActionEvent e) {
	        		try {
		        		String brand = txtBrand.getText();
		        		int seatnumber = Integer.parseInt(txtSeats.getText());
		        		int bikespot = Integer.parseInt(txtBikeNumber.getText());
		        		
		        		if(brand.isBlank() || seatnumber <0 || bikespot<0 || brand.equals("No vehicle registered")) 
		        		{
		        			JOptionPane.showMessageDialog(null, "Fill the text field");
		        			return;
		        		}
		        		
		        		Vehicle v = new Vehicle(user, seatnumber, bikespot, brand, bikespot);
		        		if(v.Create(user)) 
		        		{
		        			dispose();
		        			AddVehicleFrame avf = new AddVehicleFrame(user);
		        			
		        			avf.setVisible(true);
		        		}
		        		else 
		        		{
		        			JOptionPane.showMessageDialog(null, "An error occured");
		        		}
		        		
	        		}
	        		catch(NumberFormatException ex) 
	        		{
	        			JOptionPane.showMessageDialog(null, "Enter valid seat and bike number");
	        		}
	        		
	        	}});
		}
	}
	
	

}
