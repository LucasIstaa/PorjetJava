package be.itasse.projet;

public abstract class Person 
{
	private String name;
	private String firstname;
	private String tel;
	private int id;
	private String password;
	static private int PersonCounter = 0;
	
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
	
	public Person(String n, String f, String t, String p) 
	{
		PersonCounter++;
		setName(n);
		setFirstname(f);
		setTel(t);
		setPassword(p);
		this.id = PersonCounter;
	}

}
