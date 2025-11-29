package be.itasse.projet;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

import be.itasse.projet.DAO.ProjetConnection;
import be.itasse.projet.DAO.RideDAO;

public class Ride 
{
	private int num;
	int id;
	public static final String startPlace = "Addresse du club";
	private LocalDateTime startDate;
	private double fee;
	private List<Vehicle> vehicles = new ArrayList<Vehicle>();
	private List<Inscription> inscriptions = new ArrayList<Inscription>();
	private Calendar calendar;
	
	public int getNum() 
	{
		return this.num;
	}
	
	public int getId() 
	{
		return this.id;
	}
	
	public void setId(int id) 
	{
		this.id = id;
	}
	
	public LocalDateTime getStartDate() 
	{
		return this.startDate;
	}
	
	public double getFee() 
	{
		return this.fee;
	}
	
	public List<Vehicle> getVehicles()
	{
		return this.vehicles;
	}
	
	public List<Inscription> getInscriptions()
	{
		return this.inscriptions;
	}
	
	public Calendar getCalendar() 
	{
		return this.calendar;
	}
	
	public void setStartDate(LocalDateTime d) 
	{
		if(d.isBefore(LocalDateTime.now())) 
		{
			throw new IllegalArgumentException("La date doit être egale à maitenant ou plsu grande");
		}
		else 
		{
			this.startDate = d;
		}
	}
	
	public void setFee(double d) 
	{
		if(d>=0) 
		{
			this.fee = d;
		}
	}
	
	public void addVehicle(Vehicle v) 
	{
		if(!vehicles.contains(v)) 
		{
			vehicles.add(v);
		}
	}
	
	public boolean removeVehicle(Vehicle r) 
	{
		if(vehicles==null) {return false;}
		else {return vehicles.remove(r);}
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
	
	public void setCalendar(Calendar c) 
	{
		this.calendar = c;
	}
	
	//pour add
	public Ride(LocalDateTime start, double f, Calendar c) 
	{
		setCalendar(c);
		setStartDate(start);
		setFee(f);
		c.addRide(this);
	}
	
	//pour get
	public Ride(LocalDateTime start, double f, Calendar c, int i) 
	{
		setCalendar(c);
		setStartDate(start);
		setFee(f);
		c.addRide(this);
		setId(i);
	}
	
	@Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Ride r = (Ride) o;
        return getId() == r.getId();
        		
    }

    @Override
    public int hashCode() {
        return Objects.hash(num);
    }
    
    @Override
    public String toString() {
    	DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
    	String time = this.getStartDate().format(formatter);
    	
    	return "Id : " + this.getId() + "   Category : " + this.getCalendar().getCategory().getClass().getSimpleName()+"   Start place : " + this.startPlace + "   Start Date : " + time + "   Fee : " + this.getFee() ;
    
    }
    
    public boolean Create() 
    {
    	RideDAO rd = new RideDAO(ProjetConnection.getInstance());
    	return rd.create(this);
    }
    
    public boolean Delete() 
    {
    	RideDAO rd = new RideDAO(ProjetConnection.getInstance());
    	this.calendar.removeRide(this);
    	return rd.delete(this);
    }
    
    public boolean modify(LocalDateTime t, double f) 
    {
    	this.setFee(f);
    	this.setStartDate(t);
    	RideDAO rd = new RideDAO(ProjetConnection.getInstance());
    	return rd.update(this);
    }
}
