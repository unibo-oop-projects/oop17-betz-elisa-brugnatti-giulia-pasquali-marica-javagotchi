package javagotchi.controller;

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
import java.util.Iterator;
import java.util.List;

import javagotchi.model.Javagotchi;

public class InfoManagerImpl implements InfoManager{
	private static final String JAVAGOTCHI_FILE = System.getProperty("user.home") + System.getProperty("file.separator") + "infoTamagotchi.dat";	//file che puï¿½ contenere qulasiasi tipo di dato, non ne si conosce il contenuto finchï¿½ non li si apre
	private List<String> avatarUnavailable;		//////////////////
	private List<Javagotchi> listJavagotchi;
	private List<Integer> listInt;
	private Object o= null;						////////////////////

    public InfoManagerImpl(){
        this.avatarUnavailable = new ArrayList<>();
        this.listJavagotchi = new ArrayList<>();   
        this.listInt = new ArrayList<>();   
    }
    
    //RECUPERARE AVATAR SALVATI PRECEDENTEMENTE
    public void resumeFile() {
    	try (ObjectInputStream objectInputStream = new ObjectInputStream(new BufferedInputStream(new FileInputStream(JAVAGOTCHI_FILE)))) {
       	 System.out.println("[JavagotchiManager] information file found.");
       	while ((o = objectInputStream.readObject()) != null) {
				this.listJavagotchi.add((Javagotchi) o);
				o = null;
			}
       	this.listJavagotchi.forEach(l -> {
				System.out.println("read " + l.getInfo().getName().toUpperCase());
				this.avatarUnavailable.add(l.getInfo().getAvatar().toString());
			});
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
    
    //SCRITTURA SU FILE DI UN AVATAR
    public final void writeOnFile(final Javagotchi javagotchi) {
  		this.listJavagotchi.add(javagotchi);
  		try (ObjectOutputStream objectOutputStream = new ObjectOutputStream(new BufferedOutputStream(new FileOutputStream(JAVAGOTCHI_FILE)))) {
  			listJavagotchi.forEach(e -> {
  			this.avatarUnavailable.add(e.getInfo().getAvatar().toString());	////////////////////////////////////////////////////////////////////////////////// 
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

    //ELIMINAZIONE DI UN AVATAR
    @Override
	public void deleteAvatar(List<String> list) {
    	System.out.println("delete function in " + "\n \n listaaaaaaaa " +list.get(0)  );
    	list.forEach(l->{
    		System.out.println("PRIMA " );
    		listJavagotchi.forEach(e->{
    			System.out.println("SECONDA " + l + e.getInfo().getName());

	    		if(e.getInfo().getName().equals(l)) {
	    			System.out.println("UGUALI " );
	    			listInt.add(this.listJavagotchi.indexOf(e));
	    			System.out.println("add index " + this.listJavagotchi.indexOf(e) );
	    		}
    		});
    	});

    	listInt.forEach(i->{
    		System.out.println("tentativo di rimuovere" + listInt.get(listInt.indexOf(i)));
    		int index=listInt.get(listInt.indexOf(i));
    		listJavagotchi.remove(index);/////////////////////////////////////////////////////////////////
    	});
    	File f = new File(JAVAGOTCHI_FILE);
        try {
			f.createNewFile();
		} catch (IOException e2) {
			e2.printStackTrace();
		}
		try (ObjectOutputStream objectOutputStream = new ObjectOutputStream(new BufferedOutputStream(new FileOutputStream(JAVAGOTCHI_FILE)))) {
  			listJavagotchi.forEach(e -> {
  			this.avatarUnavailable.add(e.getInfo().getAvatar().toString());	////////////////////////////////////////////////////////////////////////////////// 
  			try {
  				objectOutputStream.writeObject(listJavagotchi.get(this.listJavagotchi.indexOf(e)));
  			} catch (IOException e1) {
  				e1.printStackTrace();
  			}
  			});
  			objectOutputStream.close();
		} catch (FileNotFoundException e2) {
			e2.printStackTrace();
		} catch (IOException e2) {
			e2.printStackTrace();
		}
    }

  	public final List<Javagotchi> getListJavagotchi() {
  		return listJavagotchi;
  	}

  	 public final List<String> getListUnavatarAvailable(){
     	return this.avatarUnavailable;
     }
  }