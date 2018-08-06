package minigame.model;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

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

	private static final String NAME = MiniGame.getFactoryController().getControllerMiniGame().getGotchi().getInformation().getName();
	private final Map<String, Integer> bestScoreMap = new HashMap<>();

	private final String pathFileBest = MiniGame.getFactoryController().getControllerMiniGame().getFileBestScore();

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
		return bestScoreMap.get(NAME);
	}

	private void createOrReadFile() {
		final File f = new File(pathFileBest);
		if (!f.exists()) {
			try {
				f.createNewFile();
			} catch (IOException e) {
				e.printStackTrace();
			}
		} else {
			bestScoreMap.putAll(Utility.readBestScore(pathFileBest));
		}
	}

	private void writeBestScore() {

		try (DataOutputStream dstream = new DataOutputStream(new FileOutputStream(pathFileBest))) {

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
		final boolean isRegistered = this.bestScoreMap.containsKey(NAME);
		if (!isRegistered || (isRegistered && this.bestScoreMap.get(NAME) < score)) {
			this.bestScoreMap.put(NAME, score);
		}
	}

	@Override
	public final String textBestScore() {
		return BESTSCORELAB + this.getBestScore();
	}

}
