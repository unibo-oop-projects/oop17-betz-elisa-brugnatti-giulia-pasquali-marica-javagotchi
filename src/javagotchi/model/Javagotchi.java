package javagotchi.model;

import javagotchi.model.information.Avatar;
import javagotchi.model.information.Gender;
import javagotchi.model.information.Information;

/**
 * Javagotchi interface
 *
 */
public interface Javagotchi {
    
	public void setInfo (String name, Gender gender, Avatar avatar);
	
	public Information getInfo();
}
