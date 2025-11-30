package be.itasse.projet;

import java.util.List;
import java.util.Objects;

import be.itasse.projet.DAO.PersonDAO;
import be.itasse.projet.DAO.ProjetConnection;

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
    
    public List<Member> getAllMembers()
    {
    	PersonDAO d = new PersonDAO(ProjetConnection.getInstance());
    	return d.getAllMembers();
    }
    
    public List<Member> getAllMembersHasntPayed()
    {
    	PersonDAO d = new PersonDAO(ProjetConnection.getInstance());
    	return d.getAllMembersHasntPayed();
    }
    
    public boolean claimFee(Member m) 
    {
    	double fee = 20 + 5 * m.getCategories().size();
    	if( m.SubstractToBalance(fee)) 
    	{
    		return m.haspayed();
    	}
    	return false;
    }

}
