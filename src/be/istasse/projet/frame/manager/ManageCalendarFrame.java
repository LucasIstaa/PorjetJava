package be.istasse.projet.frame.manager;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import be.itasse.projet.Manager;
import be.itasse.projet.Ride;
import be.itasse.projet.DAO.ProjetConnection;

import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.ListSelectionModel;
import javax.swing.JButton;
import javax.swing.DefaultListModel;

import java.awt.Font;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.awt.event.ActionEvent;

public class ManageCalendarFrame extends JFrame {

    private static final long serialVersionUID = 1L;

    private JPanel contentPane;
    private JList<Ride> listRides;
    private DefaultListModel<Ride> model;

    public ManageCalendarFrame(Manager user) {

        setTitle("Manage Calendar");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 550, 450);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        contentPane.setLayout(null);
        setContentPane(contentPane);

        JLabel lblTitle = new JLabel("Rides for " +user.getCategory().getClass().getSimpleName());
        lblTitle.setFont(new Font("Tahoma", Font.BOLD, 20));
        lblTitle.setBounds(160, 10, 250, 30);
        contentPane.add(lblTitle);

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(40, 60, 450, 250);
        contentPane.add(scrollPane);

        model = new DefaultListModel<>();
        listRides = new JList<>(model);
        listRides.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        List<Ride> rides = user.getCategory().getCalendar().getRides();
        for(Ride r : rides) 
        {
        	model.addElement(r);
        }
        scrollPane.setViewportView(listRides);


        JButton btnAdd = new JButton("Add Ride");
        btnAdd.setBounds(40, 330, 110, 30);
        contentPane.add(btnAdd);

        JButton btnEdit = new JButton("Edit Ride");
        btnEdit.setBounds(170, 330, 110, 30);
        contentPane.add(btnEdit);

        JButton btnDelete = new JButton("Delete Ride");
        btnDelete.setBounds(300, 330, 110, 30);
        contentPane.add(btnDelete);

        JButton btnBack = new JButton("Back");
        btnBack.setBounds(430, 330, 80, 30);
        contentPane.add(btnBack);

        btnAdd.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                AddRideFrame af = new AddRideFrame(user);
                af.setVisible(true);
                dispose();
            }
        });

        btnEdit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	Ride selected = listRides.getSelectedValue();
            	
            	if(selected==null) 
                {
                	JOptionPane.showMessageDialog(null, "No Ride selected");
                	
                }
                else 
                {
                		EditRideFrame f = new EditRideFrame(user, selected);
                		f.setVisible(true);
                		dispose();
                }
            }
        });

        btnDelete.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	  Ride selected = listRides.getSelectedValue();
                  int i = listRides.getSelectedIndex();
                  
                  if(selected==null) 
                  {
                  	JOptionPane.showMessageDialog(null, "No Ride selected");
                  	
                  }
                  else 
                  {
                  		if(selected.Delete()) 
                  		{
                  			model.remove(i);
                  		}       	
                  }
                  ManageCalendarFrame f = new ManageCalendarFrame(user);
                  f.setVisible(true);
                  dispose();
                  
            }
        });

        btnBack.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                DashboardManagerFrame d = new DashboardManagerFrame(user);
                d.setVisible(true);
            	dispose(); 
            }
        });
    }
}
