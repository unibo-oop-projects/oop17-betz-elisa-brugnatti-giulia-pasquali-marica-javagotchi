package javagotchi.test.model;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import javagotchi.model.Javagotchi;
import javagotchi.model.JavagotchiImpl;
import javagotchi.model.information.Avatar;
import javagotchi.model.information.Gender;

/**
 * Test class for the model.
 * @author elisa
 *
 */
public class ModelTest {

    private static final double EPS = 0.01;

    /**
     * Test for the class JavagotchiImpl.
     */
    @Test
    public void testJavagotchi() {
        Javagotchi jv = new JavagotchiImpl("Toby", Gender.MALE, Avatar.FOX);
        assertTrue(jv.isAlive());
        assertEquals(jv.getInformation().getAge().toString(), "0");
    }

    /**
     * Test for the class Information.
     */
    @Test
    public void testInformation() {
        Javagotchi jv = new JavagotchiImpl("Toby", Gender.MALE, Avatar.FOX);
        assertEquals(jv.getInformation().getAge().toString(), "0");
        jv.getInformation().getOlder();
        assertEquals(jv.getInformation().getAge().toString(), "1");
    }

    /**
     * Test for the class NeedsImpl.
     */
    @Test
    public void testNeeds() {
        Javagotchi jv = new JavagotchiImpl("Toby", Gender.MALE, Avatar.FOX);
        assertFalse(jv.getNeeds().somethingHasReachedTheDeathLevel());
        assertEquals(jv.getNeeds().getCleanliness().getLevel(), 1.0, EPS);
        assertEquals(jv.getNeeds().getEnergy().getLevel(), 1.0, EPS);
        assertEquals(jv.getNeeds().getHealth().getLevel(), 1.0, EPS);
    }

}
