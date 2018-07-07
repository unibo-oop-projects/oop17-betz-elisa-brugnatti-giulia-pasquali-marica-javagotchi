package javagotchi.model;

public class Discipline extends AbstractNeed {
    
    private Discipline() {};
    
    private static Discipline instance = new Discipline();

    public static Discipline getInstance() {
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
