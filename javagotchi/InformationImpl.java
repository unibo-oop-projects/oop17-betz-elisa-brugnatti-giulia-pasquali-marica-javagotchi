package javagotchi;

public class InformationImpl implements Information {
    
    final private String name; 
    private int age;
    final private Gender gender;
    
    public InformationImpl(final String name, final int age, final Gender gender) {
        this.name = name;
        this.age = age;
        this.gender = gender;
    }
    
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
    
    public void setAge(final int age) {
        this.age = age;
    }
    
    public Gender getGender() {
        return gender;
    }

   

}
