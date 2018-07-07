package javagotchi.model;

public abstract class AbstractNeed {
    
    final private static int MAX_LEVEL = 10;
    final private static int MIN_LEVEL = 4;
    final private static int DEATH_LEVEL = 0;
    
    private int level;

    public int getLevel() {
        return level;
    }

    public void incLevel() {
        this.level++;
    }
    
    public void decLevel() {
        this.level--;
    }
    
    public boolean checklevel() {
       return (this.level > DEATH_LEVEL ) && (this.level < MAX_LEVEL); 
    }
    
    public abstract void NeedRaise(); 
    
    public abstract void NeedReduction();
    
    
}
