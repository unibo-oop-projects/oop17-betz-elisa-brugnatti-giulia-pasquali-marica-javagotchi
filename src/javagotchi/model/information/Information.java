package javagotchi.model.information;

public interface Information {

    String getName(); 

    Avatar getAvatar();

    Gender getGender();
    
    Integer getAge();
    
    void setName(String name); 

    void setAvatar(Avatar avatar);
    
    void setGender(Gender gender);
    
    void setAge (int age);

}
