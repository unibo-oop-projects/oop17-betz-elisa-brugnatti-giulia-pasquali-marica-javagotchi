package javagotchi.model.information;

public interface Information {

    String getName(); 

    Avatar getAvatar();

    Gender getGender();

    void setName (String name);

    void setGender (Gender gender);

    void setAvatar (Avatar avatar);

    int getAge();

    void setAge(int age);
}
