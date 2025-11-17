package be.itasse.projet;

public class Bike 
{
	private double weight;
	private Category type;
	private double length;
	
	public double getWeight() 
	{
		return this.weight;
	}
	
	public double getLength() 
	{
		return this.length;
	}
	
	public Category getType() 
	{
		return this.type;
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
}
