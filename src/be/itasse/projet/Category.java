package be.itasse.projet;

import java.lang.ref.Cleaner.Cleanable;
import java.util.*;

public abstract class Category implements Cleanable
{
	static private int CategoryCounter = 0;
	private int num;
	private Manager manager;
	private List<Member> members = new ArrayList<Member>();
	private Calendar calendar;
	
	public Category(Calendar c) 
	{
		CategoryCounter++;
		this.num = CategoryCounter;
		setCalendar(c);
		c.setCategory(this);
	}
	
	public int getNum() 
	{
		return this.num;
	}
	
	public Manager getManager() 
	{
		return this.manager;
	}
	
	public Calendar getCalendar() 
	{
		return this.calendar;
	}
	
	public List<Member> getMembers()
	{
		return members;
	}
	
	public void setManager(Manager m) 
	{
		this.manager = m;
	}
	
	public void addMember(Member m) 
	{
		if(!members.contains(m)) 
		{
			members.add(m);
			
		}
	}
	
	public boolean removeMember(Member r) 
	{
		if(members==null) {return false;}
		else {return members.remove(r);}
	}
	
	private void setCalendar(Calendar c) 
	{
		this.calendar = c;
	}
	
	
	
	@Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Category c = (Category) o;
        return Objects.equals(this.getNum(),c.getNum());
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.getNum());
    }

    
    @Override
    public void clean() {
    	if (calendar != null) {
            calendar.clean();
            calendar = null;
        }
    	
    	//ajouter suppression dans db
    	
    }
}
