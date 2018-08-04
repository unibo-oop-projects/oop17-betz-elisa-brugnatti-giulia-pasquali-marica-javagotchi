package minigame.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridBagConstraints;
import java.awt.Image;
import java.awt.Insets;
import java.awt.MediaTracker;

import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

import minigame.controller.ControllerMiniGame;
import minigame.main.MiniGame;
import minigame.utility.Utility;
import minigame.view.component.MusicButton;

/**
 * 
 * @author maric
 *
 */
public abstract class MenuDefault extends FrameDefault {

	/**
	 * 
	 */
	private static final long serialVersionUID = 514423340787686491L;
	private static final double RATE_WIDTH = 800.0 / FrameDefault.getDimensionDefaultScreen().width;
	private static final double RATE_HEIGHT = 600.0 / FrameDefault.getDimensionDefaultScreen().height;

	private static final int GAPTOP = 5;
	private static final int GAPLEFT = 5;
	private static final int GAPBETWEENBUTTON = 20;
	private static final int GAPRIGHT = 5;
	private static final int SIZEFONT = 30;
	/**
	 * 
	 */
	private final MusicButton music = ControllerMiniGame.getFactoryComponent().createMusicButton();

	/**
	 * 
	 */
	public MenuDefault() {
		super(RATE_WIDTH, RATE_HEIGHT);
	}

	/**
	 * @param rateHeight 
	 */
	public MenuDefault(final double rateHeight) {
		super(RATE_WIDTH, rateHeight);
	}

	/**
	 * 
	 * @param path 
	 * @return pane image
	 */
	protected JPanel imagePanel(final String path) {
		final JPanel panelImage = new BackgroundSwing(path, this); // Utility.createPanelImage(path, this);
		this.add(panelImage, BorderLayout.CENTER);
		return panelImage;
	}

	/**
	 * 
	 * @param name
	 *            menu
	 * @return panel north
	 */
	protected JPanel northPanel(final JLabel name) {
		final JPanel panNorth = new JPanel(new FlowLayout());
		panNorth.setOpaque(false);
		panNorth.add(name, BorderLayout.CENTER);
		name.setForeground(Color.yellow);
		name.setFont(new Font(Font.SANS_SERIF, Font.ITALIC, SIZEFONT));
		return panNorth;
	}

	/**
	 * 
	 * @return GridBagConstraints
	 */
	protected GridBagConstraints containerCenterPanel() {
		final GridBagConstraints constraints = new GridBagConstraints();
		constraints.insets = new Insets(GAPTOP, GAPLEFT, GAPBETWEENBUTTON, GAPRIGHT);
		constraints.fill = GridBagConstraints.HORIZONTAL;
		return constraints;
	}

	/**
	 * @param panel
	 *            center panel
	 */
	protected void setCenterPanel(final JPanel panel) {
		panel.setPreferredSize(this.getSize());
		panel.setOpaque(false);
	}
	/**
	 * 
	 * @return center panel
	 */
	protected abstract JPanel centerPanel();

	/**
	 * 
	 * @return music button
	 */
	protected JButton getMusic() {
		music.setIconMusic();
		return music;
	}
	
	private static class BackgroundSwing extends JPanel {

		/**
		 * 
		 */
		private static final long serialVersionUID = -6817719321353816406L;
		private final Image img;

		BackgroundSwing(final String path, final JFrame frame) {
			super();
			img = Utility.createImage(path,
					FrameDefault.getDimensionDefaultScreen().width, FrameDefault.getDimensionDefaultScreen().height);
			this.setPreferredSize(frame.getSize());
			this.setLayout(new BorderLayout());
			loadImage(this, img);
		}

		protected void paintComponent(final Graphics g) {
			this.setOpaque(false);
			g.drawImage(img, 0, 0, null);
			super.paintComponent(g);
		}

		private static void loadImage(final JComponent comp, final Image img) {
			try {
				final MediaTracker track = new MediaTracker(comp);
				track.addImage(img, 0);
				track.waitForID(0);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
}
