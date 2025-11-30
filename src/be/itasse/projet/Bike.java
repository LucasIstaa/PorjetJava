package be.itasse.projet;

import java.util.*;

import javax.sound.midi.Track;

import be.itasse.projet.DAO.BikeDAO;
import be.itasse.projet.DAO.ProjetConnection;

public class Bike 
{
	private int id;
	private double weight;
	private Category type;
	private double length;
	private Member owner;
	private Vehicle vehicleTaken;
	private List<Inscription> inscriptions = new ArrayList<Inscription>();
	
	public int getId() 
	{
		return this.id;
	}
	
	public void setIdFromDataBase() 
	{
		BikeDAO bd = new BikeDAO(ProjetConnection.getInstance());
		this.id = bd.getIdFromDataBase(this);
	}
	
	public double getWeight() 
	{
		return this.weight;
	}
	
	public double getLength() 
	{
		return this.length;
	}
	
	public String getType() 
	{
		if (this.type instanceof Cross) return "Cross";
	    if (this.type instanceof Downhill) return "Downhill";
	    if (this.type instanceof Trial) return "Trial";
	    if (this.type instanceof RoadBike) return "RoadBike";

	    return "Unknown";
	}
	
	public Member getOwner() 
	{
		return owner;
	}
	
	public Vehicle getVehicleTaken() 
	{
		return this.vehicleTaken;
	}
	
	public List<Inscription> getInscriptions()
	{
		return this.inscriptions;
	}
	
	public void setWeight(double d) 
	{
		if(d>0) 
		{
			this.weight = d;
		}
	}
	
	public void setLength(double d) 
	{
		if(d>0) 
		{
			this.length = d;
		}
	}
	
	public void setType(Category c) 
	{
		this.type = c;
	}
	
	public void setOwner(Member m) 
	{
		this.owner = m;
	}
	
	public void setVehicleTaken(Vehicle v) 
	{
		this.vehicleTaken = v;
	}
	
	public void addInscription(Inscription i) 
	{
		if(!inscriptions.contains(i)) 
		{
			inscriptions.add(i);
		}
	}
	
	public boolean removeInscription(Inscription i) 
	{
		if(inscriptions==null) {return false;}
		else {return inscriptions.remove(i);}
	}
	
	public Bike(Category c,double weight, double length) 
	{
		setType(c);
		setWeight(weight);
		setLength(length);
		
	}
	
	@Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Bike b = (Bike) o;
        return Double.compare(weight, b.getWeight()) == 0 &&
        		Double.compare(length, b.getLength()) == 0 &&
        		Objects.equals(type, b.getType()) &&
        		Objects.equals(owner.getId(), b.getOwner().getId());
    }

    @Override
    public int hashCode() {
        return Objects.hash(weight, length, type, owner);
    }
    
    @Override
    public String toString() {
    	
    	return "Weight : " + this.getWeight() + " Lenght : " + this.getLength() + " Category : " + this.getType();
    }
    
    public boolean CreateBike() 
    {
    	BikeDAO bd = new BikeDAO(ProjetConnection.getInstance());
    	return bd.create(this);
    }
    
}
