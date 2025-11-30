package be.itasse.projet.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import be.itasse.projet.Calendar;
import be.itasse.projet.Category;
import be.itasse.projet.Inscription;
import be.itasse.projet.Member;
import be.itasse.projet.Ride;

public class RideDAO extends DAO<Ride>{

	public RideDAO(Connection conn) {
		super(conn);
	}

	@Override
	public boolean create(Ride obj) {
		String req = "INSERT INTO Ride(start_date,fee,num) VALUES(?,?,?)";
		
		try(PreparedStatement pst = this.connect.prepareStatement(req, PreparedStatement.RETURN_GENERATED_KEYS))
		{
			pst.setTimestamp(1, Timestamp.valueOf(obj.getStartDate()));
			pst.setDouble(2, obj.getFee());
			pst.setInt(3, obj.getCalendar().getCategory().getNum());
			
			int row = pst.executeUpdate();
			
			if(row==1) 
			{
				
				try (ResultSet keys = pst.getGeneratedKeys()) {
	                if (keys.next()) {
	                    obj.setId(keys.getInt(1)); 
	                }}
				return true;
			}
			return false;
		}
		catch(SQLException e) 
		{
			System.out.println("Erreur dans Create ridedao");
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public boolean delete(Ride obj) {
		String req = "DELETE FROM Ride where ride_id=?";
		
		try(PreparedStatement pst = this.connect.prepareStatement(req))
		{
			pst.setInt(1, obj.getId());
			
			int rows = pst.executeUpdate();
			
			if(rows==1) 
			{
				return true;
			}
			return false;
		}
		catch(SQLException e) 
		{
			System.out.println("Erreur dans delete ridedao");
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public boolean update(Ride obj) {
		String req = "UPDATE Ride set start_date=?, fee=? where ride_id=?";
		
		try(PreparedStatement pst = this.connect.prepareStatement(req))
		{
			pst.setTimestamp(1, Timestamp.valueOf(obj.getStartDate()));
			pst.setDouble(2, obj.getFee());
			pst.setInt(3, obj.getId());
			
			int rows = pst.executeUpdate();
			
			if(rows==1) 
			{
				
				return true;
			}
		}
		catch(SQLException e) 
		{
			System.out.println("Erreur dans update ridedao");
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public Ride find(int id) {
		// TODO Auto-generated method stub
		return null;
	}
	
	public List<Ride> getRidesByCategory(Calendar cal)
	{
		DeleteRideIfTooLate(cal);
		String req = "SELECT * from Ride where num=?";
		List<Ride> rides = new ArrayList<Ride>();
		LocalDateTime time;
		
		try(PreparedStatement pst = this.connect.prepareStatement(req))
		{
			pst.setInt(1, cal.getCategory().getNum());
			
			try(ResultSet rs = pst.executeQuery())
			{
				while(rs.next()) 
				{
					time = rs.getTimestamp("start_date").toLocalDateTime();
					rides.add(new Ride(time,rs.getDouble("fee"),cal,rs.getInt("ride_id")));
				}
				return rides;
			}
		}
		catch(SQLException e) 
		{
			System.out.println("Erreur dans getridesbycategory ridedao");
			e.printStackTrace();
		}
		return null;
	}

	public void DeleteRideIfTooLate(Calendar cal) 
	{
		String req = "DELETE FROM Ride where start_date< Now()";
		
		try(PreparedStatement pst = this.connect.prepareStatement(req))
		{
			pst.executeUpdate();
		}
		catch(SQLException e) 
		{
			System.out.println("Erreur dans deleteiftoolate ridedao");
			e.printStackTrace();
		}
	}
	
	public Ride getRideById(int id, Member m) 
	{
		String req = "SELECT * from Ride where ride_id=?";
		Ride r = null;
		LocalDateTime time;
		Category ca = null;
		try(PreparedStatement pst = this.connect.prepareStatement(req))
		{
			pst.setInt(1, id);
			
			try(ResultSet rs = pst.executeQuery())
			{
				
				
				if(rs.next()) 
				{
					for(Category c : m.getCategories()) 
					{
						if(c.getNum() == rs.getInt("num") ) 
						{
							ca = c;
						}
					}
					time = rs.getTimestamp("start_date").toLocalDateTime();
					r = new Ride(time,rs.getDouble("fee"),ca.getCalendar(),rs.getInt("ride_id"));
				}
					
				
				return r;
			}
		}
		catch(SQLException e) 
		{
			System.out.println("Erreur dans getridebyid ridedao");
			e.printStackTrace();
		}
		System.out.println("null ride");
		return null;
	}
	
}
