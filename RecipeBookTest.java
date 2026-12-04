

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class RecipeBookTest
{
    @Test
    public void testAddRecipe()
    {
        RecipeBook book = new RecipeBook();

        book.addRecipe("Rice", 20, "Cook rice", "Dinner", "Rice", "Water");

        assertNotNull(book.searchRecipe("Rice"));
    }

    @Test
    public void testSearchRecipe()
    {
        RecipeBook book = new RecipeBook();

        assertNotNull(book.searchRecipe("Pizza"));
    }

    @Test
    public void testRemoveRecipe()
    {
        RecipeBook book = new RecipeBook();

        book.removeRecipe("Pizza");

        assertNull(book.searchRecipe("Pizza"));
    }

    @Test
    public void testFilterByCategory()
    {
        RecipeBook book = new RecipeBook();

        assertEquals(3, book.filterByCategory("Dinner").size());
    }
}