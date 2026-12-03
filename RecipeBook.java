import java.util.ArrayList;
import java.util.Random;

/**
 * Write a description of class RecipeBook here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class RecipeBook
{
    private String title;
    private ArrayList<Recipe> recipes;
    private int preparationTime;
    private String instructions;   

    /**
     * Constructor for objects of class RecipeBook
     */
    public RecipeBook(String title)
    {
        this.title= title;
        recipes= new ArrayList<>();
    }

    
    public void addRecipe( String title,Recipe recipe)
    {
        recipes.add(new Recipe(title,preparationTime, instructions));
        recipes.add(recipe);
    }
    
    public boolean removeRecipe(String title){
        for ( int i = 0; i < recipes.size() ; i++){
            if ( recipes.get(i).getTitle().equals(title)){
                recipes.remove(i);
                return true;
            }
        }
        return false;
    }
    
    public Recipe searchRecipe(String title)
    {
    for (Recipe recipe : recipes)
    {
        if (recipe.getTitle().equals(title))
        {
            return recipe;
        }
    }
    return null;
    }
    
    public void displayAllRecipes()
    {
    for (Recipe recipe : recipes)
    {
        System.out.println(recipe.getRecipeDetails());
        System.out.println("----------------");
    }
    }
    public ArrayList<Recipe> filterByCategory(String category)
    {
    ArrayList<Recipe> result = new ArrayList<>();

    for (Recipe recipe : recipes)
    {
        if (recipe.getCategory().equals(category))
        {
            result.add(recipe);
        }
    }

    return result;
    }    
    public Recipe suggestRecipe(String category)
    {
    ArrayList<Recipe> result = filterByCategory(category);

    if (result.size() > 0)
    {
        Random random = new Random();
        int index = random.nextInt(result.size());

        return result.get(index);
    }

    return null;
    }
}