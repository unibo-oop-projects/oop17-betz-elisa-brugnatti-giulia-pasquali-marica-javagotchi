package javagotchi.controller;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javagotchi.model.information.Information;


public class InfoManagerImpl implements InfoManager{

	private static final String INFO_FILE = System.getProperty("user.home") + System.getProperty("file.separator") + "infoTamagotchi.dat";	//file che pu� contenere qulasiasi tipo di dato, non ne si conosce il contenuto finch� non li si apre
    //private Information localInfo;
    //private File file;
    private Information information;
    

	public InfoManagerImpl(Information info) {
		 this.information= info;
	}

	/**Info
     * Checks if a Info file exists.
     * if yes loads it to memory.
     * if no creates a new file.
     */
    public void writeOnFile() {
    	Iterator<String>iterator= information.iterator();
    	try (BufferedWriter w= new BufferedWriter(new FileWriter(INFO_FILE))){
    		while(iterator.hasNext()) {
    			w.write(iterator.next());
    			w.newLine();
    		}
    	}catch(IOException e){
    	}
    }
    
    public List<String> readFromFile() {
    	List<String> list= new ArrayList<>();
    	try(BufferedReader br= new BufferedReader( new FileReader(INFO_FILE))){
    		String s;
    		while((s= br.readLine())!=null) {
    			list.add(s);
    		}
    	}catch(Exception e){}
		return list;
    }
}