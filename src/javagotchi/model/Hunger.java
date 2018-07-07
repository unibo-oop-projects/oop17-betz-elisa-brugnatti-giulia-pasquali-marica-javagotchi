package javagotchi.model;
public class Hunger extends AbstractNeed {
    
    private Hunger() {};
    
    private static Hunger instance = new Hunger();

    public static Hunger getInstance() {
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
