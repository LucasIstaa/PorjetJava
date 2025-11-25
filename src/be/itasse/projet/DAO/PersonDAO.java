package be.itasse.projet.DAO;

import java.sql.*;

import be.itasse.projet.Person;

public class PersonDAO extends DAO<Person>{
	

	public PersonDAO(Connection conn) 
	{
		super(conn);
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
	                
	            	while(rs.next()) 
	            	{
	            		String pwd = rs.getString("password");
	            		
	            		if(password == pwd) 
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

}
