package be.istasse.projet.frame;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import be.itasse.projet.*;
import be.itasse.projet.Person;

public class Dashboard extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private Person user;
	

	/**
	 * Create the frame.
	 */
	public Dashboard(Person user) {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		
		if(user instanceof Member) {
		    this.user = (Member) user;
		}
		else if(user instanceof Manager) {
		    this.user = (Manager) user;
		}
		else if(user instanceof Treasurer) {
		    this.user = (Treasurer) user;
		}
	}

}
