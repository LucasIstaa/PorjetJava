package be.itasse.projet;

import java.util.Objects;

public class Treasurer extends Person 
{
	public Treasurer(String n, String f, String t,String p,String un) 
	{
		super(n,f,t,p,un);
		this.setIsManager(false);
		this.setIsTreasurer(true);
	}
	
	@Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Treasurer t = (Treasurer) o;
        return this.getId()==t.getId();
        		
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.getId());
    }

}
