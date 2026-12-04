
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
    public void showAllRecipes(RecipeBook book)
    {
    for (Recipe recipe : book.getBreakfastRecipes())
    {
        recipe.displayRecipe();
    }
    }
    public String getCategory()
    {
        return "Breakfast";
    }
    public boolean isQuickPreparation(){
    return quickPreparation;
    }

    public void setQuickPreparation(boolean quickPreparation)
    {
    this.quickPreparation = quickPreparation;
}
    public boolean equals(Object obj)
{
    if (!(obj instanceof Breakfast))
    {
        return false;
    }

    Breakfast other = (Breakfast) obj;

    return super.equals(other)
           && quickPreparation == other.quickPreparation;
}
}