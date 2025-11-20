package be.itasse.projet;

import java.util.*;

public class Member extends Person
{
	private double balance;
	private List<Category> categories = new ArrayList<Category>();
	private List<Inscription> inscriptions = new ArrayList<Inscription>();
	private List<Bike> bikes = new ArrayList<Bike>();
	private Vehicle vehicle;
	
	
	public void setBalance(double b) 
	{
		this.balance = b;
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
	
	public void addBike(Bike b) 
	{
		if(!bikes.contains(b)) 
		{
			bikes.add(b);
		}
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
	
	public Member(String n, String f, String t,String p, double b, Category c, Bike bi)
	{
		super(n,f,t,p);
		setBalance(b);
		addCategory(c);
		addBike(bi);
		bi.setOwner(this);
	}
	
}
