package javagotchi.model.information;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class InformationImpl implements Information {
    private String name; 
    //private int age;
    private Gender gender;
    private Avatar avatar;
    /*
    public InformationImpl(String name, final int age, Gender gender, Avatar avatar) {
        this.name = name;
        
        //this.age = age;
        this.gender = gender;
        this.avatar= avatar;
    }
    */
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
	
	public List<String> toStringAvatarValues(){
		List<String> l= new ArrayList<>();
		l.add(name);
		l.add(avatar.toString());
		l.add(gender.toString());
		return l;
	}
    
	public Iterator<String> iterator(){
		List <String>l = new ArrayList<>(this.toStringAvatarValues());
		return l.iterator();
	}
	/*
	public int getAge() {
        return age;
    }
    
    public void setAge(final int age) {
        this.age = age;
    }
*/ 
}
