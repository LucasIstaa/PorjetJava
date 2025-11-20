package be.itasse.projet;

import java.lang.ref.Cleaner.Cleanable;
import java.util.*;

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
}
