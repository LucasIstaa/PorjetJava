package be.istasse.projet.frame;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import be.itasse.projet.Person;
import be.itasse.projet.DAO.PersonDAO;
import be.itasse.projet.DAO.ProjetConnection;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.SwingConstants;

public class LoginFrame extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField txtUsername;
    private JPasswordField txtPassword;

    /**
     * Create the frame.
     */
    public LoginFrame() {
        setTitle("Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 430, 300);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblTitle = new JLabel("Se connecter");
        lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitle.setFont(new Font("Tahoma", Font.BOLD, 20));
        lblTitle.setBounds(50, 20, 300, 40);
        contentPane.add(lblTitle);

        JLabel lblUsername = new JLabel("Username:");
        lblUsername.setFont(new Font("Tahoma", Font.PLAIN, 14));
        lblUsername.setBounds(50, 90, 100, 20);
        contentPane.add(lblUsername);

        txtUsername = new JTextField();
        txtUsername.setBounds(150, 90, 200, 22);
        contentPane.add(txtUsername);

        JLabel lblPassword = new JLabel("Password:");
        lblPassword.setFont(new Font("Tahoma", Font.PLAIN, 14));
        lblPassword.setBounds(50, 130, 100, 20);
        contentPane.add(lblPassword);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(150, 130, 200, 22);
        contentPane.add(txtPassword);

        JButton btnLogin = new JButton("Login");
        btnLogin.setFont(new Font("Tahoma", Font.PLAIN, 14));
        btnLogin.setBounds(150, 180, 200, 30);
        contentPane.add(btnLogin);

        JButton btnBack = new JButton("Back");
        btnBack.setFont(new Font("Tahoma", Font.PLAIN, 14));
        btnBack.setBounds(50, 180, 80, 30);
        contentPane.add(btnBack);
        
        btnBack.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		dispose();
        		IndexFrame i = new IndexFrame();
        		i.setVisible(true);
        	}
        	});
        
        btnLogin.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		String username = txtUsername.getText();
        		String pwd =new String( txtPassword.getPassword());
        		
        		switch(Person.LogIn(username, pwd)) 
        		{
        			case -1:
        				JOptionPane.showMessageDialog(null, "No account was foud for this username");
        				break;
        			case 1:
        				Person p = Person.CreatePerson(username);
        				dispose();
        				Dashboard dash = new Dashboard(p);
        				dash.setVisible(true);
        				break;
        			case 0:
        				JOptionPane.showMessageDialog(null, "Wrong password");
        				break;
        				default:
        					System.out.println("Erreur dans Login frame switch");
        					break;
        		}
        		
        	}
        
        	});
    	}
    }
