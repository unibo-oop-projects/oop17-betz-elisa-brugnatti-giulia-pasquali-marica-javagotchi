package javagotchi.controller;

import java.io.BufferedInputStream;
import java.util.Collections;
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
import java.util.Iterator;
import java.util.List;

import javagotchi.model.Javagotchi;

public class InfoManagerImpl implements InfoManager {
	private static final String JAVAGOTCHI_FILE = System.getProperty("user.home") + System.getProperty("file.separator") + "infoTamagotchi.dat";	//file che puï¿½ contenere qulasiasi tipo di dato, non ne si conosce il contenuto finchï¿½ non li si apre
	private List<String> avatarUnavailable;		
	private List<Javagotchi> listJavagotchi;
	private Object o= null;						////////////////////
	//private int index;
	
    public InfoManagerImpl(){
        this.avatarUnavailable = new ArrayList<>();
        this.listJavagotchi = new ArrayList<>();   
    }

    //RECUPERARE AVATAR SALVATI PRECEDENTEMENTE
    public List<Javagotchi> resumeFile() {
    	//aggiorna le liste
    	try (ObjectInputStream objectInputStream = new ObjectInputStream(new BufferedInputStream(new FileInputStream(JAVAGOTCHI_FILE)))) {
       	 System.out.println("[JavagotchiManager] information file found.");
       	 //REINIZIALIZZO LA LISTA DEGLI AVATAR SALVATI
       	while ((o = objectInputStream.readObject()) != null) {
				this.listJavagotchi.add((Javagotchi) o);
				o = null;
			}
       } catch (FileNotFoundException e2) {
       	System.out.println("[JavagotchiManager] information file not found. Trying to create a new one...");
           this.writeNewInfoFile();
           System.out.println("[JavagotchiManager] information file created.");
		} catch (ClassNotFoundException e2) {
			e2.printStackTrace();
		} catch (EOFException eof) {

		} catch (IOException e) {
			e.printStackTrace();
		}
    	return listJavagotchi;
    }

    //NUOVO FILE CONTENENTE 0 AVATAR
    public void writeNewInfoFile() {
        try {
            File f = new File(JAVAGOTCHI_FILE);
            f.createNewFile();
            System.out.println("[JavagotchiManager] Created new Information file in " + JAVAGOTCHI_FILE);
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }
    
    //SCRITTURA SU FILE DELLA LISTA DEGLI AVATAR SALVATI
    public final void writeOnFile(final List<Javagotchi> javagotchi) {
    	this.listJavagotchi= new ArrayList<>();
    	this.listJavagotchi = javagotchi;
    	System.out.println("LISTA PASSATA" + javagotchi.get(0).getInfo().getName());
    	System.out.println("LISTA in info" + listJavagotchi.get(0).getInfo().getName());
  		try (ObjectOutputStream objectOutputStream = new ObjectOutputStream(new BufferedOutputStream(new FileOutputStream(JAVAGOTCHI_FILE)))) {
  			listJavagotchi.forEach(e -> { 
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
}