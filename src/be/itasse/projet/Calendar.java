package be.itasse.projet;

import java.lang.ref.Cleaner.Cleanable;
import java.util.*;

import be.itasse.projet.DAO.CategoryDAO;
import be.itasse.projet.DAO.ProjetConnection;
import be.itasse.projet.DAO.RideDAO;

public class Calendar implements Cleanable 
{
	private List<Ride> rides = new ArrayList<Ride>();
	private Category category;
	
	public List<Ride> getRides()
	{
		return this.rides;
	}
	
	public Category getCategory() 
	{
		return this.category;
	}
	
	public void addRide(Ride r) 
	{
		if(!rides.contains(r)) 
		{
			rides.add(r);	
		}
		
		
		
	}
	
	public boolean removeRide(Ride r) 
	{
		if(rides==null) {return false;}
		else {return rides.remove(r);}
	}
	
	public void setCategory(Category c) 
	{
		this.category = c;
		
	}
	
	public Calendar() 
	{
	}
	
	@Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Calendar c = (Calendar) o;
        return Objects.equals(getCategory(),c.getCategory());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getCategory());
    }

    @Override
    public void clean() {
    	//ajouter suppression dans db
    	
    }
    
    public void loadRides() 
    {
		RideDAO rd = new RideDAO(ProjetConnection.getInstance());
		rd.getRidesByCategory( this);
    }
    
    public void getRidesInDataBase()
    {
    	RideDAO rd = new RideDAO(ProjetConnection.getInstance());
    	List<Ride> r= rd.getRidesByCategory(this);
    	for(Ride ri : r) 
    	{
    		this.addRide(ri);
    		System.out.println(ri.toString());
    	}
    }
}
