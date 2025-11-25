package be.itasse.projet.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import be.itasse.projet.Member;

public class MemberDAO extends DAO<Member> {

	@Override
	public boolean create(Member obj) {
		String req = "INSERT INTO Person(name, firstname, tel, password, username, is_manager, is_treasurer, balance) "
	               + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
		
		try (PreparedStatement pst = this.connect.prepareStatement(req)) {

		        pst.setString(1, obj.getName());
		        pst.setString(2, obj.getFirstname());
		        pst.setString(3, obj.getTel());
		        pst.setString(4, obj.getPassword());
		        pst.setString(5, obj.getUsername());
		        pst.setBoolean(6, false);
		        pst.setBoolean(7, false);
		        pst.setDouble(8, 0.0);
		        
		        int rows = pst.executeUpdate();
		        
		        if(rows == 0) 
		        {
		        	System.out.println("Insertion ratée");
		        	return false;
		        }
		        
		        System.out.println("Insertion réussie");
		        return true;
	        }
		catch(SQLException e) 
		{
			System.out.println("erreur");
		}
		return false;
	}

	@Override
	public boolean delete(Member obj) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean update(Member obj) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public Member find(int id) {
		return null;
	}
	
	public int getId(Member obj) 
	{
		String req = "SELECT person_id from Person where name=? and firstname=?";
		
		try (PreparedStatement pst = this.connect.prepareStatement(req)) {
			pst.setString(1, obj.getName());
			pst.setString(2, obj.getFirstname());
			
			try (ResultSet rs = pst.executeQuery()) 
	        {
	            if (rs.next()) {
	                return rs.getInt("person_id");
	            } 
	        }
			
        }
		catch(SQLException e) 
		{
			System.out.println("erreur");
		}
		return -1;
	}
	
	public boolean UsernameExist(Member obj) 
	{
		String req = "SELECT person_id from Person where username=?";
		
		try (PreparedStatement pst = this.connect.prepareStatement(req)) {
			pst.setString(1, obj.getUsername());
	
			try (ResultSet rs = pst.executeQuery()) 
	        {
	            if (rs.next()) {
	                return true;
	            }
	            else 
	            {
	            	return false;
	            }
	        }
			
        }
		catch(SQLException e) 
		{
			System.out.println("erreur");
		}
		
		return false;
	}
	
	public MemberDAO(Connection conn) 
	{
		super(conn);
	}

}
