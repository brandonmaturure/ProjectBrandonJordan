

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

/**
 * Tests the main methods of the RecipeBook project.
 */
public class RecipeBookTest
{
    private RecipeBook book;

    @Before
    public void setUp()
    {
        book = new RecipeBook();
    }

    @Test
    public void testAddRecipe()
    {
        book.addRecipe("Soup", 20, "Boil ingredients",
                       "Water", "Carrots");

        assertNotNull(book.searchRecipe("Soup"));
    }

    @Test
    public void testSearchRecipe()
    {
        Recipe recipe = book.searchRecipe("Pizza");

        assertNotNull(recipe);
        assertEquals("Pizza", recipe.getTitle());
    }

    @Test
    public void testSearchInvalidRecipe()
    {
        assertNull(book.searchRecipe("Unknown"));
    }

    @Test
    public void testRemoveRecipe()
    {
        assertTrue(book.removeRecipe("Pizza"));
        assertNull(book.searchRecipe("Pizza"));
    }

    @Test
    public void testRemoveInvalidRecipe()
    {
        assertFalse(book.removeRecipe("Unknown"));
    }

    @Test
    public void testAddIngredient()
    {
        Recipe recipe = new Recipe("Pizza", 30, "Bake");

        recipe.addIngredient("Cheese");

        assertEquals(1, recipe.getIngredients().size());
        assertEquals("Cheese", recipe.getIngredients().get(0));
    }

    @Test
    public void testRecipeConstructor()
    {
        Recipe recipe = new Recipe("Pizza", 30, "Bake");

        assertEquals("Pizza", recipe.getTitle());
        assertEquals(30, recipe.getpreparationtime());
        assertEquals("Bake", recipe.getInstructions());
    }

    @Test
    public void testSetCategory()
    {
        Recipe recipe = new Recipe("Pizza", 30, "Bake");

        recipe.setCategory("Dinner");

        assertEquals("Dinner", recipe.getCategory());
    }

    @Test
    public void testFilterByCategory()
    {
        assertEquals(3, book.filterByCategory("Dinner").size());
    }

    @Test
    public void testInvalidCategory()
    {
        assertEquals(0, book.filterByCategory("Unknown").size());
    }

    @Test
    public void testSuggestRecipe()
    {
        Recipe recipe = book.suggestRecipe("Dinner");

        assertNotNull(recipe);
        assertEquals("Dinner", recipe.getCategory());
    }

    @Test
    public void testDinner()
    {
        Dinner dinner = new Dinner("Pizza", 30, "Bake", 4);

        assertEquals("Dinner", dinner.getCategory());
        assertEquals(4, dinner.getNumberOfServings());
    }

    @Test
    public void testBreakfast()
    {
        Breakfast breakfast = new Breakfast(
            "Pancakes", 15, "Cook", true);

        assertEquals("Breakfast", breakfast.getCategory());
        assertTrue(breakfast.isQuickPreparation());
    }

    @Test
    public void testLunch()
    {
        lunch meal = new lunch("Sandwich", 5, "Prepare", true);

        assertEquals("Lunch", meal.getCategory());
        assertTrue(meal.isPortable());
    }

    @Test
    public void testDessert()
    {
        dessert cake = new dessert("Cake", 40, "Bake", true);

        assertEquals("Dessert", cake.getCategory());
        assertTrue(cake.requiresRefrigeration());
    }
}