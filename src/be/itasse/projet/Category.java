package be.itasse.projet;

public abstract class Category 
{
	static private int CategoryCounter = 0;
	private int num;
	
	public Category() 
	{
		CategoryCounter++;
		this.num = CategoryCounter;
	}

}
