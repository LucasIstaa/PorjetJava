package be.itasse.projet.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import be.itasse.projet.*;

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
		        	System.out.println("Insertion ratée dans create memberdao");
		        	return false;
		        }
		        
		        return true;
	        }
		catch(SQLException e) 
		{
			System.out.println("erreur dans create memberdao");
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
	
	public boolean RegisterCategory(Member m) 
	{
		String req = "Insert into Membre_categorie(person_id,num) VALUES(?,?)";
		int i = 0;
		int Catn = m.getCategories().size();
		int rows = 0;
		
		try(PreparedStatement pst = this.connect.prepareStatement(req))
		{
			pst.setInt(1, m.getId());
			
			for(Category c : m.getCategories()) 
			{
				int num = getNumFromClass(c);
				
				if(num == -1) 
				{
					
					System.out.println("Erreur dans getNumFromClasse");
					return false;
				}
				
				pst.setInt(2, num);
				rows = pst.executeUpdate();
				
				if(rows==1) 
				{
					i++;
				}
				else 
				{
					return false;
				}
			}
			
			return i==Catn;
		}
		catch(SQLException e) 
		{
			System.out.println("Erreur dans RegisterCategory MemberDAO");
		}
		return false;
	}
	
	public int getNumFromClass(Category c) 
	{
		if(c instanceof RoadBike) {return 1;}
		if(c instanceof Trial) {return 2;}
		if(c instanceof Cross) {return 3;}
		if(c instanceof Downhill) {return 4;}
		return -1;
	}
	
	public boolean getVehicle(Member m)
	{
		
		String req = "SELECT v.vehicle_id , v.seatnumber, v.bikenumber,v.brand from vehicle v join person p on p.vehicle_id=v.vehicle_id where v.vehicle_id=?";
        Vehicle v = null;
        try (PreparedStatement pst = this.connect.prepareStatement(req)) 
         {
            pst.setInt(1, getVehicleId(m));

             try (ResultSet rs = pst.executeQuery()) 
             {
                 if(rs.next()) 
                 {
                 	v = new Vehicle(m, rs.getInt("seatnumber"), rs.getInt("bikenumber"), rs.getString("brand"), rs.getInt("vehicle_id"));
                 	return true;
                 }
             }
             catch(SQLException e) 
             {
            	 System.out.println("Erreur dans getVehicle memberdao");
             }
         }
        catch(SQLException e) 
        {
       	 System.out.println("Erreur dans getVehicle memberdao");
        }
        
        return false;
	}
	
	public int getVehicleId(Member m) 
	{
		VehicleDAO vd = new VehicleDAO(ProjetConnection.getInstance());
		int i = vd.getIdFromDataBase(m);
		String req = "SELECT vehicle_id from Person where person_id=?";
		
		try (PreparedStatement pst = this.connect.prepareStatement(req)) 
        {
           pst.setInt(1, m.getId());

            try (ResultSet rs = pst.executeQuery()) 
            {
                if(rs.next()) 
                {
                	
                	return rs.getInt("vehicle_id");
                }
            }
            catch(SQLException e) 
            {
           	 System.out.println("Erreur dans getVehicleId memberdao");
            }
        }
       catch(SQLException e) 
       {
      	 System.out.println("Erreur dans getVehicleId memberdao");
       }
		return -1;
	}
	
	public boolean AddToBalance(Member m,double amount) 
	{
		String req = "SELECT balance from Person where person_id=?";
		double newbalance = 0;
		
		try (PreparedStatement pst = this.connect.prepareStatement(req)) 
        {
           pst.setInt(1, m.getId());

            try (ResultSet rs = pst.executeQuery()) 
            {
            	rs.next();
                double currentbalance = rs.getInt("balance");
                newbalance = currentbalance + amount;
                
                String req2 = "UPDATE Person set balance=? where person_id=?";
                
                try (PreparedStatement pst2 = this.connect.prepareStatement(req2)) 
                {
                	pst2.setDouble(1, newbalance);
                	pst2.setInt(2, m.getId());
                	
                	int rows = pst2.executeUpdate();
                	
                	if(rows==1) 
                	{
                		m.setBalance(newbalance);
                    	return true;
                		
                	}
                	System.out.println("Erreur dans Memberdao addtobalance rows");
            		return false;
                }
                
            }
            
        }
       catch(SQLException e) 
       {
   		System.out.println("Erreur dans Memberdao addtobalance");
       }
		return false;
	}
	
	public MemberDAO(Connection conn) 
	{
		super(conn);
	}

}
