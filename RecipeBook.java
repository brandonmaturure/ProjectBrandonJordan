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
private ArrayList<Recipe> recipes;
private ArrayList<Recipe> breakfastRecipes;
private ArrayList<Recipe> lunchRecipes;
private ArrayList<Recipe> dinnerRecipes;
private ArrayList<Recipe> dessertRecipes;
public RecipeBook()
{
    recipes = new ArrayList<Recipe>();
    breakfastRecipes = new ArrayList<Recipe>();
    lunchRecipes = new ArrayList<Recipe>();
    dinnerRecipes = new ArrayList<Recipe>();
    dessertRecipes = new ArrayList<Recipe>();

    loadRecipes();
}
public void addRecipe(String title, int preparationTime,
                      String instructions, String category,
                      String... ingredients)
{
    Recipe recipe;

    if (category.equalsIgnoreCase("Breakfast"))
    {
        recipe = new Breakfast(title, preparationTime,
                               instructions, false);

        breakfastRecipes.add(recipe);
    }
    else if (category.equalsIgnoreCase("Lunch"))
    {
        recipe = new lunch(title, preparationTime,
                           instructions, false);

        lunchRecipes.add(recipe);
    }
    else if (category.equalsIgnoreCase("Dinner"))
    {
        recipe = new Dinner(title, preparationTime,
                            instructions, 1);

        dinnerRecipes.add(recipe);
    }
    else if (category.equalsIgnoreCase("Dessert"))
    {
        recipe = new dessert(title, preparationTime,
                             instructions, false);

        dessertRecipes.add(recipe);
    }
    else
    {
        recipe = new Recipe(title, preparationTime,
                            instructions);

        recipe.setCategory(category);
    }

    for (String ingredient : ingredients)
    {
        recipe.addIngredient(ingredient.trim());
    }

    recipes.add(recipe);
}


public ArrayList<Recipe> getRecipes()
{
    return recipes;
}
public void setRecipes(ArrayList<Recipe> recipes)
{
    this.recipes = recipes;

    breakfastRecipes = filterByCategory("Breakfast");
    lunchRecipes = filterByCategory("Lunch");
    dinnerRecipes = filterByCategory("Dinner");
    dessertRecipes = filterByCategory("Dessert");
}
public String toString()
{
    return "RecipeBook: " + recipes.size() + " recipes";
}
public boolean equals(Object obj)
{
    if (!(obj instanceof RecipeBook))
    {
        return false;
    }

    RecipeBook other = (RecipeBook) obj;

    return recipes.equals(other.recipes);
}

    public ArrayList<Recipe> getBreakfastRecipes()
{
    return breakfastRecipes;
}

public ArrayList<Recipe> getLunchRecipes()
{
    return lunchRecipes;
}

public ArrayList<Recipe> getDinnerRecipes()
{
    return dinnerRecipes;
}

public ArrayList<Recipe> getDessertRecipes()
{
    return dessertRecipes;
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
private void loadRecipes()
    {
    addRecipe("Pizza", 30, "Add toppings and bake.",
              "Dinner", "Dough", "Cheese", "Tomato sauce");

    addRecipe("Pasta", 20, "Boil pasta and add sauce.",
              "Dinner", "Pasta", "Tomato sauce", "Parmesan");

    addRecipe("Burger", 25, "Cook meat and assemble burger.",
              "Lunch", "Beef", "Bread", "Cheese", "Lettuce");

    addRecipe("Pancakes", 15, "Mix batter and cook in a pan.",
              "Breakfast", "Flour", "Milk", "Eggs", "Sugar");

    addRecipe("Salad", 10, "Chop and mix vegetables.",
              "Lunch", "Lettuce", "Tomatoes", "Cucumber");

    addRecipe("Omelette", 10, "Beat eggs and cook in a pan.",
              "Breakfast", "Eggs", "Cheese", "Butter");

    addRecipe("Sandwich", 5, "Add ingredients between bread.",
              "Lunch", "Bread", "Turkey", "Cheese");

    addRecipe("Tacos", 20, "Cook filling and fill tortillas.",
              "Dinner", "Tortillas", "Beef", "Cheese");

    addRecipe("Cookies", 25, "Mix ingredients and bake.",
              "Dessert", "Flour", "Sugar", "Butter", "Chocolate chips");

    addRecipe("French Toast", 15, "Dip bread in eggs and fry.",
              "Breakfast", "Bread", "Eggs", "Milk", "Cinnamon");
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
        recipe.displayRecipe();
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
    public void displayByCategory(String category)
{
    for (Recipe recipe : recipes)
    {
        if (recipe.getCategory().equalsIgnoreCase(category))
        {
            recipe.displayRecipe();
        }
    }
}
public void searchByIngredient(String ingredient)
{
    for (Recipe recipe : recipes)
    {
        for (String item : recipe.getIngredients())
        {
            if (item.equalsIgnoreCase(ingredient))
            {
                recipe.displayRecipe();
            }
        }
    }
}
public void displayQuickRecipes(int maxTime)
{
    for (Recipe recipe : recipes)
    {
        if (recipe.getpreparationtime() <= maxTime)
        {
            recipe.displayRecipe();
        }
    }
}

public void displayStatistics()
{
    System.out.println("Total: " + recipes.size());
    System.out.println("Breakfast: " + breakfastRecipes.size());
    System.out.println("Lunch: " + lunchRecipes.size());
    System.out.println("Dinner: " + dinnerRecipes.size());
    System.out.println("Dessert: " + dessertRecipes.size());
}

}
