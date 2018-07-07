package javagotchi.model;

public class NeedImpl {
    
    private Cleanliness cleanliness;
    private Discipline discipline;
    private Energy energy;
    private Happiness happiness;
    private Health health;
    private Hunger hunger;
    
    private NeedImpl() {
        this.cleanliness = Cleanliness.getInstance();
        this.discipline = Discipline.getInstance() ;
        this.energy = Energy.getInstance();
        this.happiness = Happiness.getInstance();
        this.health = Health.getInstance();
        this.hunger = Hunger.getInstance(); 
    }
    
    //in alternativa, sarebbe giusto fare le classi innestate?
    
    private static NeedImpl instance = new NeedImpl();

    public static NeedImpl getInstance() {
       return instance;
    }
    
    
    

}
