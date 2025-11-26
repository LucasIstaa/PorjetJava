package be.istasse.projet.frame;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import be.itasse.projet.*;

import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JComboBox;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.awt.event.ActionEvent;

public class AccountCreationFrame extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField txtLastname;
    private JTextField txtFirstname;
    private JTextField txtPhone;
    private JTextField txtUsername;
    private JPasswordField txtPassword;

   
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    AccountCreationFrame frame = new AccountCreationFrame();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public AccountCreationFrame() {
        setTitle("Account Creation");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 480, 380);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblLastname = new JLabel("Last name:");
        lblLastname.setBounds(30, 30, 100, 20);
        contentPane.add(lblLastname);

        txtLastname = new JTextField();
        txtLastname.setBounds(150, 30, 200, 20);
        contentPane.add(txtLastname);

        JLabel lblFirstname = new JLabel("First name:");
        lblFirstname.setBounds(30, 70, 100, 20);
        contentPane.add(lblFirstname);

        txtFirstname = new JTextField();
        txtFirstname.setBounds(150, 70, 200, 20);
        contentPane.add(txtFirstname);

        JLabel lblPhone = new JLabel("Phone number:");
        lblPhone.setBounds(30, 110, 100, 20);
        contentPane.add(lblPhone);

        txtPhone = new JTextField();
        txtPhone.setBounds(150, 110, 200, 20);
        contentPane.add(txtPhone);

        JLabel lblUsername = new JLabel("Username:");
        lblUsername.setBounds(30, 150, 100, 20);
        contentPane.add(lblUsername);

        txtUsername = new JTextField();
        txtUsername.setBounds(150, 150, 200, 20);
        contentPane.add(txtUsername);

        JLabel lblPassword = new JLabel("Password:");
        lblPassword.setBounds(30, 190, 100, 20);
        contentPane.add(lblPassword);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(150, 190, 200, 20);
        contentPane.add(txtPassword);

        JLabel lblCategory = new JLabel("Categories:");
        lblCategory.setBounds(30, 230, 150, 20);
        contentPane.add(lblCategory);

        String[] categories = {
            "VTT - Downhill",
            "VTT - Cross",
            "VTT - Trial",
            "RoadBike"
        };

        JList<String> listCategories = new JList<>(categories);
        listCategories.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);

        JScrollPane scrollPane = new JScrollPane(listCategories);
        scrollPane.setBounds(150, 230, 200, 80);
        contentPane.add(scrollPane);
        
        JLabel lblBikeTitle = new JLabel("Bike Information:");
        lblBikeTitle.setBounds(30, 320, 150, 20);
        contentPane.add(lblBikeTitle);

        JLabel lblBikeWeight = new JLabel("Weight (kg):");
        lblBikeWeight.setBounds(30, 350, 100, 20);
        contentPane.add(lblBikeWeight);

        JTextField txtBikeWeight = new JTextField();
        txtBikeWeight.setBounds(150, 350, 200, 20);
        contentPane.add(txtBikeWeight);

        JLabel lblBikeLength = new JLabel("Length (cm):");
        lblBikeLength.setBounds(30, 380, 100, 20);
        contentPane.add(lblBikeLength);

        JTextField txtBikeLength = new JTextField();
        txtBikeLength.setBounds(150, 380, 200, 20);
        contentPane.add(txtBikeLength);

        JLabel lblBikeType = new JLabel("Bike Type:");
        lblBikeType.setBounds(30, 410, 100, 20);
        contentPane.add(lblBikeType);

        JComboBox<String> comboBikeType = new JComboBox<>(categories);
        comboBikeType.setBounds(150, 410, 200, 20);
        contentPane.add(comboBikeType);

        JButton btnCreate = new JButton("Create Account");
        btnCreate.setBounds(150, 450, 200, 30);
        contentPane.add(btnCreate);
        btnCreate.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		
	        		try 
	        		{
	        			String ln = txtLastname.getText();
	        		    String fn = txtFirstname.getText();
	        		    String phone = txtPhone.getText();
	        		    String pwd = new String(txtPassword.getPassword());
	        		    String un = txtUsername.getText();
	        		    List<String> categories = listCategories.getSelectedValuesList();
	        		    Calendar cal = new Calendar();
	        		    double weight = Double.parseDouble(txtBikeWeight.getText());
	        		    double lenght = Double.parseDouble(txtBikeLength.getText());
	        		    String choiceBikeCategory = (String) comboBikeType.getSelectedItem();
	        		    

	        		    if( weight == 0 || lenght == 0 || choiceBikeCategory.isEmpty()) 
	        		    {
	        		    	throw new Exception();
	        		    }
	        		    
	        		    if (ln.isEmpty() || fn.isEmpty() || phone.isEmpty() || pwd.isEmpty() || un.isEmpty() || categories.isEmpty()) {
	        		        throw new NullPointerException();
	        		    }

	        		    List<Category> ca = new ArrayList<>();
	        		    Category bikec = null;
	        		    
	        		    
	        		    for (String cat : categories) 
	        		    {
	        		        switch (cat) 
	        		        {
	        		            case "VTT - Downhill":
	        		                ca.add(new Downhill(cal));
	        		                break;

	        		            case "VTT - Cross":
	        		                ca.add(new Cross(cal));
	        		                break;

	        		            case "VTT - Trial":
	        		                ca.add(new Trial(cal));
	        		                break;

	        		            case "RoadBike":
	        		                ca.add(new RoadBike(cal));
	        		                break;
	        		        }
	        		    }
	        		    
	        		    switch(choiceBikeCategory) 
	        		    {
	    		            case "VTT - Downhill":
	    		                bikec = new Downhill(cal);
	    		                break;
	
	    		            case "VTT - Cross":
	    		                bikec = new Cross(cal);
	    		                break;
	
	    		            case "VTT - Trial":
	    		                bikec = new Trial(cal);
	    		                break;
	
	    		            case "RoadBike":
	    		                bikec = new RoadBike(cal);
	    		                break;
	        		    }
	        		    
	        		    Bike b = new Bike(bikec,weight,lenght); 
	        		    
	        		    Member m = new Member(ln, fn, phone, pwd, un, ca, b);
	        		    
	        		    if(m.AccountExist()) 
	        		    {
	        		    	JOptionPane.showMessageDialog(null, "An account using this last and firstname already exist");
	        		   
	        		    }
	        		    else if(m.UsernameExist(m)) 
	        		    {
	        		    	JOptionPane.showMessageDialog(null, "This username is already in use");
	        		    	
	        		    }
	        		    else 
	        		    {
	        		    	m.CreateAccount(m);
	        		    	JOptionPane.showMessageDialog(null, "Account created successfully");
	        		    	dispose();
	        		    	IndexFrame i = new IndexFrame();
	        		    	i.setVisible(true);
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
