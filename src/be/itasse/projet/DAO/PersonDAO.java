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
	
	public void LogIn(String username, String password) 
	{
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
		
	}
	
	public static void main(String[] args) {
		PersonDAO pd = new PersonDAO(ProjetConnection.getInstance());
		pd.LogIn("lulu", null);
	}

}
