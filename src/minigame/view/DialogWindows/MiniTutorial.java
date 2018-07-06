package minigame.view.DialogWindows;

import java.util.Arrays;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

/**
 * 
 * @author maric
 *
 */
public class MiniTutorial extends OptionPane {

    /**
     * 
     */
    private static final long serialVersionUID = 54827909957322042L;
    private static final String TUTORIALS = "TUTORIAL";
    private static final String DETAILS = "Tocca i pulsanti colorati per avere punti. Non toccare quelli bianchi!";

    private static final String IMAGETUTORIAL = "res/minigame/Tutorial.jpg";
    private static ImageIcon image = new ImageIcon(IMAGETUTORIAL);

    /**
     * 
     */
    public MiniTutorial() {
        super(DETAILS, TUTORIALS, JOptionPane.PLAIN_MESSAGE);
    }

    @Override
    public final int optionType() {
        final JLabel imageTutorials = new JLabel(image);
        image.setImage(image.getImage().getScaledInstance((int) this.getPreferredSize().getWidth() * 2,
                (int) this.getPreferredSize().getHeight() * 2, java.awt.Image.SCALE_SMOOTH));
        super.setOptions(Arrays.asList(imageTutorials));
        setEvent();
        return 0;
    }

    @Override
    public void setEvent() {
    }

}
