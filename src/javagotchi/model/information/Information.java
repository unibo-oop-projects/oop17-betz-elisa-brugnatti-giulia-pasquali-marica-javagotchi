package javagotchi.model.information;

public interface Information {

    String getName(); 

    Avatar getAvatar();

    Gender getGender();
<<<<<<< HEAD
    
    Integer getAge();
    
    void setName(String name); 
=======

    void setName (String name);

    void setGender (Gender gender);
>>>>>>> refs/heads/feature_menu

<<<<<<< HEAD
    void setAvatar(Avatar avatar);
    
    void setGender(Gender gender);
    
    void setAge (int age);

=======
    void setAvatar (Avatar avatar);

    int getAge();

    void setAge(int age);
>>>>>>> refs/heads/feature_menu
}
