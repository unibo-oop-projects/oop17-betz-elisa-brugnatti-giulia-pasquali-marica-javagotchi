package javagotchi.model;

public class Energy extends AbstractNeed {

    private Energy() {};
    
    private static Energy instance = new Energy();

    public static Energy getInstance() {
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
