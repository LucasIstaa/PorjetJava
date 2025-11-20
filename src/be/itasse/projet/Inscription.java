package be.itasse.projet;

import java.util.Objects;

public class Inscription 
{
	private boolean isPassenger;
	private boolean hasBike;
	private Member member;
	private Bike bikeUsed;
	private Ride ride;
	
	public boolean getHasBike() 
	{
		return this.hasBike;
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
	
	public void setHasBike(boolean b) 
	{
		this.hasBike = b;
	}
	
	public void setBikeUsed(Bike b) 
	{
		this.bikeUsed = b;
		setHasBike(true);
		b.addInscription(this);
	}
	
	public void setRide(Ride r) 
	{
		this.ride = r;
	}
	
	public Inscription(boolean p, boolean b, Ride r, Member m) 
	{
		setIsPassenger(p);
		setHasBike(b);
		setRide(r);
		r.addInscription(this);
		setMember(m);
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

	
	
}
