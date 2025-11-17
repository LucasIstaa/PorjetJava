package be.itasse.projet;

public class Member extends Person
{
	private double balance;
	
	public double getBalance() 
	{
		return this.balance;
	}
	
	public void setBalance(double b) 
	{
		this.balance = b;
	}
	
	public Member(String n, String f, String t,String p, double b)
			{
				super(n,f,t,p);
				setBalance(b);
				
			}

}
