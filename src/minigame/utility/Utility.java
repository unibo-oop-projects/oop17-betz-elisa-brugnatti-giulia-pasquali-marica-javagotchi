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

	/**
	 * 
	 * @param filePath
	 * @return map
	 */
	public static Map<String, Integer> readBestScore(final String filePath) {
		final Map<String, Integer> map = new LinkedHashMap<>();
		try (DataInputStream dstream = new DataInputStream(new FileInputStream(filePath))) {
			while (dstream.available() > 0) {
				map.put(dstream.readUTF(), dstream.readInt());
			}
		} catch (IOException e) {
			e.printStackTrace();
		}

//		map.entrySet().stream().sorted(Map.Entry.comparingByValue(Comparator.reverseOrder())).forEach(System.out::println);

		return map.entrySet().stream().sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
				.collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (e1, e2) -> e1, LinkedHashMap::new));
	}

	/**
	 * 
	 * @param path 
	 * @return file
	 */
	public static File createFile(final String path) {
		return new File(path);
	}
	
	/**
	 * 
	 * @param path 
	 * @return true if file path exist
	 */
	public static boolean existFile(final String path) {
		return Utility.createFile(path).exists();
	}
}
