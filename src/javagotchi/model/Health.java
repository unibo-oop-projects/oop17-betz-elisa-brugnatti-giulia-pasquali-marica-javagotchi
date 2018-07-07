package javagotchi.model;

public class Health extends AbstractNeed {

    private Health() {};
    
    private static Health instance = new Health();

    public static Health getInstance() {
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
