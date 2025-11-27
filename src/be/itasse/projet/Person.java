package be.itasse.projet;

import be.itasse.projet.DAO.MemberDAO;
import be.itasse.projet.DAO.PersonDAO;
import be.itasse.projet.DAO.ProjetConnection;

public abstract class Person 
{
	private String name;
	private String firstname;
	private String tel;
	private int id;
	private String password;
	private String username;
	private boolean is_manager;
	private boolean is_treasurer;
	
	public boolean getIsManager() 
	{
		return this.is_manager;
	}
	
	public boolean getIsTreasurer() 
	{
		return this.is_treasurer;
	}
	
	public String getUsername() 
	{
		return this.username;
	}
	
	public String getName() 
	{
		return this.name;
	}
	
	public String getFirstname() 
	{
		return this.firstname;
	}
	
	public String getTel() 
	{
		return this.tel;
	}
	
	public int getId() 
	{
		return this.id;
	}
	
	public String getPassword() 
	{
		return this.password;
	}
	
	public void setName(String n) 
	{
		this.name = n;
	}
	
	public void setFirstname(String n) 
	{
		this.firstname = n;
	}
	
	public void setTel(String n) 
	{
		this.tel = n;
	}
	
	public void setPassword(String n) 
	{
		this.password = n;
	}
	
	public void setUsername(String n) 
	{
		this.username = n;
	}
	
	public void setIsManager(boolean b) 
	{
		this.is_manager = b;
	}
	
	public void setIsTreasurer(boolean b) 
	{
		this.is_treasurer = b;
	}
	
	public void setId() 
	{
		this.id = getIdFromDataBase(this);
	}
	
	public Person(String n, String f, String t, String p, String un) 
	{
		setName(n);
		setFirstname(f);
		setTel(t);
		setPassword(p);
		setUsername(un);
		setId();
	}
	
	public Person() 
	{
		
	}
	
	@Override
	public boolean equals(Object obj) {
	    if (this == obj) return true;
	    if (obj == null) return false;
	    if (this.getClass() != obj.getClass()) return false;

	    Person other = (Person) obj;
	    return this.id == other.id;
	}

	@Override
	public int hashCode() {
	    return Integer.hashCode(id);
	}
	
	@Override
	public String toString() {
		return "Name : " + this.getName() + " FirstName : " + this.getFirstname() + " Phone : " + this.getTel() +
				" Id : " + this.getId() + " password : " + this.getPassword() + " username : " + this.getUsername();
	}
	
	public static int LogIn(String un, String pwd) 
	{
		PersonDAO pdao = new PersonDAO(ProjetConnection.getInstance());
		return pdao.LogIn(un, pwd);
	}
	
	public static Person CreatePerson(String username) 
	{
		PersonDAO pd = new PersonDAO(ProjetConnection.getInstance());
		return pd.CreatePerson(username);
		
	}
	

	public int getIdFromDataBase(Person p) 
	{
		PersonDAO pd = new PersonDAO(ProjetConnection.getInstance());
		return pd.getId(p);
	}

}
