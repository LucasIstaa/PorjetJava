package be.istasse.projet.frame;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import be.istasse.projet.frame.member.*;
import be.istasse.projet.frame.treasurer.DashboardTreasurerFrame;

import be.istasse.projet.frame.manager.*;
import be.itasse.projet.*;

public class Dashboard extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;

    public Dashboard() {
    }	
    
    public static void open(Person user) {
        if (user instanceof Member) 
        {
        	DashboardMember dm = new DashboardMember((Member)user);
        	dm.setVisible(true);
            
        } else if (user instanceof Manager) {
        	DashboardManagerFrame dm = new DashboardManagerFrame((Manager) user);
        	dm.setVisible(true);
        } else if (user instanceof Treasurer) {
        		DashboardTreasurerFrame f = new DashboardTreasurerFrame((Treasurer)user);
        		f.setVisible(true);
        }
    }

}
