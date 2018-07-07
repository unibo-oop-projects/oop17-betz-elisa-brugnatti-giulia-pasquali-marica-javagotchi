package javagotchi.model;
public class Happiness extends AbstractNeed {
    
    private Happiness() {};
    
    private static Happiness instance = new Happiness();

    public static Happiness getInstance() {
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
