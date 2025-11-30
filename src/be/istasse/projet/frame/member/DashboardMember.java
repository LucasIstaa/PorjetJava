package be.istasse.projet.frame.member;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import be.istasse.projet.frame.LoginFrame;
import be.itasse.projet.Member;

public class DashboardMember extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;

    public DashboardMember(Member user) {
    	if(user.getBalance()<0 ) 
        {
        	JOptionPane.showMessageDialog(null, "Please immediatly contact the treasurer, you owe " + Math.abs(user.getBalance()));
        	LoginFrame f = new LoginFrame();
        	f.setVisible(true);
        	dispose();
        	return;
        }
    	
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 500, 400);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        setContentPane(contentPane);
        contentPane.setLayout(null);
        
        JLabel lblTitle = new JLabel("Hello " + user.getName());
        lblTitle.setFont(lblTitle.getFont().deriveFont(20f));
        lblTitle.setBounds(180, 10, 200, 30); 
        contentPane.add(lblTitle);

        JButton btnAddBike = new JButton("Add Bike");
        btnAddBike.setBounds(150, 50, 200, 30);
        contentPane.add(btnAddBike);


        JButton btnAddVehicle = new JButton("Manage Vehicle");
        btnAddVehicle.setBounds(150, 100, 200, 30);
        contentPane.add(btnAddVehicle);


        JButton btnSeeRide = new JButton("See Upcoming Ride");
        btnSeeRide.setBounds(150, 150, 200, 30);
        contentPane.add(btnSeeRide);


        JButton btnAddBalance = new JButton("Add to Balance");
        btnAddBalance.setBounds(150, 200, 200, 30);
        contentPane.add(btnAddBalance);


        JButton btnManageInscriptions = new JButton("Manage Inscriptions");
        btnManageInscriptions.setBounds(150, 250, 200, 30);
        contentPane.add(btnManageInscriptions);
        
        JButton btnManageFee = new JButton("Modify Subscription");
        btnManageFee.setBounds(150, 300, 200, 30);
        contentPane.add(btnManageFee);
        
        
        
        
        btnAddBike.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		AddBikeFrame abf = new AddBikeFrame(user);
        		abf.setVisible(true);
        		dispose();
        		
        	}});
        
        btnAddVehicle.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		AddVehicleFrame av = new AddVehicleFrame(user);
        		av.setVisible(true);
        		dispose();
        		
        	}});
        
        btnAddBalance.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		ManageBalanceFrame mbf = new ManageBalanceFrame(user);
        		mbf.setVisible(true);
        		dispose();
        		
        	}});
        
        btnManageFee.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		ManageFeeFrame mf = new ManageFeeFrame(user);
        		mf.setVisible(true);
        		dispose();
        		
        	}});
        
        btnSeeRide.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		SeeUpcomingRideFrame f = new SeeUpcomingRideFrame(user);
        		f.setVisible(true);
        		dispose();
        		
        	}});
        
        btnManageInscriptions.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		ManageInscriptionFrame f = new ManageInscriptionFrame(user);
        		f.setVisible(true);
        		dispose();
        		
        	}});
    }

    
}
