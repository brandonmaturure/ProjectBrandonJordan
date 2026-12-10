
/**
 * Write a description of class lunch here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class lunch extends Recipe
{
    // instance variables - replace the example below with your own
private boolean portable;

/**
     * Constructor for objects of class lunch
     */
    public lunch(String title, int preparationTime, String instructions, boolean portable)
    {
        super (title, preparationTime, instructions);
        this.portable = portable;
    }
    public void setPortable(boolean portable)
{
    this.portable = portable;
}
public void showAllRecipes(RecipeBook book)
{
    for (Recipe recipe : book.getLunchRecipes())
    {
        recipe.displayRecipe();
    }
}
public String getCategory(){
        return "Lunch";
    }
public boolean isPortable(){
        return portable;
    }
    public boolean equals(Object obj)
    {
    if (!(obj instanceof lunch))
    {
        return false;
    }

    lunch other = (lunch) obj;

    return super.equals(other)
           && portable == other.portable;
}  
}