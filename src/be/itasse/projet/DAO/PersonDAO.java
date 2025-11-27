package be.itasse.projet.DAO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import be.itasse.projet.*;

public class PersonDAO extends DAO<Person>{
	

	public PersonDAO(Connection conn) 
	{
		super(conn);
	}
	
	public Category getCategoryFromType(String t) 
	{
		Calendar cal = new Calendar();
		
		switch(t) 
		{
			case "RoadBike":
				return new RoadBike(cal);
			case "Downhill":
				return new Downhill(cal);
			case "Trial":
				return new Trial(cal);
			case "Cross":
				return new Cross(cal);
				
		}
		System.out.println("Erreur dans getCategoryFromType");
		return null;
	}
	
	public Person CreatePerson(String username) 
	{
	    String req = "SELECT person_id,name,firstname,tel,password,username,is_manager,is_treasurer,balance,num "
	               + "FROM Person WHERE username=?";

	    try (PreparedStatement pst = this.connect.prepareStatement(req)) 
	    {
	        pst.setString(1, username);

	        try (ResultSet rs = pst.executeQuery()) 
	        {
	            if (!rs.next())
	                return null;

	            int person_id = rs.getInt("person_id");
	            String name = rs.getString("name");
	            String firstname = rs.getString("firstname");
	            String tel = rs.getString("tel");
	            String pwd = rs.getString("password");
	            String un = rs.getString("username");
	            boolean isManager = rs.getBoolean("is_manager");
	            boolean isTreasurer = rs.getBoolean("is_treasurer");
	            double balance = rs.getDouble("balance");
	            int num = rs.getInt("num");

	            Calendar cal = new Calendar();
	            Category c = null;

	            if (isManager)
	            {
	                String req2 = "SELECT type FROM Category WHERE num=?";
	                try (PreparedStatement pst2 = this.connect.prepareStatement(req2)) 
	                {
	                    pst2.setInt(1, num);

	                    try (ResultSet rs2 = pst2.executeQuery()) 
	                    {
	                        if (rs2.next()) {
	                            c = getCategoryFromType(rs2.getString("type"));
	                        }
	                    }
	                }

	                return new Manager(name, firstname, tel, pwd, un, c);
	            }
	            else if (isTreasurer)
	            {
	                return new Treasurer(name, firstname, tel, pwd, un);
	            }
	            else
	            {
	                List<Category> categories = new ArrayList<>();

	                String req2 = "SELECT num FROM Membre_categorie WHERE person_id=?";
	                try (PreparedStatement pst2 = this.connect.prepareStatement(req2)) 
	                {
	                    pst2.setInt(1, person_id);

	                    try (ResultSet rs2 = pst2.executeQuery()) 
	                    {
	                        while (rs2.next()) 
	                        {
	                            int number = rs2.getInt("num");

	                            switch (number) 
	                            {
	                                case 1: 
	                                	categories.add(new RoadBike(cal)); 
	                                break;
	                                
	                                case 2: 
	                                	categories.add(new Trial(cal));
	                                	break;
	                                	
	                                case 3: 
	                                	categories.add(new Cross(cal)); 
	                                	break;
	                                	
	                                case 4: 
	                                	categories.add(new Downhill(cal)); 
	                                	break;
	                            }
	                        }
	                    }
	                }
	                
	                List<Bike> bikes = new ArrayList<Bike>();
	                String req3 = "SELECT weight, length, type FROM Bike WHERE person_id=?";
	                
	                try (PreparedStatement pst3 = this.connect.prepareStatement(req3)) 
	                {
	                    pst3.setInt(1, person_id);

	                    try (ResultSet rs3 = pst3.executeQuery()) 
	                    {
	                        while (rs3.next()) 
	                        {
	                        	System.out.println();
	                            Category ca = getCategoryFromType(rs3.getString("type"));
	                            bikes.add( new Bike(ca, rs3.getDouble("weight"), rs3.getDouble("length")));
	                        }
	                    }
	                }
	                

	                return new Member(name, firstname, tel, pwd, un, balance, categories, bikes);
	            }
	        }
	    }
	    catch (SQLException e) 
	    {
	        System.out.println("erreur dans CreatePerson");
	        e.printStackTrace();
	    }

	    return null;
	}

	
	@Override
	public boolean create(Person obj) {
		try 
		{
			ResultSet result  = this.connect.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_READ_ONLY).executeQuery(
					"SELECT username,password from Person where person_id=1");
			
				while(result.next()) 
				{
					System.out.println("test");
					System.out.println(result.getString("username"));
				}
			
		}
		catch(SQLException e) 
		{
			e.printStackTrace();
		}
		
		return false;
	}

	@Override
	public boolean delete(Person obj) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean update(Person obj) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public Person find(int id) {
		// TODO Auto-generated method stub
		return null;
	}
	
	public int LogIn(String username, String password) 
	{
		String req = "SELECT username, password from Person where username=?";

		try (PreparedStatement pst = this.connect.prepareStatement(req)) {
			pst.setString(1, username);
			
			try (ResultSet rs = pst.executeQuery()) 
	        {
	            if (rs.next()) {
	              
	            		String pwd = rs.getString("password");
	            		
	            		if(password.equals(pwd)) 
	            		{
	            			//connection success
	            			return 1;
	            		}
	            		else  
	            		{
	            			//mauvais pwd
	            			return 0;
	            		}
	            		
	            	
	            }
	            else
	            {
	            	//account not found
	            	return -1;
	            }
	        }
			
        }
		catch(SQLException e) 
		{
			System.out.println("erreur dans sql Login");
		}
		
		return -1;
		
	}
	
	public int getId(Person obj) 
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

}
