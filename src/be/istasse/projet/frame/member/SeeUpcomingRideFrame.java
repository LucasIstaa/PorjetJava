package be.istasse.projet.frame.member;

import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.Locale.Category;
import be.istasse.projet.*;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.ListSelectionModel;
import javax.swing.border.EmptyBorder;

import be.istasse.projet.frame.Dashboard;
import be.istasse.projet.frame.manager.EditRideFrame;
import be.itasse.projet.Member;
import be.itasse.projet.Ride;

public class SeeUpcomingRideFrame extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JList<Ride> listRides;
	private DefaultListModel<Ride> model;
	
	public SeeUpcomingRideFrame(Member user) {
		setTitle("Manage Calendar");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 550, 450);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        contentPane.setLayout(null);
        setContentPane(contentPane);

        JLabel lblTitle = new JLabel("Upcoming rides");
        lblTitle.setFont(new Font("Tahoma", Font.BOLD, 20));
        lblTitle.setBounds(160, 10, 250, 30);
        contentPane.add(lblTitle);

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(40, 60, 450, 250);
        contentPane.add(scrollPane);

        model = new DefaultListModel<>();
        listRides = new JList<>(model);
        listRides.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        List<be.itasse.projet.Category> categories = user.getCategories();
        for(be.itasse.projet.Category c : categories) 
        {
        	
        	for (Ride r : c.getCalendar().getRides()) {
                if(!model.contains(r)) {model.addElement(r);}
        		
            }
        }
        scrollPane.setViewportView(listRides);


        JButton btnReserve = new JButton("Reserve Spot");
        btnReserve.setBounds(40, 330, 150, 30);
        contentPane.add(btnReserve);

        JButton btnBack = new JButton("Back");
        btnBack.setBounds(210, 330, 100, 30);
        contentPane.add(btnBack);

        
        btnReserve.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	Ride selected = listRides.getSelectedValue();
            	
            	if(selected==null) 
                {
                	JOptionPane.showMessageDialog(null, "No Ride selected");
                	
                }
                else 
                {
                	if(user.getBalance()<selected.getFee()) 
                	{
                		JOptionPane.showMessageDialog(null, "You don t have enough money for this reid");
                		return;
                	}
                	
                		GetInscriptedToFrame f = new GetInscriptedToFrame(user, selected);
                		f.setVisible(true);
                		dispose();
                }
            }
        });

        btnBack.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                DashboardMember f = new DashboardMember(user);
                f.setVisible(true);
            	dispose(); 
                
            }
        });
	}

}
