

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class DockTest.
 *
 * @author  David Gil Moreno
 * @version 15/11/2026
 */
public class DockTest
{
    private Dock d;
    private EBCompany iber;
    private Location loc, loc2;
    private ElectricBike bici;

    /**
     * Default constructor for test class DockTest
     */
    public DockTest()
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
        d = new Dock("CC01_02",2,1);
        loc = new Location(1,1);
        loc2 = new Location(3,5);
        iber = new EBCompany("bicis");
        bici= new ElectricBike(iber,loc,loc2,"AAAAAA",60);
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
     * Comprueba que los docks se crean correctamente
     */
    @Test
    public void testCreateDock()
    {
        assertEquals("CC01_02",d.getIdDock());
        assertEquals(2,d.getChargingSpeed());
        assertEquals(1,d.getChargingFee());
        assertEquals(0,d.getNumberEVRecharged());
        assertEquals(true,d.getDockFree());
    }
    
     /**
     * Comprueba que las bicis se añaden correctamente
     */
    @Test
    public void testAddBike()
    {
        d.addBike(bici);
        assertEquals(bici,d.getBikesRecharged().get(0));
    }
    
    /**
     * Comprueba que se cambia a ocupado bien
     */
    @Test
    public void testOcupedDock()
    {
        d.setOcupedDock();
        assertEquals(false,d.getDockFree());
    }
    
    /**
     * Comprueba que se establece el total recolectado
     */
    @Test
    public void testSetAmountCollected()
    {
        d.setAmountCollected(1);
        assertEquals(1,d.getAmountCollected());
    }
    /**
     * Comprueba que se muestra por pantalla el dock bien
     */
    @Test
    public void testToString()
    {
        assertEquals("(Dock: CC01_02, 2wh, 1.0€, 0, 0.0€)",d.toString());
    }
    
      /**
     * Comprueba que la funcion charge va bien
     */
    @Test
    public void testRecharge()
    {
        assertEquals(1,d.recharge(1,bici));
        assertEquals(1,d.getAmountCollected());
        assertEquals(bici,d.getBikesRecharged().get(0));
    }
}