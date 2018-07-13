package minigame.view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

import minigame.controller.Controller;
import minigame.controller.ControllerMiniGame;
import minigame.model.GameState;
import minigame.view.component.FrameDefault;

/**
 * 
 * @author maric
 *
 */
public final class ViewPause extends FrameDefault {

    /**
     * 
     */
    private static final long serialVersionUID = 1268905697508565448L;
    private static final double RATE_WIDTH = 300.0 / FrameDefault.DIMENSION_DEFAULT_SCREEN.width;
    private static final double RATE_HEIGHT = 300.0 / FrameDefault.DIMENSION_DEFAULT_SCREEN.height;
    private static final Controller CONTROLLER = ControllerMiniGame.getInstance();
    /**
     * 
     */
    public ViewPause() {
        super(RATE_WIDTH, RATE_HEIGHT);
        setPanels();
    }

    /**
     * 
     */ 
    private void setPanels() {

        // north panel
        final JPanel northPanel = new JPanel(new FlowLayout());
        this.getContentPane().add(northPanel, BorderLayout.NORTH);
        final JLabel paused = new JLabel("PAUSED");

        northPanel.add(paused);

        // sound panel
        final JPanel soundPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        this.getContentPane().add(soundPanel, BorderLayout.CENTER);

        final JButton sound = new JButton("Sound");
        final JButton music = new JButton("Music");

        soundPanel.add(sound);
        soundPanel.add(music);

        // south panel
        final JPanel southPanel = new JPanel(new FlowLayout());
        this.getContentPane().add(southPanel, BorderLayout.SOUTH);

        final JButton reset = new JButton("Reset");
        final JButton play = new JButton("Play");
        southPanel.add(reset);
        southPanel.add(play);

        setEvent(reset, play, sound, music);

    }

    private void timerReStart(final int time) {
        CONTROLLER.getTime().restart(time);
        this.dispose();
    }

<<<<<<< HEAD
    private void setEvent(final JButton reset, final JButton play, final JButton sound, final JButton music) {

        reset.addActionListener(e -> {
            Controller.log("Click Reset");
            timerReStart(CONTROLLER.getTimeStart());
            CONTROLLER.setGameState(GameState.RESET);
        });

        play.addActionListener(e -> {
            Controller.log("Click Play");
            timerReStart(CONTROLLER.getTime().getSeconds());
            CONTROLLER.setGameState(GameState.STARTED);

        });

        sound.addActionListener(e -> {
=======
	private void setEvent(final JButton reset, final JButton play, final JButton sound, final JButton music) {

		reset.addActionListener(e -> {
			Controller.log("Click Reset");
			this.dispose();
			CONTROLLER.closeGame();
			CONTROLLER.createViewGame().display();
		});

		play.addActionListener(e -> {
			Controller.log("Click Play");
			Controller.log("Game State: " + CONTROLLER.getGameState());

			if (CONTROLLER.isGameStart()) {
				CONTROLLER.getTime().restart(CONTROLLER.getTime().getSeconds()).start();
			}
			this.dispose();
		});
>>>>>>> minigame

        });

        music.addActionListener(e -> {

        });

    }

}
