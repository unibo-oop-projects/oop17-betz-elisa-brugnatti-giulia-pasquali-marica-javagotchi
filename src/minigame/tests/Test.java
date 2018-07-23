package minigame.tests;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.util.Arrays;


import org.apache.commons.lang3.Pair;

import minigame.controller.Controller;
import minigame.controller.ControllerMiniGame;
import minigame.model.Model;
import minigame.model.MyTimer;
import minigame.model.Time;
import minigame.view.FactoryView;

/**
 * 
 * @author maric
 *
 */
public class Test {

    /**
     * 
     */
    @org.junit.Test
    public void testAddCoord() {
        final int numberCoord = 20;
        FactoryView.createViewGame();
        final Model model = ControllerMiniGame.getInstance().getModel();

        assertEquals(model.getCoords().size(), numberCoord);
        assertTrue(model.getCoords()
                .containsAll(Arrays.asList(Pair.of(0, 0), Pair.of(0, 1), Pair.of(0, 2), Pair.of(0, 3), Pair.of(1, 0),
                        Pair.of(1, 1), Pair.of(1, 2), Pair.of(1, 3), Pair.of(2, 0), Pair.of(2, 1), Pair.of(2, 2),
                        Pair.of(2, 3), Pair.of(3, 0), Pair.of(3, 1), Pair.of(3, 2), Pair.of(3, 3), Pair.of(4, 0),
                        Pair.of(4, 1), Pair.of(4, 2), Pair.of(4, 3))));
    }

    /**
    * 
    */
    @org.junit.Test
    public void testTimeThread() {
        int oneSecond = 1000;
        int secondStart = 5;
        int secondEnd = 0;

        final Time time1 = new MyTimer(secondStart);

        ControllerMiniGame.getInstance().createViewGame();

        time1.start();
        try {
            Thread.sleep(secondStart * oneSecond);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        assertEquals(time1.getSeconds(), secondEnd);

    }


}
