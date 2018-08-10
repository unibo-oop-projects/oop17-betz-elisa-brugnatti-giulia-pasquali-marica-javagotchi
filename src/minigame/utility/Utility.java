package minigame.utility;

import java.awt.Image;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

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
