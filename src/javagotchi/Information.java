package javagotchi;

public interface Information {
    
    public enum Gender {
        FEMALE, MALE;
    }
    
    String getName(); 
    
    int getAge();
    
    void setAge(int age);
    
    Gender getGender();
    
    
}
