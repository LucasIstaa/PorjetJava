package be.itasse.projet;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;


public class Vehicle 
{
	private int seatNumber;
	private int bikeSpotNumber;
	private Member driver;
	private List<Member> passengers = new ArrayList<Member>();
	private List<Bike> bikes = new ArrayList<Bike>();
	private List<Ride> rides = new ArrayList<Ride>();
	
	public int getSeatNumber() 
	{
		return this.seatNumber;
	}
	
	public int getBikeSpotNumber() 
	{
		return this.bikeSpotNumber;
	}
	
	public Member getDriver() 
	{
		return this.driver;
	}
	
	public List<Member> getPassengers()
	{
		return this.passengers;
	}
	
	public List<Bike> getBikes()
	{
		return this.bikes;
	}
	
	public List<Ride> getRides()
	{
		return rides;
	}
	
	public void setSeatNumber (int i) 
	{
		if(i>=0) 
		{
			this.seatNumber = i;
		}
	}
	
	public void setBikeSpotNumber(int i) 
	{
		if(i>=0) 
		{
			this.bikeSpotNumber = i;
		}
	}
	
	public void setDriver(Member m) 
	{
		this.driver = m;
	}
	
	public void addPassenger(Member m) 
	{
		if(!passengers.contains(m)) 
		{
			passengers.add(m);
		}
	}
	
	public boolean removePassenger(Member r) 
	{
		if(passengers==null) {return false;}
		else {return passengers.remove(r);}
	}
	
	public void addBike(Bike b) 
	{
		if(!bikes.contains(b) && bikes.size() <= bikeSpotNumber ) 
		{
			bikes.add(b);
			b.setVehicleTaken(this);
		}
	}
	
	public boolean removeBike(Bike r) 
	{
		if(bikes==null) {return false;}
		else {return bikes.remove(r);}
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
	
	public Vehicle(Member driver, int nseats, int nbikes, Ride r) 
	{
		setDriver(driver);
		setSeatNumber(nseats);
		setBikeSpotNumber(nbikes);
		driver.setVehicle(this);
		addRide(r);
		r.addVehicle(this);
	}
	
	@Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Vehicle v = (Vehicle) o;
        return Integer.compare(seatNumber, v.getSeatNumber()) == 0 &&
        		Integer.compare(bikeSpotNumber, v.getBikeSpotNumber()) == 0 &&
        		Objects.equals(driver, v.getDriver());
        		
    }

    @Override
    public int hashCode() {
        return Objects.hash(seatNumber, bikeSpotNumber,driver);
    }
}
