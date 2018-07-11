package javagotchi.controller;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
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

public class InfoManagerImpl implements InfoManager{
<<<<<<< HEAD
	private static final String JAVAGOTCHI_FILE = System.getProperty("user.home") + System.getProperty("file.separator") + "infoTamagotchi.dat";	//file che puï¿½ contenere qulasiasi tipo di dato, non ne si conosce il contenuto finchï¿½ non li si apre
	private List<String> avatarUnavailable;		// ma sta lista andrÃ  qua o nel model?
=======
	private static final String JAVAGOTCHI_FILE = System.getProperty("user.home") + System.getProperty("file.separator") + "infoTamagotchi.dat";	//file che pu� contenere qulasiasi tipo di dato, non ne si conosce il contenuto finch� non li si apre
	private List<String> avatarUnavailable;		// ma sta lista andrà qua o nel model?
>>>>>>> refs/heads/feature_menu
	private List<Javagotchi> listJavagotchi;

    public InfoManagerImpl() {
        System.out.println("[StatsManager] Looking at stats file " + JAVAGOTCHI_FILE);
        this.avatarUnavailable = new ArrayList<>();
        this.listJavagotchi = new ArrayList<>();
        try (ObjectInputStream objectInputStream = new ObjectInputStream(new BufferedInputStream(new FileInputStream(JAVAGOTCHI_FILE)))) {
            this.listJavagotchi.forEach(e -> {
				try {
					listJavagotchi.add((Javagotchi) objectInputStream.readObject());
				} catch (IOException | ClassNotFoundException e1) {
					e1.printStackTrace();
				}
			});
            System.out.println("[JavagotchiManager] information file found.");

        } catch (FileNotFoundException e2) {
        	System.out.println("[JavagotchiManager] information file not found. Trying to create a new one...");
            this.writeNewStatsFile();
            System.out.println("[JavagotchiManager] information file created.");
		} catch (IOException e2) {
			// TODO Auto-generated catch block
			e2.printStackTrace();
		} 
    }

    public List<String> getListUnavatarAvailable(){
    	return this.avatarUnavailable;
    }

    private void writeNewStatsFile() {
        try {
            File f = new File(JAVAGOTCHI_FILE);
            f.createNewFile();
            System.out.println("[JavagotchiManager] Created new Information file in " + JAVAGOTCHI_FILE);
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }
<<<<<<< HEAD

  //per scrivere tutte le info su un tamagotchi (etÃ , info, stato dei bisogni)
  	public void writeOnFile(Javagotchi javagotchi) {
  		this.listJavagotchi.add(javagotchi);
  		avatarUnavailable = new ArrayList<>();
  		try (ObjectOutputStream objectOutputStream = new ObjectOutputStream(new BufferedOutputStream(new FileOutputStream(JAVAGOTCHI_FILE)))) {
  			listJavagotchi.forEach(e -> {
  			this.avatarUnavailable.add(e.getInfo().getAvatar().toString());	//ha senso gestire questa lista cosÃ¬ e ricrearla ogni volta? 
=======
    
  //per scrivere tutte le info su un tamagotchi (età, info, stato dei bisogni)
  	public void writeOnFile(Javagotchi javagotchi) {
  		this.listJavagotchi.add(javagotchi);
  		avatarUnavailable = new ArrayList<>();
  		try (ObjectOutputStream objectOutputStream = new ObjectOutputStream(new BufferedOutputStream(new FileOutputStream(JAVAGOTCHI_FILE)))) {
  			listJavagotchi.forEach(e -> {
  			this.avatarUnavailable.add(e.getInfo().getAvatar().toString());	//ha senso gestire questa lista così e ricrearla ogni volta? 
>>>>>>> refs/heads/feature_menu
  			System.out.println("Added to avatarUnavailable list  " + e.getInfo().getAvatar().toString());
  			System.out.println("list user setting  " + listJavagotchi.get(this.listJavagotchi.indexOf(e)).getInfo().getAvatar());
  			try {
  				objectOutputStream.writeObject(listJavagotchi.get(this.listJavagotchi.indexOf(e)));
  			} catch (IOException e1) {
  				e1.printStackTrace();
  			}
  		});
  		objectOutputStream.close();
  		System.out.println("[JavagotchiManager] Writing Info object to " + JAVAGOTCHI_FILE);
  		} catch (IOException e1) {
  			e1.printStackTrace();
  		}
  	}

  	public List<Javagotchi> getListJavagotchi() {
  		return listJavagotchi;
  	}
  }