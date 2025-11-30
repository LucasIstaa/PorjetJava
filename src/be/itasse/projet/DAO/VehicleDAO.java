package be.itasse.projet.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import be.itasse.projet.Member;
import be.itasse.projet.Vehicle;

public class VehicleDAO extends DAO<Vehicle>{

	public VehicleDAO(Connection conn) {
		super(conn);
	}

	@Override
	public boolean create(Vehicle obj) {
		
		String req = "INSERT INTO Vehicle(seatnumber,bikenumber,brand) VALUES(?,?,?)";
		try (PreparedStatement pst = this.connect.prepareStatement(req, Statement.RETURN_GENERATED_KEYS)) {
		    pst.setInt(1, obj.getSeatNumber());
		    pst.setInt(2, obj.getBikeSpotNumber());
		    pst.setString(3, obj.getBrand());

		    int rows = pst.executeUpdate();
		    if (rows > 0) {
		        try (ResultSet keys = pst.getGeneratedKeys()) {
		            if (keys.next()) {
		                obj.setId(keys.getInt(1));
		            }
		        }
		        return true;
		    }
		}
		catch(SQLException e) 
		{
			e.printStackTrace();
		}
		return false;

	}

	@Override
	public boolean delete(Vehicle obj) {
		
		if(PersonVehicleIdToNull(obj)) 
		{
			String req = "DELETE FROM Vehicle where vehicle_id=?";
			
			try (PreparedStatement pst = this.connect.prepareStatement(req)) {
			
				pst.setInt(1, obj.getId());
				int rows = pst.executeUpdate();
		        return rows==1;
	        }
			catch(SQLException e) 
			{
				System.out.println("erreur dans delete vehicledao");
			}
			
		}
		return false;
	}

	public boolean PersonVehicleIdToNull(Vehicle obj) 
	{
		String req = "UPDATE Person set vehicle_id=null where person_id=?";
		
		try (PreparedStatement pst = this.connect.prepareStatement(req)) {
			pst.setInt(1, obj.getDriver().getId());
			int rows = pst.executeUpdate();
			return rows==1;
        }
		catch(SQLException e) 
		{
			System.out.println("erreur dans PersonVehicleIdToNull vehicledao");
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
	
	public int getIdFromDataBase(Member m) 
	{
		String req = "Select vehicle_id from Person where person_id=?";
		
		try (PreparedStatement pst = this.connect.prepareStatement(req)) {
			pst.setInt(1, m.getId());
			
			try(ResultSet rs = pst.executeQuery())
			{
				if(rs.next()) 
				{
					return rs.getInt("vehicle_id");
				}
			}
			
        }
		catch(SQLException e) 
		{
			System.out.println("erreur dans PersonVehicleIdToNull vehicledao");
		}
		return -1;
	}
	
	public boolean updatePerson(Vehicle obj) 
	{
		String req = "UPDATE Person set vehicle_id=? where person_id=?";
		
		try (PreparedStatement pst = this.connect.prepareStatement(req)) {
			
			pst.setInt(1, obj.getId());
			pst.setInt(2, obj.getDriver().getId());
			
			int rows = pst.executeUpdate();
			
			if(rows==0) 
			{
				System.out.println("Update ratée dans updatePerson Vehicledao");
				return false;
			}
			return true;
        }
		catch(SQLException e) 
		{
			System.out.println("erreur dans updateperson vehicledao");
			e.printStackTrace();
		}
		return false;
	} 
}
