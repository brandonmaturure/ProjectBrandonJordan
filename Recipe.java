import java.util.ArrayList;

/**
 * Write a description of class Recipe here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Recipe
{
    // instance variables - replace the example below with your own
    private String title;
    private String category;
    private ArrayList<String> ingredients;
    private int preparationTime;
    private String instructions;

/**
     * Constructor for objects of class Recipe
     */
    public Recipe(String title, int preparationTime, String instructions)
    {
       this.title= title;
       this.preparationTime= preparationTime;
       this.instructions = instructions;
       this.category = "General";
       this.ingredients = new ArrayList<String>();
       
       
       
    }
    public void displayRecipe()
{
    System.out.println("Title: " + title);
    System.out.println("Category: " + getCategory());
    System.out.println("Ingredients: " + ingredients);
    System.out.println("Preparation time: " + preparationTime + " minutes");
    System.out.println("Instructions: " + instructions);
    System.out.println("------------------");
}
    
    public String getTitle(){
        return title;
    }
    public ArrayList<String> getIngredients(){
            return ingredients;
        }
    public int getpreparationtime(){
            return preparationTime;
        }
    public String getInstructions(){
            return instructions;
    }
    public void addIngredient(String ingredient){
                    ingredients.add(ingredient);
                }
             public String getRecipeDetails()
    {
        return "Title: " + title
            + "\nCategory: " + getCategory()
            + "\nIngredients: " + ingredients
            + "\nPreparation time: " + preparationTime
            + " minutes"
            + "\nInstructions: " + instructions;
    }
    
public String getCategory(){
        return category;
            }
    public void setCategory(String category)
{
    this.category = category;
}      

        }
        


