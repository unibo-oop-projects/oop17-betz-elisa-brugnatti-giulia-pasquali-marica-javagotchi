package minigame.model;

import java.io.DataOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import minigame.controller.ControllerMiniGame;
import minigame.main.MiniGame;
import minigame.utility.Utility;

/**
 * 
 * @author maric
 *
 */
public class ScoreImpl implements Score {
	/**
	 * 
	 */
	private static final long serialVersionUID = 7268372234257742898L;
	/**
	 * 
	 */
	private static final String SCORELAB = "Score: ";
	private static final String BESTSCORELAB = "Best Score: ";
	private static final int SCORE_START = 0;
	private int score;
	private static final int INC = 5;

	private final Map<String, Integer> bestScoreMap = new HashMap<>();

	/**
	 * 
	 */
	public ScoreImpl() {
		score = SCORE_START;
	}

	@Override
	public final int getScore() {
		return this.score;
	}

	@Override
	public final void setScore() {
		this.score += INC;
	}

	@Override
	public final String textScore() {
		return SCORELAB + this.score;
	}

	@Override
	public final int getBestScore() {
		this.createOrReadFile();
		this.writeBestScore();
		return bestScoreMap
				.get(MiniGame.getFactoryController().getControllerMiniGame().getModel().getGotchi().getInformation().getName());
	}

	private void createOrReadFile() {
		if (MiniGame.getFactoryController().getControllerMiniGame().getSavedData().existFileBestScore()) {
			bestScoreMap.putAll(MiniGame.getFactoryController().getControllerMiniGame().getSavedData().readBestScore());
		}
	}

	private void writeBestScore() {

		try (DataOutputStream dstream = new DataOutputStream(new FileOutputStream(
				MiniGame.getFactoryController().getControllerMiniGame().getSavedData().getFileBestScore()))) {

			this.setBestScore();

			this.bestScoreMap.entrySet().forEach(e -> {
				try {
					dstream.writeUTF(e.getKey());
					dstream.writeInt(e.getValue());
				} catch (IOException ex) {
					ex.printStackTrace();
				}
			});
			dstream.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	private void setBestScore() {
		final String name = MiniGame.getFactoryController().getControllerMiniGame().getModel().getGotchi()
				.getInformation().getName();
		final boolean isRegistered = this.bestScoreMap.containsKey(name);
		if (!isRegistered || (isRegistered && this.bestScoreMap.get(name) < score)) {
			this.bestScoreMap.put(name, score);
		}
	}
	
	@Override
	public final String textBestScore() {
		return BESTSCORELAB + this.getBestScore();
	}

}
