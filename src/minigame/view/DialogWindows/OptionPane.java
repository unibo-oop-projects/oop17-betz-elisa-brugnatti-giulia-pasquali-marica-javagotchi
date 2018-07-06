package minigame.view.DialogWindows;

import java.util.ArrayList;
import java.util.List;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

/**
 * 
 * @author maric
 *
 */
public abstract class OptionPane extends JOptionPane {

    /**
     * 
     */
    private static final long serialVersionUID = -5612370877343423058L;

    /**
     * 
     */
    private List<Object> options = new ArrayList<>();

    /**
     * 
     */
    private JFrame frameclose;

    /**
     * 
     * @param frame 
     * @param string 
     * @param nameJDialog 
     * @param messageType 
     */
    public OptionPane(final JFrame frame, final String string, final String nameJDialog, final int messageType) {
        this.frameclose = frame;
        JOptionPane.showOptionDialog(frame, string, nameJDialog, this.optionType(), messageType, null,
                options.toArray(), options.get(1));
    }

    /**
     * 
     * @param string 
     * @param nameJDialog 
     * @param messageType 
     */
    public OptionPane(final String string, final String nameJDialog, final int messageType) {
        JOptionPane.showOptionDialog(this, string, nameJDialog, this.optionType(), messageType, null,
                options.toArray(), options.get(0));
    }

    /**
     * 
     * @return 
     */
    public abstract int optionType();



    /**
     * 
     */
    public abstract void setEvent();

    /**
     * 
     * @return 
     */
    public List<Object> getMyOptions() {
        return options;
    }

    /**
     * 
     * @param options 
     */
    public void setOptions(final List<Object> options) {
        this.options.addAll(options);
    }

    /**
     * 
     * @return 
     */
    public JFrame getFrameclose() {
        return frameclose;
    }
}
