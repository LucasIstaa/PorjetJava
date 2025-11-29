package be.istasse.projet.frame.member;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import be.istasse.projet.frame.Dashboard;
import be.itasse.projet.*;

public class AddBikeFrame extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;

    public AddBikeFrame(Member user) {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 300);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        String[] categories = {
                "VTT - Downhill",
                "VTT - Cross",
                "VTT - Trial",
                "RoadBike"
        };

        
        JLabel lblBikeTitle = new JLabel("Bike Information:");
        lblBikeTitle.setFont(lblBikeTitle.getFont().deriveFont(20f));
        lblBikeTitle.setBounds(150, 20, 170, 20);
        contentPane.add(lblBikeTitle);

        JLabel lblBikeWeight = new JLabel("Weight (kg):");
        lblBikeWeight.setBounds(50, 60, 100, 20);
        contentPane.add(lblBikeWeight);

        JTextField txtBikeWeight = new JTextField();
        txtBikeWeight.setBounds(160, 60, 200, 20);
        contentPane.add(txtBikeWeight);

        JLabel lblBikeLength = new JLabel("Length (cm):");
        lblBikeLength.setBounds(50, 100, 100, 20);
        contentPane.add(lblBikeLength);

        JTextField txtBikeLength = new JTextField();
        txtBikeLength.setBounds(160, 100, 200, 20);
        contentPane.add(txtBikeLength);

        JLabel lblBikeType = new JLabel("Bike Type:");
        lblBikeType.setBounds(50, 140, 100, 20);
        contentPane.add(lblBikeType);

        JComboBox<String> comboBikeType = new JComboBox<>(categories);
        comboBikeType.setBounds(160, 140, 200, 20);
        contentPane.add(comboBikeType);

        JButton btnCreate = new JButton("Create Bike");
        btnCreate.setBounds(160, 180, 200, 30);
        contentPane.add(btnCreate);

        
        JButton btnBack = new JButton("Back");
        btnBack.setBounds(160, 220, 200, 30);
        contentPane.add(btnBack);

        
        btnBack.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Dashboard d = new Dashboard();
                d.open(user);
            	dispose(); 
                
            }
        });
        
        btnCreate.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	for(Bike bi : user.getBikes()) 
    		    {
    		    	System.out.println(bi.toString());
    		    }
            	try {
            	String choiceBikeCategory = (String) comboBikeType.getSelectedItem();
            	double weight = Double.parseDouble(txtBikeWeight.getText());
    		    double length = Double.parseDouble(txtBikeLength.getText());
    		    Category bikec = null;
    		    
    		    
    		    
    		    switch(choiceBikeCategory) 
    		    {
		            case "VTT - Downhill":
		                bikec = new Downhill();
		                break;

		            case "VTT - Cross":
		                bikec = new Cross();
		                break;

		            case "VTT - Trial":
		                bikec = new Trial();
		                break;

		            case "RoadBike":
		                bikec = new RoadBike();
		                break;
    		    }
    		    
    		    Bike b = new Bike(bikec,weight, length);
    		    b.setOwner(user);
    		    
    		    if(user.addBike(b)) 
    		    {
    		    	b.CreateBike();
    		    	JOptionPane.showMessageDialog(null, "Bike created");
    		    }
    		    else 
    		    {
    		    	JOptionPane.showMessageDialog(null, "Bike already exist for this user");
    		    }
            	}
            	catch(NullPointerException ex) 
        		{
        			JOptionPane.showMessageDialog(null, "Please fill all the input field");
        		}
        		catch(Exception exc) 
        		{
        			JOptionPane.showMessageDialog(null, "Please enter valid bike informations");
        		}
            }
        });
    }

}
