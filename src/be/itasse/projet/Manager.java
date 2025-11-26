package be.itasse.projet;

import java.util.Objects;

public class Manager extends Person 
{
	private Category category;
	
	
	
	public Category getCategory() 
	{
		return this.category;
	}
	
	public void setCategory(Category c) 
	{
		this.category = c;
	}
	
	public Manager(String n, String f, String t, String p,String un, Category c) 
	{
		super(n,f,t,p,un);
		setCategory(c);
		c.setManager(this);
		this.setIsManager(true);
		this.setIsTreasurer(false);
	}
	

	@Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Manager m = (Manager) o;
        return this.getId()==m.getId();
        		
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.getId());
    }
    
    @Override
	public String toString() {
		return "Name : " + this.getName() + " FirstName : " + this.getFirstname() + " Phone : " + this.getTel() +
				" Id : " + this.getId() + " password : " + this.getPassword() + " username : " + this.getUsername() +  " Category : " + this.getCategory().toString();
	}
}
