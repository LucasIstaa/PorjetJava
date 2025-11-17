package be.itasse.projet;

public class Vehicle 
{
	private int seatNumber;
	private int bikeSpotNumber;
	
	public int getSeatNumber() 
	{
		return this.seatNumber;
	}
	
	public int getBikeSpotNumber() 
	{
		return this.bikeSpotNumber;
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

}
