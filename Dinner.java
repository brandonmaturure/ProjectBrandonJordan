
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

    public int getNumberOfServings()
    {
        return numberOfServings;
    }
}

    