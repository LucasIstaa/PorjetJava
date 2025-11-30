package be.itasse.projet;

import java.time.LocalDate;
import java.util.*;

import be.itasse.projet.DAO.BikeDAO;
import be.itasse.projet.DAO.InscriptionDAO;
import be.itasse.projet.DAO.MemberDAO;
import be.itasse.projet.DAO.PersonDAO;
import be.itasse.projet.DAO.ProjetConnection;
import be.istasse.projet.*;

public class Member extends Person
{
	private double balance;
	LocalDate inscription_date;
	private List<Category> categories = new ArrayList<Category>();
	private List<Inscription> inscriptions = new ArrayList<Inscription>();
	private List<Bike> bikes = new ArrayList<Bike>();
	private Vehicle vehicle;
	
	
	public void setBalance(double b) 
	{
		this.balance = b;
	}
	
	public void setInscriptionDate(LocalDate t) 
	{
		this.inscription_date = t;
	}
	
	public LocalDate getInscriptionDate() 
	{
		return this.inscription_date;
	}
	
	public void setId() 
	{
		super.setId();
	}
	
	public int getId() 
	{
		return super.getId();
	}
	
	public void addCategory(Category c) 
	{
		if(!categories.contains(c)) 
		{
			categories.add(c);
		}
		else 
		{
			System.out.println("deja la	");
		}
	}
	
	public boolean removeCategory(Category r) 
	{
		if(categories==null) {return false;}
		else {return categories.remove(r);}
	}
	
	public void addInscription(Inscription i) 
	{
		if(!inscriptions.contains(i)) 
		{
			inscriptions.add(i);
		}
	}
	
	public boolean removeInscription(Inscription r) 
	{
		if(inscriptions==null) {return false;}
		else {return inscriptions.remove(r);}
	}
	
	public boolean addBike(Bike b) 
	{
		if(!bikes.contains(b)) 
		{
			bikes.add(b);
			return true;
		}
		return false;
	}
	
	public boolean removeBike(Bike r) 
	{
		if(bikes==null) {return false;}
		else {return bikes.remove(r);}
	}
	
	public void setVehicle(Vehicle v) 
	{
		this.vehicle = v;
	}
	
	public List<Category> getCategories()
	{
		return categories;
	}
	
	public List<Inscription> getInscriptions()
	{
		return this.inscriptions;
	}
	

	public double getBalance() 
	{
		return this.balance;
	}
	
	public List<Bike> getBikes()
	{
		return bikes;
	}
	
	public Vehicle getVehicle() 
	{
		return this.vehicle;
	}
	

	
	public Member(String n, String f, String t,String p,String un, double balance,List<Category> c, List<Bike> bi, LocalDate ti)
	{
		super(n,f,t,p,un);
		setBalance(balance);
		for(Category ca : c) {addCategory(ca);}
		for(Bike b : bi) 
		{
			this.addBike(b);
			b.setOwner(this);
			b.setIdFromDataBase();
		}
		this.setIsManager(false);
		this.setIsTreasurer(false);
		this.setInscriptionDate(ti);
		getInscriptionFromDataBase();
	}
	
	
	//Account creation constructor
	public Member(String n, String f, String t,String p,String un,List<Category> c, Bike bi, LocalDate inscriptiondate)
	{
		super(n,f,t,p,un);
		setBalance(0);
		for(Category ca : c) {addCategory(ca);}
		this.addBike(bi);
		bi.setOwner(this);
		this.setIsManager(false);
		this.setIsTreasurer(false);
		setInscriptionDate(inscriptiondate);
		getInscriptionFromDataBase();
	}
	
	@Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Member m = (Member) o;
        return this.getId()==m.getId();
        		
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.getId());
    }
    
    @Override
    public String toString() {
    	return "Name : " + this.getName() + " FirstName : " + this.getFirstname() + " Phone : " + this.getTel() +
				" balance :" + this.getBalance()+
				" Inscription date : " + this.getInscriptionDate().toString();
    }
    
    public boolean CreateAccount(Member m) 
    {
    	MemberDAO md = new MemberDAO(ProjetConnection.getInstance());
    	boolean ok = md.create(m);
    	boolean ok2 = false;
    	boolean ok3 = false;
    	BikeDAO bd = new BikeDAO(ProjetConnection.getInstance());
    	for(Bike b : m.getBikes()) 
    	{
    		 ok2 = bd.create(b);
    	}
    	
    	ok3 = md.RegisterCategory(m);
    	
    	if(ok==true && ok2 ==true && ok3) 
    	{
    		return true;
    	}
    	return false;
    }
	
    public boolean AccountExist() 
    {
    	PersonDAO pd = new PersonDAO(ProjetConnection.getInstance());
    	if(pd.getId(this) != -1) 
    	{
    		return true;
    	}
    	return false;
    }
    
    public boolean UsernameExist(Member m) 
    {
    	MemberDAO md = new MemberDAO(ProjetConnection.getInstance());
    	return md.UsernameExist(m);
    	
    }
    
    public boolean RegisterCategory() 
    {
    	MemberDAO md = new MemberDAO(ProjetConnection.getInstance());
    	return md.RegisterCategory(this);
    }
    
    public boolean getVehicleDataBase() 
    {
    	MemberDAO md = new MemberDAO(ProjetConnection.getInstance());
    	return md.getVehicle(this);
    }
    
    public boolean AddToBalance(double amount) 
    {
    	MemberDAO md = new MemberDAO(ProjetConnection.getInstance());
    	this.balance = balance+amount;
    	return md.UpdateBalance(this);
    }
    
    public boolean SubstractToBalance(double amount) 
    {
    	MemberDAO md = new MemberDAO(ProjetConnection.getInstance());
    	this.balance = balance-amount;
    	return md.UpdateBalance(this);
    }
    
    public boolean addCategoryToDataBase() 
    {
    	MemberDAO md = new MemberDAO(ProjetConnection.getInstance());
    	return md.RegisterCategory(this);
    }
    
    public boolean DeleteCategory(List<Category> l) 
    {
    	MemberDAO md = new MemberDAO(ProjetConnection.getInstance());
    	return md.DeleteCategories(l, this.getId());
    }
    
    public void getInscriptionFromDataBase() 
    {
    	InscriptionDAO id = new InscriptionDAO(ProjetConnection.getInstance());
    	List<Inscription> i =id.getInscription(this);
    	for(Inscription is : i) 
    	{
    		this.addInscription(is);
    	}
    }
    
    public boolean haspayed() 
    {
    	MemberDAO md = new MemberDAO(ProjetConnection.getInstance());
    	return md.HasPayed(this);
    }
    
}
