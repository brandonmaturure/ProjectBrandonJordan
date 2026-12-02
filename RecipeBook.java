import java.util.ArrayList;

/**
 * Write a description of class RecipeBook here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class RecipeBook
{
    // instance variables - replace the example below with your own
    private Recipe r;
    private String title;
    private ArrayList<Recipe> recipes;
    

    /**
     * Constructor for objects of class RecipeBook
     */
    public RecipeBook(String title)
    {
        this.title= title;
        ArrayList<Recipe> recipes= new ArrayList<>();
        
        
    }

    /**
     * An example of a method - replace this comment with your own
     *
     * @param  y  a sample parameter for a method
     * @return    the sum of x and y
     */
    public void addRecipe( Recipe recipe)
    {
        recipes.add(recipe);
    }
    
    public boolean removeRecipe(String title){
        for ( int i = 0; i < recipes.size() ; i++){
            
        }
        return false;
    }
}