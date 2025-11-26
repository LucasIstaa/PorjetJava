package be.itasse.projet.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import be.itasse.projet.*;

public class BikeDAO extends DAO<Bike> {

	public BikeDAO(Connection conn) {
		super(conn);
	}

	@Override
	public boolean create(Bike obj) {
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

}
