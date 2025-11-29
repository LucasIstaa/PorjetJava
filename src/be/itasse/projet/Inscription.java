package be.itasse.projet;

import java.util.Objects;

import be.itasse.projet.DAO.InscriptionDAO;
import be.itasse.projet.DAO.ProjetConnection;

public class Inscription 
{
	private boolean isPassenger;
	private boolean isDriver;
	private Member member;
	private Bike bikeUsed;
	private Ride ride;
	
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
	
	public Inscription(boolean p, boolean d, Ride r, Member m,Bike b) 
	{
		setIsPassenger(p);
		setRide(r);
		setIsDriver(d);
		r.addInscription(this);
		setMember(m);
		setBikeUsed(b);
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

	public boolean Create() 
	{
		InscriptionDAO id = new InscriptionDAO(ProjetConnection.getInstance());
		return id.create(this);
	}
	
}
