package be.itasse.projet;

import java.time.LocalDateTime;

public class Ride 
{
	private static int RideCounter = 0;
	private int num;
	public static final String startPlace = "Addresse de départ";
	private LocalDateTime startDate;
	private double fee;
	
	public int getNum() 
	{
		return this.num;
	}
	
	public LocalDateTime getStartDate() 
	{
		return this.startDate;
	}
	
	public double getFee() 
	{
		return this.fee;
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
}
