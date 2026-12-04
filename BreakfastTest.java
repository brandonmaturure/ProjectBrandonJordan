

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class BreakfastTest
{
    @Test
    public void testConstructor()
    {
        Breakfast b = new Breakfast("Pancakes", 15, "Mix and cook", true);

        assertEquals("Pancakes", b.getTitle());
    }

    @Test
    public void testGetCategory()
    {
        Breakfast b = new Breakfast("Pancakes", 15, "Mix and cook", true);

        assertEquals("Breakfast", b.getCategory());
    }

    @Test
    public void testQuickPreparation()
    {
        Breakfast b = new Breakfast("Pancakes", 15, "Mix and cook", true);

        assertTrue(b.isQuickPreparation());
    }

    @Test
    public void testSetter()
    {
        Breakfast b = new Breakfast("Pancakes", 15, "Mix and cook", true);

        b.setQuickPreparation(false);

        assertFalse(b.isQuickPreparation());
    }
}
