package be.itasse.projet;

import java.util.Objects;

import be.itasse.projet.DAO.InscriptionDAO;
import be.itasse.projet.DAO.ProjetConnection;

public class Inscription 
{
	private int id;
	private boolean isPassenger;
	private boolean isDriver;
	private Member member;
	private Bike bikeUsed;
	private Ride ride;
	
	public int getId() 
	{
		return this.id;
	}
	
	public void setId(int id) 
	{
		this.id=id;
	}
	
	public boolean getIsDriver() 
	{
		return this.isDriver;
	}
	
	public void setIsDriver(boolean b) 
	{
		this.isDriver = b;
	}
	
	public boolean getIsPassenger() 
	{
		return this.isPassenger;
	}
	
	public Member getMember() 
	{
		return this.member;
	}
	
	public Bike getBikeUsed() 
	{
		return this.bikeUsed;
	}
	
	public Ride getRide() 
	{
		return this.ride;
	}
	
	public void setMember(Member m) 
	{
		this.member = m;
	}
	
	public void setIsPassenger(boolean b) 
	{
		this.isPassenger = b;
	}
	
	
	public void setBikeUsed(Bike b) 
	{
		this.bikeUsed = b;
		
		if(b!=null) 
		{
			b.addInscription(this);
		}
		
	}
	
	public void setRide(Ride r) 
	{
		this.ride = r;
	}
	
	//getinscriptedto
	public Inscription(boolean p, boolean d, Ride r, Member m,Bike b) 
	{
		setIsPassenger(p);
		setRide(r);
		setIsDriver(d);
		r.addInscription(this);
		setMember(m);
		setBikeUsed(b);

	}
	
	public Inscription(boolean p, boolean d, Ride r, Member m,Bike b, int id) 
	{
		setIsPassenger(p);
		setRide(r);
		setIsDriver(d);
		r.addInscription(this);
		setMember(m);
		setBikeUsed(b);
		setId(id);
	}
	
	@Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Inscription i = (Inscription) o;
        return Objects.equals(this.getMember(), i.getMember()) &&
        		Objects.equals(this.getRide(), i.getRide());
        		
    }

    @Override
    public int hashCode() {
        return Objects.hash(member,ride);
    }
    
    @Override
    public String toString() {
    	if(getBikeUsed() == null) 
    	{
    		return "IsPassenger : " + getIsPassenger() + "   IsDriver : " + getIsDriver() + "   Bike : no bike"  + "   Ride : " + getRide().toString();
    	}
    	return "IsPassenger : " + getIsPassenger() + "   IsDriver : " + getIsDriver() + "   Bike : " + getBikeUsed().toString() + "   Ride : " + getRide().toString();
    
    }

	public boolean Create() 
	{
		
		InscriptionDAO id = new InscriptionDAO(ProjetConnection.getInstance());
		boolean ok = id.create(this);
		if(ok) 
		{
			member.addInscription(this);
			setId(getIdFromDataBase());
		}
		return ok;
	}
	
	public boolean Delete() 
	{
		InscriptionDAO d = new InscriptionDAO(ProjetConnection.getInstance());
		boolean ok= d.delete(this);
		if(ok) 
		{
			this.ride.removeInscription(this);
			this.member.removeInscription(this);
		}
		return ok;
	}
	
	public int getIdFromDataBase() 
	{
		InscriptionDAO d = new InscriptionDAO(ProjetConnection.getInstance());
		return d.getIdFromDataBase(this);
	}
	
	public boolean update() 
	{
		InscriptionDAO d = new InscriptionDAO(ProjetConnection.getInstance());
		return d.update(this);
	}
	
}
