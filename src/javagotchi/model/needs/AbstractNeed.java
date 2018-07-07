package javagotchi.model.needs;

public abstract class AbstractNeed {
    
    final private static int MAX_LEVEL = 10;
    final private static int MIN_LEVEL = 4;
    final private static int DEATH_LEVEL = 0;
    
    private int level;

    public final int getLevel() {
        return level;
    }

    protected final void incLevel() {
        this.level++;
    }
    
    protected final void decLevel() {
        this.level--;
    }
    
    protected final boolean checklevel() {
       return (this.level > DEATH_LEVEL ) && (this.level < MAX_LEVEL); 
    }
    
    public abstract void Raise(); 
    
    public abstract void Reduction();
    
    
}
