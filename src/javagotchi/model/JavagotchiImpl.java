package javagotchi.model;

import java.io.Serializable;

import javagotchi.model.information.Avatar;
import javagotchi.model.information.Gender;
import javagotchi.model.information.Information;
import javagotchi.model.information.InformationImpl;
import javagotchi.model.needs.*;

/**
 * Class that implements the Javagotchi interface. 
 * It includes and manages information and needs of a pet. 
 *
 */
public class JavagotchiImpl implements Javagotchi, Serializable{
    
    private Information information;
    private Cleanliness cleanliness;
    private Discipline discipline;
    private Energy energy;
    private Happiness happiness;
    private Health health;
    private Hunger hunger;
   

    public JavagotchiImpl() {
        information = new InformationImpl();
    }
	
    public void setInfo (String name, Gender gender, Avatar avatar) {
	this.information.setName(name);
	this.information.setGender(gender);
	this.information.setAvatar(avatar);
	System.out.println("JAVAGOTCHIIMPL saved"+  
	                    "\n\tNAME : " + this.information.getName() +
			    "\n\tGENDER : " + this.information.getGender() +
			    "\n\tAVATAR : " + this.information.getAvatar());
	}
	
    public Information getInfo() {
	return information;
    }

 
}
