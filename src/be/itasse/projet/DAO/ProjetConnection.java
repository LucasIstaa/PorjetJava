package be.itasse.projet.DAO;

import java.sql.*;

import javax.swing.JOptionPane;


public class ProjetConnection {
private static Connection instance = null;

private ProjetConnection(){
try{
Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
String url = "jdbc:ucanaccess://./Projet.accdb";
instance = DriverManager.getConnection(url);
}
catch(ClassNotFoundException ex){
JOptionPane.showMessageDialog(null, "Classe de driver introuvable"
+ ex.getMessage());
System.exit(0);
}
catch (SQLException ex) {
JOptionPane.showMessageDialog(null, "Erreur JDBC : " +
ex.getMessage());
}
if (instance == null) {
 JOptionPane.showMessageDialog(null, "La base de données est inaccessible, fermeture du programme.");
 System.exit(0);
 }
}
public static Connection getInstance() {
if(instance == null){
new ProjetConnection();
}
return instance;
}

public static void main(String[] args) {
	Connection conn = ProjetConnection.getInstance();
}
}