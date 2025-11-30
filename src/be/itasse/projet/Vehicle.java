package be.itasse.projet;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import be.itasse.projet.DAO.ProjetConnection;
import be.itasse.projet.DAO.VehicleDAO;


public class Vehicle 
{
	private int id = 0;
	private String brand;
	private int seatNumber;
	private int bikeSpotNumber;
	private Member driver;
	private List<Member> passengers = new ArrayList<Member>();
	private List<Bike> bikes = new ArrayList<Bike>();
	private List<Ride> rides = new ArrayList<Ride>();
	
	public int getId() 
	{
		return this.id;
	}
	
	public void setIdFRomDataBase() 
	{
		VehicleDAO vd = new VehicleDAO(ProjetConnection.getInstance());
		setId(vd.getIdFromDataBase(this.driver));
	}
	
	public String getBrand() 
	{
		return this.brand;
	}
	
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
	
	public void setBrand(String brand) 
	{
		this.brand = brand;
	}
	
	public void setId(int i) 
	{
		this.id  = i;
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
	
	public Vehicle(Member driver, int nseats, int nbikes,String brand, int id) 
	{
		setDriver(driver);
		setSeatNumber(nseats);
		setBikeSpotNumber(nbikes);
		driver.setVehicle(this);
		setBrand(brand);
		setId(id);
	}
	
	public Vehicle(Member driver, int nseats, int nbikes,String brand) 
	{
		setDriver(driver);
		setSeatNumber(nseats);
		setBikeSpotNumber(nbikes);
		driver.setVehicle(this);
		setBrand(brand);
	}
	
	@Override
	public String toString() {
		return "Id : " + this.getId() + " Seat number : " + this.getSeatNumber() + " Bike number : " + this.getBikeSpotNumber() + " Brand : " + this.getBrand()+
				" Driver : " + this.getDriver().toString();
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
    
    public boolean delete() 
    {
    	VehicleDAO vd = new VehicleDAO(ProjetConnection.getInstance());
    	boolean ok =  vd.delete(this);
    	if(ok) {this.getDriver().setVehicle(null);}
    	return ok;
    	
    }
    
    public boolean Create(Member m) {
        VehicleDAO vd = new VehicleDAO(ProjetConnection.getInstance());
        this.setDriver(m);
        boolean ok = vd.create(this);
        boolean ok2 = false;
        if(ok) {
            ok2 = vd.updatePerson(this);
        }
        return ok && ok2;
    }

}
