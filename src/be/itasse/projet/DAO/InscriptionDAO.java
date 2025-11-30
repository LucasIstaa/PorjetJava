package be.itasse.projet.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import be.itasse.projet.Bike;
import be.itasse.projet.Inscription;
import be.itasse.projet.Member;
import be.itasse.projet.Ride;

public class InscriptionDAO extends DAO<Inscription>{

	public InscriptionDAO(Connection conn) {
		super(conn);
	}

	@Override
	public boolean create(Inscription obj) {
		String req = "insert into Inscription(isdriver,ispassenger,person_id,bike_id,ride_id) values(?,?,?,?,?)";
		
		if(getIdFromDataBase(obj) == -1) 
		{
			try(PreparedStatement pst = this.connect.prepareStatement(req))
			{
				pst.setBoolean(1, obj.getIsDriver());
				pst.setBoolean(2, obj.getIsPassenger());
				pst.setInt(3, obj.getMember().getId());
				if(obj.getBikeUsed()!=null) 
				{
					pst.setInt(4, obj.getBikeUsed().getId());
				}
				else 
				{
					pst.setInt(4, 0);
				}
				pst.setInt(5, obj.getRide().getId());
				
				int row = pst.executeUpdate();
				if(row==1) 
				{
					return true;
				}
				return false;
			}
			catch(SQLException e) 
			{
				System.out.println("Erreur dans create inscriptiondao");
				e.printStackTrace();
			}
		}
		
		
		return false;
	}

	@Override
	public boolean delete(Inscription obj) {
		String req = "DELETE FROM Inscription where inscription_id=?";
		
		try(PreparedStatement pst = this.connect.prepareStatement(req))
		{
			pst.setInt(1, obj.getId());
			
			int row = pst.executeUpdate();
			
			if(row==1) 
			{
				return true;
			}
		}
		catch(SQLException e) 
		{
			System.out.println("Erreur dans delete inscriptiondao");
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public boolean update(Inscription obj) {
		String req = "UPDATE Inscription SET isdriver=?,ispassenger=?,bike_id=? WHERE inscription_id=?";
		
		try(PreparedStatement pst = this.connect.prepareStatement(req))
		{
			pst.setBoolean(1, obj.getIsDriver());
			pst.setBoolean(2, obj.getIsPassenger());
			pst.setInt(3, obj.getBikeUsed().getId());
			pst.setInt(4, obj.getId());
			
			int row = pst.executeUpdate();
			
			if(row==1) 
			{
				return true;
			}
		}
		catch(SQLException e) 
		{
			System.out.println("Erreur dans update inscriptiondao");
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public Inscription find(int id) {
		// TODO Auto-generated method stub
		return null;
	}
	
	public List<Inscription> getInscription(Member m)
	{
		String req = "SELECT * from Inscription where person_id=?";
		List<Inscription> inscriptions = new ArrayList<Inscription>();
		RideDAO rd = new RideDAO(ProjetConnection.getInstance());
		BikeDAO bd = new BikeDAO(ProjetConnection.getInstance());
		try(PreparedStatement pst = this.connect.prepareStatement(req))
		{
			pst.setInt(1, m.getId());
			
			try(ResultSet rs = pst.executeQuery()) 
			{
				while(rs.next()) 
				{
					Ride r = rd.getRideById(rs.getInt("ride_id"), m);
					Bike b = bd.getBikeById(rs.getInt("bike_id"), m);
					Inscription i = new Inscription(rs.getBoolean("ispassenger"), rs.getBoolean("isdriver"), r, m,b,rs.getInt("inscription_id"));
					inscriptions.add(i);
				}
				return inscriptions;
			}
		}
		catch(SQLException e) 
		{
			System.out.println("Erreur dans getinscription inscription dao");
			e.printStackTrace();
		}
		System.out.println("null insc");
		return null;
	}
	
	public int getIdFromDataBase(Inscription i) 
	{
		String req = "SELECT inscription_id from Inscription where isdriver=? and ispassenger=? and person_id=? and bike_id=? and ride_id=?";
		
		try(PreparedStatement pst = this.connect.prepareStatement(req))
		{
			pst.setBoolean(1, i.getIsDriver());
			pst.setBoolean(2, i.getIsPassenger());
			pst.setInt(3, i.getMember().getId());
			pst.setInt(4, i.getBikeUsed().getId());
			pst.setInt(5, i.getRide().getId());
			
			try(ResultSet rs = pst.executeQuery())
			{
				if(rs.next()) 
				{
					return rs.getInt("inscription_id");
				}
			}
		}
		catch(SQLException e) 
		{
			System.out.println("Erreur dans getidfromdb inscriptiondao");
			e.printStackTrace();
		}
		return -1;
	}

	
}
