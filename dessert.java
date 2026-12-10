
/**
 * Write a description of class dessert here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class dessert extends Recipe
{
    // instance variables - replace the example below with your own
    private boolean requiresRefrigeration;
    

    /**
     * Constructor for objects of class dessert
     */
    
    
    public dessert(String title, int preparationTime, String instructions, boolean requiresRefrigeration)
    {
                super (title, preparationTime, instructions);
                this.requiresRefrigeration = requiresRefrigeration;
    
    }
    public void setRequiresRefrigeration(boolean value)
    {
    this.requiresRefrigeration = value;
   }
     
    public String getCategory(){
        return "Dessert";
        }
    
    public boolean requiresRefrigeration(){
        return requiresRefrigeration;
        }
     public void showAllRecipes(RecipeBook book)
    {
    for (Recipe recipe : book.getDessertRecipes())
    {
        recipe.displayRecipe();
    }
    }
    public boolean equals(Object obj)
    {
    if (!(obj instanceof dessert))
    {
        return false;
    }

    dessert other = (dessert) obj;

    return super.equals(other)
           && requiresRefrigeration == other.requiresRefrigeration;
    }
}