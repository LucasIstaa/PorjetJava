package be.istasse.projet.frame;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import org.apache.commons.logging.Log;

import javax.swing.JLabel;
import javax.swing.JButton;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.SwingConstants;

public class IndexFrame extends JFrame {

    private JPanel contentPane;

 
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    IndexFrame frame = new IndexFrame();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

  
    public IndexFrame() {
        setTitle("Club Vélo - Index");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 320);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);


        JLabel lblTitle = new JLabel("Carpooling application");
        lblTitle.setFont(new Font("Tahoma", Font.BOLD, 20));
        lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitle.setBounds(30, 30, 370, 40);
        contentPane.add(lblTitle);


        JLabel lblSubtitle = new JLabel("Welcome !");
        lblSubtitle.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblSubtitle.setHorizontalAlignment(SwingConstants.CENTER);
        lblSubtitle.setBounds(30, 80, 370, 30);
        contentPane.add(lblSubtitle);


        JButton btnLogin = new JButton("Log In");
        btnLogin.setFont(new Font("Tahoma", Font.PLAIN, 14));
        btnLogin.setBounds(130, 140, 180, 35);
        contentPane.add(btnLogin);


        JButton btnCreate = new JButton("Create an account");
        btnCreate.setFont(new Font("Tahoma", Font.PLAIN, 14));
        btnCreate.setBounds(130, 190, 180, 35);
        contentPane.add(btnCreate);

        
        JLabel lblFooter = new JLabel("Club Vélo - 2025/2026");
        lblFooter.setHorizontalAlignment(SwingConstants.CENTER);
        lblFooter.setFont(new Font("Tahoma", Font.ITALIC, 12));
        lblFooter.setBounds(30, 240, 370, 20);
        contentPane.add(lblFooter);
        
        btnCreate.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		dispose();
        		AccountCreationFrame ac = new AccountCreationFrame();
        		ac.setVisible(true);
        	}
        	});
        
        btnLogin.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		dispose();
        		LoginFrame lf = new LoginFrame();
        		lf.setVisible(true);
        		
        	}});
    }
}