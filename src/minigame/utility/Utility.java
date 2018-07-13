package minigame.utility;

import java.awt.Color;
import java.util.Random;

/**
 * 
 * @author maric
 *
 */
public final class Utility {

    private static final int NUM_WHITE = 255;
    private static final int NOTHING = 0;

    private Utility() {
    }

    /**
     * @return Color random
     */
    public static Color generateRandomColor() {
        final float red = generateRandom(NOTHING, true).floatValue();
        final float green = generateRandom(NOTHING, true).floatValue();
        final float blue = generateRandom(NOTHING, true).floatValue();
        Color colour = new Color(red, green, blue);
        while (red == NUM_WHITE && green == NUM_WHITE && blue == NUM_WHITE) {
            colour = generateRandomColor();
        }
        return colour.brighter();
    }

    /**
     * 
     * @param row max number random
     * @param isFloatNum number to return must be float
     * @return Float if isFloatNum is true otherwise Integer
     */
    public static Number generateRandom(final int row, final boolean isFloatNum) {
        final Random r = new Random();
        return isFloatNum ? r.nextFloat() : r.nextInt(row - 1);
    }
}
