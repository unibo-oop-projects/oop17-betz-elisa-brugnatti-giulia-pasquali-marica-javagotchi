package javagotchi.model;

public class Cleanliness extends AbstractNeed {
    
    private Cleanliness() {};
    
    private static Cleanliness instance = new Cleanliness();

    public static Cleanliness getInstance() {
       return instance;
    }

    @Override
    public void NeedRaise() {
        // TODO Auto-generated method stub
        
    }

    @Override
    public void NeedReduction() {
        // TODO Auto-generated method stub
        
    }

}
