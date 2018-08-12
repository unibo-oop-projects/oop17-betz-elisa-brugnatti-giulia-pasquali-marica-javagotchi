package minigame.tests;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.util.Arrays;
import org.apache.commons.lang3.Pair;
import org.junit.Test;

import minigame.audio.Music;
import minigame.main.MiniGame;
import minigame.model.GameTable;
import minigame.model.Model;
import minigame.model.Time;

/**
 * 
 * @author marica
 *
 */
public class Tests {

    private static final Model CONTROLLER = MiniGame.getFactoryController().getControllerMiniGame().getModel();

    /**
     * Test of GameTable.
     */
    @Test
    public void testAddCoord() {
        final int numberCoord = 20;
        final GameTable model = CONTROLLER.getGameTable();
        for (int i = 0; i < model.getDimensionGame().left; i++) {
            for (int j = 0; j < model.getDimensionGame().right; j++) {
                model.add(Pair.of(i, j));
            }
        }
        assertEquals("Dimension of game grid", model.getCoords().size(), numberCoord);
        assertTrue("Coordinates of game button",
                model.getCoords().containsAll(Arrays.asList(Pair.of(0, 0), Pair.of(0, 1), Pair.of(0, 2), Pair.of(0, 3),
                        Pair.of(1, 0), Pair.of(1, 1), Pair.of(1, 2), Pair.of(1, 3), Pair.of(2, 0), Pair.of(2, 1),
                        Pair.of(2, 2), Pair.of(2, 3), Pair.of(3, 0), Pair.of(3, 1), Pair.of(3, 2), Pair.of(3, 3),
                        Pair.of(4, 0), Pair.of(4, 1), Pair.of(4, 2), Pair.of(4, 3))));
    }

    /**
     * Test of Time.
     */
    @Test
    public void testTimeThread() {

        final int oneSecond = 1000;
        final int startTime = 5;
        final int timeAfterAdd = 12;
        Time time = CONTROLLER.getTime();

        time.start();
        sleepThread(startTime * oneSecond);

        time.addTime();
        assertEquals("Add time", time.getSeconds(), timeAfterAdd);

        time.stopTimer();
        time = time.restart();
        time.start();
        sleepThread((timeAfterAdd - startTime) * oneSecond);

        assertEquals("Restart time", time.getSeconds(), startTime);
    }

    /**
     * Test of Music.
     */
    @Test
    public void testMusic() {
        final int secondMusic = 5000;
        final Music music = MiniGame.getFactoryController().getMusic();
        music.startAudio();
        sleepThread(secondMusic);
        assertTrue("Music is active", music.isOn());
        music.stopAudio();
        sleepThread(1);
        assertFalse("Music is deactivated", music.isOn());
    }

    private void sleepThread(final int millsec) {
        try {
            Thread.sleep(millsec);
        } catch (InterruptedException e) {
        }
    }
}
