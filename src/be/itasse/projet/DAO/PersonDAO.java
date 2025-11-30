package be.itasse.projet.DAO;

import java.sql.*;
import java.time.LocalDate;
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
		
		switch(t) 
		{
			case "RoadBike":
				return new RoadBike();
			case "Downhill":
				return new Downhill();
			case "Trial":
				return new Trial();
			case "Cross":
				return new Cross();
				
		}
		System.out.println("Erreur dans getCategoryFromType");
		return null;
	}
	
	public Person CreatePerson(String username) 
	{
	    String req = "SELECT person_id,name,firstname,tel,password,username,is_manager,is_treasurer,balance,num,inscription_date "
	               + "FROM Person WHERE username=?";

	    try (PreparedStatement pst = this.connect.prepareStatement(req)) 
	    {
	        pst.setString(1, username);

	        try (ResultSet rs = pst.executeQuery()) 
	        {
	            if (!rs.next()) {return null;}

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
	            LocalDate inscription = rs.getDate("inscription_date").toLocalDate();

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
	                                	categories.add(new RoadBike()); 
	                                break;
	                                
	                                case 2: 
	                                	categories.add(new Trial());
	                                	break;
	                                	
	                                case 3: 
	                                	categories.add(new Cross()); 
	                                	break;
	                                	
	                                case 4: 
	                                	categories.add(new Downhill()); 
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
	                

	                return new Member(name, firstname, tel, pwd, un, balance, categories, bikes,inscription);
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
	
	public List<Member> getAllMembers() 
	{
	    String req = "SELECT person_id,name,firstname,tel,password,username,balance,inscription_date "
	                + "FROM Person WHERE is_manager = False AND is_treasurer = False";

	    List<Member> members = new ArrayList<>();

	    try (PreparedStatement pst = this.connect.prepareStatement(req))
	    {
	        try (ResultSet rs = pst.executeQuery())
	        {
	            while (rs.next())
	            {
	                int person_id = rs.getInt("person_id");
	                String name = rs.getString("name");
	                String firstname = rs.getString("firstname");
	                String tel = rs.getString("tel");
	                String pwd = rs.getString("password");
	                String username = rs.getString("username");
	                double balance = rs.getDouble("balance");
	                LocalDate inscription = rs.getDate("inscription_date").toLocalDate();
	                List<Category> categories = new ArrayList<>();

	                String req2 = "SELECT num FROM Membre_categorie WHERE person_id=?";
	                try (PreparedStatement pst2 = this.connect.prepareStatement(req2))
	                {
	                    pst2.setInt(1, person_id);
	                    try (ResultSet rs2 = pst2.executeQuery())
	                    {
	                        while (rs2.next())
	                        {
	                            switch (rs2.getInt("num"))
	                            {
	                                case 1: 
	                                	categories.add(new RoadBike()); 
	                                	break;
	                                case 2: 
	                                	categories.add(new Trial()); 
	                                	break;
	                                case 3: 
	                                	categories.add(new Cross()); 
	                                	break;
	                                case 4: 
	                                	categories.add(new Downhill()); 
	                                	break;
	                            }
	                        }
	                    }
	                }
	                
	                List<Bike> bikes = new ArrayList<>();
	                String req3 = "SELECT weight, length, type FROM Bike WHERE person_id=?";

	                try (PreparedStatement pst3 = this.connect.prepareStatement(req3))
	                {
	                    pst3.setInt(1, person_id);
	                    try (ResultSet rs3 = pst3.executeQuery())
	                    {
	                        while (rs3.next())
	                        {
	                            Category ca = getCategoryFromType(rs3.getString("type"));
	                            bikes.add(new Bike(ca, rs3.getDouble("weight"), rs3.getDouble("length")));
	                        }
	                    }
	                }

	                Member m = new Member(name, firstname, tel, pwd, username,balance, categories, bikes, inscription);
	                members.add(m);
	            }
	        }

	        return members;
	    }
	    catch (SQLException e)
	    {
	        System.out.println("Erreur dans getAllMembers()");
	        e.printStackTrace();
	    }

	    return members;
	}
	
	public List<Member> getAllMembersHasntPayed() {
	    String req = "SELECT person_id,name,firstname,tel,password,username,balance,inscription_date "
	               + "FROM Person WHERE is_manager = False AND is_treasurer = False AND haspayed = False";

	    List<Member> members = new ArrayList<>();

	    try (PreparedStatement pst = this.connect.prepareStatement(req)) {
	        try (ResultSet rs = pst.executeQuery()) {
	            while (rs.next()) {
	                int person_id = rs.getInt("person_id");
	                String name = rs.getString("name");
	                String firstname = rs.getString("firstname");
	                String tel = rs.getString("tel");
	                String pwd = rs.getString("password");
	                String username = rs.getString("username");
	                double balance = rs.getDouble("balance");
	                LocalDate inscription = rs.getDate("inscription_date").toLocalDate();

	                // Récupération des catégories
	                List<Category> categories = new ArrayList<>();
	                String req2 = "SELECT num FROM Membre_categorie WHERE person_id=?";
	                try (PreparedStatement pst2 = this.connect.prepareStatement(req2)) {
	                    pst2.setInt(1, person_id);
	                    try (ResultSet rs2 = pst2.executeQuery()) {
	                        while (rs2.next()) {
	                            switch (rs2.getInt("num")) {
	                                case 1: categories.add(new RoadBike()); break;
	                                case 2: categories.add(new Trial()); break;
	                                case 3: categories.add(new Cross()); break;
	                                case 4: categories.add(new Downhill()); break;
	                            }
	                        }
	                    }
	                }

	                // Récupération des vélos
	                List<Bike> bikes = new ArrayList<>();
	                String req3 = "SELECT weight, length, type FROM Bike WHERE person_id=?";
	                try (PreparedStatement pst3 = this.connect.prepareStatement(req3)) {
	                    pst3.setInt(1, person_id);
	                    try (ResultSet rs3 = pst3.executeQuery()) {
	                        while (rs3.next()) {
	                            Category ca = getCategoryFromType(rs3.getString("type"));
	                            bikes.add(new Bike(ca, rs3.getDouble("weight"), rs3.getDouble("length")));
	                        }
	                    }
	                }

	                // Création du membre
	                Member m = new Member(name, firstname, tel, pwd, username, balance, categories, bikes, inscription);
	                members.add(m);
	            }
	        }
	        return members;
	    } catch (SQLException e) {
	        System.out.println("Erreur dans getAllMembers()");
	        e.printStackTrace();
	    }

	    return members;
	}



}
