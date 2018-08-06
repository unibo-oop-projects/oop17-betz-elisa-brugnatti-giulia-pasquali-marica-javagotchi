package minigame.view.dialogwindows;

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
	private final List<Object> options = new ArrayList<>();

	/**
	 * 
	 * @param frame
	 * @param string
	 * @param nameJDialog
	 */
	public OptionPane(final JFrame frame, final String string, final String nameJDialog) {
		super();
		JOptionPane.showOptionDialog(frame, string, nameJDialog, this.optionType(), JOptionPane.INFORMATION_MESSAGE,
				null, options.toArray(), options.get(1));
	}

	/**
	 * 
	 * @param string
	 * @param nameJDialog
	 */
	public OptionPane(final String string, final String nameJDialog) {
		super();
		JOptionPane.showOptionDialog(this, string, nameJDialog, this.optionType(), JOptionPane.INFORMATION_MESSAGE,
				null, options.toArray(), options.get(0));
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

}
