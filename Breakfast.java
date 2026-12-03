
/**
 * Write a description of class Breakfast here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */


public class Breakfast extends Recipe
{
    private boolean quickPreparation;

    public Breakfast(String title, int preparationTime,
                     String instructions,
                     boolean quickPreparation)
    {
        super(title, preparationTime, instructions);
        this.quickPreparation = quickPreparation;
    }

    public String getCategory()
    {
        return "Breakfast";
    }

    public boolean isQuickPreparation()
    {
        return quickPreparation;
    }

}