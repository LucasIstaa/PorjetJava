package be.itasse.projet.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import be.itasse.projet.*;

public class CategoryDAO extends DAO<Category>{

	public CategoryDAO(Connection conn) {
		super(conn);
	}
	
	public int getNum(String type) 
	{
		String req = "Select num from category where type =?";
		
		try (PreparedStatement pst = this.connect.prepareStatement(req)) 
	    {
	        pst.setString(1, type);

	        try (ResultSet rs = pst.executeQuery()) 
	        {
	            if (rs.next()) 
	            {
	                return rs.getInt("num");
	            }
	            else 
	            {
	                return -1;
	            }
	        }
	    }
	    catch (SQLException e) 
	    {
	        System.out.println("Erreur dans CategoryDAO getNum()");
	        return -1;
	    }
	}
	
	@Override
	public boolean create(Category obj) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean delete(Category obj) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean update(Category obj) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public Category find(int id) {
		// TODO Auto-generated method stub
		return null;
	}

}
