import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class LocationTest.
 *
 * @author  Adrián Serrat Leal
 * @version 7/11/2026
 */
public class LocationTest
{
    private Location loc1,loc2,loc3,loc4,loc5,loc6,loc7;
    /**
     * Default constructor for test class LocationTest
     */
    public LocationTest()
    {
    }

    /**
     * Sets up the test fixture.
     *
     * Called before every test case method.
     */
    @BeforeEach
    public void setUp()
    {
        loc1 = new Location(0, 0);
        loc2 = new Location(3, 3);
        loc3 = new Location(0, 5);
        loc4 = new Location(4, 2);
        loc5 = new Location(2, 2);
        loc6 = new Location(2, 3);
        loc7 = new Location(3, 2);
    }

    /**
     * Tears down the test fixture.
     *
     * Called after every test case method.
     */
    @AfterEach
    public void tearDown()
    {
    }
     /**
     * Test that a Location object is correctly intialised
     */
    @Test
    public void testConstructorValido()
    {
        assertEquals(0, loc1.getX());
        assertEquals(0, loc1.getY());
    }
     /**
     * Test negative x exception.
     */
    @Test
    public void testConstructorXNegativa()
    {
        assertThrows(IllegalArgumentException.class, () -> {
            new Location(-5, 10);
        });
    }

    /**
     * Test negative y exception.
     */
    @Test
    public void testConstructorYNegativa()
    {
        assertThrows(IllegalArgumentException.class, () -> {
            new Location(5, -10);
        });
    }
    
    /**
     * Test if the new location does one step diagonally correctly
     */
    @Test
    public void testNextLocationDiagonal()
    {
        Location step1 = loc1.nextLocation(loc2);
        Location step2 = loc2.nextLocation(loc1);
        assertEquals(new Location(1, 1), step1);
        assertEquals(new Location(2, 2), step2);
    }
    
    /**
     * Test if the new location does one step vertically correctly
     */
    @Test
    public void testNextLocationVertically()
    {
        Location step1 = loc1.nextLocation(loc3);
        Location step2 = loc3.nextLocation(loc1);
        
        assertEquals(new Location(0, 1), step1);
        assertEquals(new Location(0, 4), step2);
    }
    
    /**
     * Test if the new location does one step horizontally correctly
     */
    @Test
    public void testNextLocationHorizontal()
    {   
        Location step1 = loc1.nextLocation(loc3);
        Location step2 = loc3.nextLocation(loc1);
        
        assertEquals(new Location(0, 1), step1);
        assertEquals(new Location(0,4), step2);
    }
    /**
     * Test if the start location is the destination
     */
    @Test
    public void testNextLocationYaEnDestino()
    {   
        Location result = loc2.nextLocation(loc2);
        
        assertSame(loc2, result);
    }
    
    /**
     * Test the calculation of the distance
     */
    @Test
    public void testDistance()
    {
        assertEquals(2, loc1.distance(loc5));
        assertEquals(2, loc5.distance(loc1));
        assertEquals(4, loc1.distance(loc4));
    }
    /**
     * Test if the locations one step right, up or diagonally are consider adjacent
     */
    
    @Test
    public void testIsAdjacent()
    {
        assertTrue(loc5.isAdjacent(loc6));
        assertTrue(loc5.isAdjacent(loc7));
        assertTrue(loc5.isAdjacent(loc2));  
        assertFalse(loc5.isAdjacent(loc4));
    }
    
    @Test
    public void testEquals()
    {
        assertTrue(loc3.equals(loc3));  
        assertFalse(loc3.equals(loc4)); 
        assertFalse(loc3.equals(null)); 
        assertFalse(loc3.equals("Texto")); 
    }
    
    @Test
    public void testToString()
    {
        assertEquals("0-5", loc3.toString());
    }
}