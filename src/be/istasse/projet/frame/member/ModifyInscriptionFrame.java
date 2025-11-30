package be.istasse.projet.frame.member;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import be.itasse.projet.Bike;
import be.itasse.projet.Inscription;
import be.itasse.projet.Member;

public class ModifyInscriptionFrame extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;

    public ModifyInscriptionFrame(Member user, Inscription ins) {

        setTitle("Modify Inscription");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 520, 450);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        contentPane.setLayout(null);
        setContentPane(contentPane);

        JLabel lblTitle = new JLabel("Modify Inscription");
        lblTitle.setFont(new Font("Tahoma", Font.BOLD, 22));
        lblTitle.setBounds(140, 10, 300, 40);
        contentPane.add(lblTitle);


        JLabel lblInfo = new JLabel("<html>" + ins.toString() + "</html>");
        lblInfo.setBounds(30, 60, 450, 60);
        contentPane.add(lblInfo);

 
        JCheckBox chkPassenger = new JCheckBox("Passenger");
        chkPassenger.setBounds(30, 140, 150, 25);
        contentPane.add(chkPassenger);

        JCheckBox chkDriver = new JCheckBox("Driver");
        chkDriver.setBounds(200, 140, 150, 25);
        contentPane.add(chkDriver);

        chkPassenger.setSelected(ins.getIsPassenger());
        chkDriver.setSelected(ins.getIsDriver());

        chkPassenger.addActionListener(e -> {
            if (chkPassenger.isSelected()) chkDriver.setSelected(false);
        });
        chkDriver.addActionListener(e -> {
            if (chkDriver.isSelected()) chkPassenger.setSelected(false);
        });

        JLabel lblBikes = new JLabel("Select a Bike:");
        lblBikes.setBounds(30, 180, 200, 20);
        contentPane.add(lblBikes);

        DefaultListModel<Bike> model = new DefaultListModel<>();
        JList<Bike> listBikes = new JList<>(model);
        listBikes.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        for(Bike b : user.getBikes()) 
        {
        	if (b.getType().equals(ins.getRide().getCalendar().getCategory().getClass().getSimpleName())) {
                model.addElement(b);
            }
        }


        listBikes.setSelectedValue(ins.getBikeUsed(), true);

        JScrollPane scrollPane = new JScrollPane(listBikes);
        scrollPane.setBounds(30, 210, 450, 120);
        contentPane.add(scrollPane);

        JButton btnBack = new JButton("Back");
        btnBack.setBounds(100, 350, 120, 30);
        contentPane.add(btnBack);

        JButton btnSubmit = new JButton("Submit");
        btnSubmit.setBounds(280, 350, 120, 30);
        contentPane.add(btnSubmit);

        btnBack.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ManageInscriptionFrame f  = new ManageInscriptionFrame(user);
                f.setVisible(true);
            	dispose(); 
                
            }
        });
        
        btnSubmit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                boolean driver = chkDriver.isSelected(); 
                boolean passenger = chkPassenger.isSelected();
                Bike b = listBikes.getSelectedValue();
                
                if(b==null) 
                {
                	JOptionPane.showMessageDialog(null, "No Bike selected");
                	return;
                }
                
                ins.setBikeUsed(b);
                ins.setIsDriver(driver);
                ins.setIsPassenger(passenger);
                
                if(ins.update()) 
                {
                	JOptionPane.showMessageDialog(null, "Inscription updated");
                	ManageInscriptionFrame f = new ManageInscriptionFrame(user);
                	f.setVisible(true);
                	dispose();
                	
                }
                else 
                {
                	JOptionPane.showMessageDialog(null, "An error occured");
                }
                
            }
        });

    }
}
