package be.istasse.projet.frame.member;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.DefaultListModel;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import be.itasse.projet.Bike;
import be.itasse.projet.Inscription;
import be.itasse.projet.Member;
import be.itasse.projet.Ride;

public class GetInscriptedToFrame extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;

    public GetInscriptedToFrame(Member user, Ride ride) {

        setTitle("Ride Inscription");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 500, 400);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        contentPane.setLayout(null);
        setContentPane(contentPane);

        JLabel lblTitle = new JLabel("Ride Information");
        lblTitle.setFont(new Font("Tahoma", Font.BOLD, 20));
        lblTitle.setBounds(150, 10, 250, 30);
        contentPane.add(lblTitle);

        JLabel lblRideInfo = new JLabel(ride.toString());
        lblRideInfo.setBounds(30, 60, 420, 60);
        contentPane.add(lblRideInfo);

        JCheckBox chkPassenger = new JCheckBox("Passenger");
        chkPassenger.setBounds(30, 140, 150, 25);
        contentPane.add(chkPassenger);

        JCheckBox chkDriver = new JCheckBox("Driver");
        chkDriver.setBounds(200, 140, 150, 25);
        contentPane.add(chkDriver);


        chkPassenger.addActionListener(e -> {
            if (chkPassenger.isSelected()) chkDriver.setSelected(false);
        });

        chkDriver.addActionListener(e -> {
            if (chkDriver.isSelected()) chkPassenger.setSelected(false);
        });

  
        JLabel lblBikes = new JLabel("Choose a Bike:");
        lblBikes.setBounds(30, 175, 200, 20);
        contentPane.add(lblBikes);

        DefaultListModel<Bike> model = new DefaultListModel<>();
        JList<Bike> listBikes = new JList<>(model);
        for(Bike b : user.getBikes()) 
        {
        	if (b.getType().equals(ride.getCalendar().getCategory().getClass().getSimpleName())) {
                model.addElement(b);
            }
        }
        listBikes.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scrollPane = new JScrollPane(listBikes);
        scrollPane.setBounds(30, 200, 420, 80);
        contentPane.add(scrollPane);

        JButton btnBack = new JButton("Back");
        btnBack.setBounds(100, 300, 100, 30);
        contentPane.add(btnBack);
        btnBack.addActionListener(e -> dispose());

        JButton btnSubmit = new JButton("Submit");
        btnSubmit.setBounds(260, 300, 100, 30);
        contentPane.add(btnSubmit);

        btnBack.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                SeeUpcomingRideFrame f = new SeeUpcomingRideFrame(user);
                f.setVisible(true);
            	dispose(); 
                
            }
        });
        
        btnSubmit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Bike b = listBikes.getSelectedValue();
                boolean isPassenger = chkPassenger.isSelected();
                boolean isDriver = chkDriver.isSelected();
                boolean hasbike = true;
                if(b==null) 
                {
                	hasbike = false;
                }
                
                Inscription ins = new Inscription(isPassenger, isDriver, ride, user,b);
                
                if(ins.Create()) 
                {
                	JOptionPane.showMessageDialog(null, "Inscription succesfull");
                	user.SubstractToBalance(ride.getFee());
                	SeeUpcomingRideFrame f = new SeeUpcomingRideFrame(user);
                	f.setVisible(true);
                	dispose();
                }
                else 
                {
                	JOptionPane.showMessageDialog(null, "An error occured or you are already registered for this ride");
                }
            }
        });
    }
}
