
/**
 * Write a description of class Dinner here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */

public class Dinner extends Recipe
{
    private int numberOfServings;

    public Dinner(String title, int preparationTime,
                  String instructions, int numberOfServings)
    {
        super(title, preparationTime, instructions);
        this.numberOfServings = numberOfServings;
    }

    public String getCategory()
    {
        return "Dinner";
    }

    public void setNumberOfServings(int numberOfServings)
    {
    this.numberOfServings = numberOfServings;
    }
    public boolean equals(Object obj)
    {
    if (!(obj instanceof Dinner))
    {
        return false;
    }

    Dinner other = (Dinner) obj;

    return super.equals(other)
           && numberOfServings == other.numberOfServings;
    }
    public int getNumberOfServings()
    {
    return numberOfServings;
    }
}

    