package be.itasse.projet;

import java.util.Objects;

public abstract class MountainBike extends Category
{
	public MountainBike(Calendar c) 
	{
		super(c);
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

}
