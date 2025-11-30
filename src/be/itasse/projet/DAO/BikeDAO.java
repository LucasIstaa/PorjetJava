package be.itasse.projet.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import be.itasse.projet.*;

public class BikeDAO extends DAO<Bike> {

	public BikeDAO(Connection conn) {
		super(conn);
	}

	@Override
	public boolean create(Bike obj) {
		
		if(Exist(obj) != true) {
		String req = "INSERT INTO Bike(weight,length,person_id,type) VALUES (?,?,?,?)";
		
		try (PreparedStatement pst = this.connect.prepareStatement(req)) {
			Member m = obj.getOwner();
			pst.setDouble(1, obj.getWeight());
			pst.setDouble(2, obj.getLength());
			pst.setInt(3, m.getId());
			pst.setString(4, obj.getType());
			
			int rows = pst.executeUpdate();
			
			if(rows == 0) 
			{
				System.out.println("Insertion failed");
				return false;
			}
			
			System.out.println("Insertion success");
			return true;
        }
		catch(SQLException e) 
		{
			System.out.println("erreur");
		}
		
		return false;
		}
		return false;
	}

	@Override
	public boolean delete(Bike obj) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean update(Bike obj) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public Bike find(int id) {
		// TODO Auto-generated method stub
		return null;
	}
	
	public boolean Exist(Bike b) 
	{
		String req = "SELECT * from bike where weight = ? and length =? and type=? and person_id=?";
		
		try (PreparedStatement pst = this.connect.prepareStatement(req)) 
	    {
	        pst.setDouble(1, b.getWeight());
	        pst.setDouble(2, b.getLength());
	        pst.setString(3, b.getType());
	        pst.setInt(4, b.getOwner().getId());
	        
	        try (ResultSet rs = pst.executeQuery()) 
	        {
	        	if(rs.next()) 
	        	{
	        		return true;
	        	}
	        }
	        catch(SQLException e) 
	        {
	        	System.out.println("Erreur dans Exist bikedao");
	        }
	   }
		catch(SQLException ex) 
		{
			System.out.println("Erreur dans Exist bikedao");
		}
		return false;
	}

	public int getIdFromDataBase(Bike b) 
	{
		String req = "SELECT bike_id from Bike where weight=? and length=? and type=? and person_id=?";
		
		try(PreparedStatement pst = this.connect.prepareStatement(req))
		{
			pst.setDouble(1, b.getWeight());
			pst.setDouble(2, b.getLength());
			pst.setString(3, b.getType());
			pst.setInt(4, b.getOwner().getId());
			
			try(ResultSet rs = pst.executeQuery())
			{
				if(rs.next()) 
				{
					return rs.getInt("bike_id");
				}
				return -1;
			}
		}
		catch(SQLException e) 
		{
			System.out.println("Errreur dans getidfromdb bikedao");
			e.printStackTrace();
		}
		return -1;
	}
	
	public Bike getBikeById(int i,Member m) 
	{
		String req = "SELECT * from Bike where bike_id=?";
		Bike b = null;
		Category ca = null;
		try(PreparedStatement pst = this.connect.prepareStatement(req))
		{
			if(i==0) 
			{return null;}
				
			pst.setInt(1, i);
			
			try(ResultSet rs = pst.executeQuery())
			{
				if(rs.next()) 
				{
					for(Category c : m.getCategories()) 
					{
						if(c.getClass().getSimpleName().equals(rs.getString("type")) ) 
						{
							ca = c;
						}
					}
					b = new Bike(ca, rs.getDouble("weight"), rs.getDouble("length")); 
					return b;
				}
				return null;
			}
			}
		catch(SQLException e) 
		{
			System.out.println("Errreur dans getidfromdb bikedao");
			e.printStackTrace();
		}
		System.out.println("null bike");
		return null;
			}
}

