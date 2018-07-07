package javagotchi.model.information;

import java.util.Iterator;
import java.util.List;

public interface Information {
    
    String getName(); 
    
    Avatar getAvatar();
    
    Gender getGender();
    
    void setName (String name);
    
    void setGender (Gender gender);
    
    void setAvatar (Avatar avatar);
    
    public List<String> toStringAvatarValues();
    
    public Iterator<String> iterator();
    
   // int getAge();
    
    //void setAge(int age);
    
    
     
}
