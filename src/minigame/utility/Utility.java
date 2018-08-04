package minigame.utility;

import java.awt.Color;
import java.awt.Image;
import java.util.Random;

import javax.swing.Icon;
import javax.swing.ImageIcon;

/**
 * 
 * @author maric
 *
 */
public final class Utility {
	
	/**
	 * 
	 */
	private static final int NOTHING = -1;

	private Utility() {
	}

	/**
	 * 
	 * Debugging.
	 * 
	 * @param string
	 *            msg
	 */
	public static void log(final Object string) {
		System.out.println(string);
	}	

	/**
	 * @return Color random
	 */
	public static Color generateRandomColor() {
		final float red = generateRandom(NOTHING, true).floatValue();
		final float green = generateRandom(NOTHING, true).floatValue();
		final float blue = generateRandom(NOTHING, true).floatValue();
		Color colour = new Color(red, green, blue).brighter();
		while (colour.equals(Color.WHITE)) {
			colour = generateRandomColor();
		}
		return colour;
	}

	/**
	 * 
	 * @param max
	 *            max number random
	 * @param isFloatNum
	 *            number to return must be float
	 * @return Float if isFloatNum is true otherwise Integer
	 */
	public static Number generateRandom(final int max, final boolean isFloatNum) {
		return isFloatNum ? new Random().nextFloat() : new Random().nextInt(max);
	}
	
	/**
	 * 
	 * @param path
	 * @param width
	 * @param height
	 * @return Icon
	 */
	public static Icon createIcon(final String path, final int width, final int height) {
		return new ImageIcon(createImage(path, width, height));
	}

	/**
	 * 
	 * @param path
	 * @param width
	 * @param height
	 * @return Image
	 */
	public static Image createImage(final String path, final int width, final int height) {
		return new ImageIcon(Utility.class.getResource(path)).getImage().getScaledInstance(width, height,
				Image.SCALE_DEFAULT);
	}
}
