package javagotchi.controller.menu;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;

import javagotchi.model.Javagotchi;

/**
 * This class is meant to save Javagotchi's object list on a file in the home directory of the user.
 * It can also read the previous Javagotchi's object list object from the eventually existing file.
 */
public class InfoManagerImpl implements InfoManager {
	private String JAVAGOTCHI_FILE;
	private static String fileName = "InfoTamagotchi.dat";
	private String name;
	private List<Javagotchi> listJavagotchi;
	private Object o; 

	/**
	 * it the constructor with argument for this class
	 */
	public InfoManagerImpl() {
		this.listJavagotchi = new ArrayList<>();  
		this.o = null;
		this.name = name;
	}


	// RECUPERARE AVATAR SALVATI PRECEDENTEMENTE
	@Override
	public final List<?> resumeFile() {
		JAVAGOTCHI_FILE = System.getProperty("user.home") + System.getProperty("file.separator") + name + fileName;		
		try (ObjectInputStream objectInputStream = new ObjectInputStream(new BufferedInputStream(new FileInputStream(JAVAGOTCHI_FILE)))) {
			System.out.println("[JavagotchiManager] information file found.");
			while ((o = objectInputStream.readObject()) != null) {
				this.listJavagotchi.add((Javagotchi) o);				
				o = null;
			}
		} catch (FileNotFoundException e2) {
			System.out.println("[JavagotchiManager] file not found. Trying to create a new one...");
			deleteOldInfoFile();
			this.writeNewInfoFile();
		} catch (ClassNotFoundException e2) {
			System.out.println("[StatsManager] Old file found, but corrupted");
			deleteOldInfoFile();
			writeNewInfoFile();
		} catch (EOFException eof) {

		} catch (IOException e) {
			e.printStackTrace();
		}
		return this.listJavagotchi;
	}

	@Override
	public final void writeNewInfoFile() {
		JAVAGOTCHI_FILE = System.getProperty("user.home") + System.getProperty("file.separator") + fileName;
		try {
			File file = new File(JAVAGOTCHI_FILE);
			file.createNewFile();
			System.out.println("[JavagotchiManager] Created new Information file in " + JAVAGOTCHI_FILE);
		} catch (IOException e2) {
			e2.printStackTrace();
		}
	}
	
	private void deleteOldInfoFile() {
        File file = new File(JAVAGOTCHI_FILE);
        file.delete();
        System.out.println("[StatsManager] Old stats file deleted.");
    }

	/**
	 * @param javagotchiList the list to write on the file
	 */
	@Override
	public final void writeOnFile(final List<?> list) {
		this.listJavagotchi = (List<Javagotchi>) list;
		JAVAGOTCHI_FILE = System.getProperty("user.home") + System.getProperty("file.separator") + fileName;
		try (ObjectOutputStream objectOutputStream = new ObjectOutputStream(new BufferedOutputStream(new FileOutputStream(JAVAGOTCHI_FILE)))) {
			list.forEach(e -> {
				try {
					objectOutputStream.writeObject(listJavagotchi.get(this.listJavagotchi.indexOf(e)));
				} catch (FileNotFoundException e1) {
		            e1.printStackTrace();
		        } catch (IOException e2) {
					e2.printStackTrace();
				}
			});
			objectOutputStream.close();
			System.out.println("[JavagotchiManager] Writing Info object to " + JAVAGOTCHI_FILE);
		} catch (IOException e1) {
			e1.printStackTrace();
		}
	}
}