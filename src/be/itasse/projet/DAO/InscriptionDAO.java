package be.itasse.projet.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import be.itasse.projet.Inscription;

public class InscriptionDAO extends DAO<Inscription>{

	public InscriptionDAO(Connection conn) {
		super(conn);
	}

	@Override
	public boolean create(Inscription obj) {
		String req = "insert into Inscription(isdriver,ispassenger,person_id,bike_id,ride_id) values(?,?,?,?,?)";
		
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
		return false;
	}

	@Override
	public boolean delete(Inscription obj) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean update(Inscription obj) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public Inscription find(int id) {
		// TODO Auto-generated method stub
		return null;
	}

}
