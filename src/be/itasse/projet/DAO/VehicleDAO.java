package be.itasse.projet.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import be.itasse.projet.Vehicle;

public class VehicleDAO extends DAO<Vehicle>{

	public VehicleDAO(Connection conn) {
		super(conn);
	}

	@Override
	public boolean create(Vehicle obj) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean delete(Vehicle obj) {
		String req = "DELETE FROM Vehicle where vehicle_id=?";
		
		try (PreparedStatement pst = this.connect.prepareStatement(req)) {

			pst.setInt(1, obj.getId());
	       
	        return true;
        }
	catch(SQLException e) 
	{
		System.out.println("erreur");
	}
		
		
		return false;
	}

	@Override
	public boolean update(Vehicle obj) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public Vehicle find(int id) {
		// TODO Auto-generated method stub
		return null;
	}

}
