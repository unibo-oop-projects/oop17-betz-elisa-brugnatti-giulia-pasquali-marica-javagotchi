package javagotchi.model.information;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class InformationImpl implements Information, Serializable{
 

	private static final long serialVersionUID = 6317661835084379622L;
	private String name; 
    private int age;
    private Gender gender;
    private Avatar avatar;

    public String getName() {
        return name;
    }

    public void setName(String name) {
    	this.name = name;
	}

	public void setGender(Gender gender) {
		this.gender = gender;
	}

	public Gender getGender() {
        return gender;
    }
	
	public Avatar getAvatar() {
		return avatar;
	}

	public void setAvatar(Avatar avatar) {
        this.avatar = avatar;
    }
	
<<<<<<< HEAD
	public Integer getAge() {
=======
	public int getAge() {
>>>>>>> refs/heads/feature_menu
        return age;
    }

    public void setAge(final int age) {
        this.age = age;
    }
}
