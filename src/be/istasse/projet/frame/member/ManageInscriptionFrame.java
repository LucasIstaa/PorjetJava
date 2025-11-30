package be.istasse.projet.frame.member;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.DefaultListModel;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import be.itasse.projet.Member;
import be.itasse.projet.Inscription; // si tu as cette classe

public class ManageInscriptionFrame extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;

    public ManageInscriptionFrame(Member user) {

        setTitle("Manage Inscriptions");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 500, 400);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        contentPane.setLayout(null);
        setContentPane(contentPane);

        
        JLabel lblTitle = new JLabel("Your Inscriptions");
        lblTitle.setFont(new Font("Tahoma", Font.BOLD, 22));
        lblTitle.setBounds(150, 10, 250, 40);
        contentPane.add(lblTitle);
        
        DefaultListModel<Inscription> model = new DefaultListModel<>();
        JList<Inscription> listInscriptions = new JList<>(model);

        for(Inscription i : user.getInscriptions()) 
        {
        	model.addElement(i);
        }
        
        JScrollPane scrollPane = new JScrollPane(listInscriptions);
        scrollPane.setBounds(30, 70, 430, 200);
        contentPane.add(scrollPane);

        JButton btnBack = new JButton("Back");
        btnBack.setBounds(50, 300, 100, 30);
        contentPane.add(btnBack);
       

        JButton btnModify = new JButton("Modify");
        btnModify.setBounds(190, 300, 100, 30);
        contentPane.add(btnModify);

        JButton btnDelete = new JButton("Delete");
        btnDelete.setBounds(330, 300, 100, 30);
        contentPane.add(btnDelete);
        
        
        btnBack.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                DashboardMember f = new DashboardMember(user);
                f.setVisible(true);
            	dispose(); 
                
            }
        });
        
        btnDelete.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Inscription i = listInscriptions.getSelectedValue();

                if(i == null) 
                {
                	JOptionPane.showMessageDialog(null, "No Inscription selected");
                	return;
                }
                
                System.out.println(i.getId());
                
                if(i.Delete()) 
                {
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
        
        btnModify.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	Inscription i = listInscriptions.getSelectedValue();
            	
            	if(i==null) 
            	{
            		JOptionPane.showMessageDialog(null, "No Inscription selected");
            		return;
            	}
            	
                ModifyInscriptionFrame f = new ModifyInscriptionFrame(user,i);
                f.setVisible(true);
            	dispose(); 
                
            }
        });
    }
}
