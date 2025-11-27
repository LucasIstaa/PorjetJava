package be.istasse.projet.frame;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import be.istasse.projet.frame.member.DashboardMember;
import be.itasse.projet.*;

public class Dashboard extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;

    public Dashboard() {
    }	
    
    public static void open(Person user) {
        if (user instanceof Member) {
            new DashboardMember((Member) user).setVisible(true);
        } else if (user instanceof Manager) {
    
        } else if (user instanceof Treasurer) {
    
        }
    }

}
