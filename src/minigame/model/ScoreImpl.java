package minigame.model;

//import java.util.HashMap;
//import java.util.Map;

/**
 * 
 * @author maric
 *
 */
public class ScoreImpl implements Score {

	/**
	 * 
	 */
	private static final int SCORE_START = 0;
	private int score;
	private static final int INC = 5;

//	private final String fileBestScore = System.getProperty("user.home") + System.getProperty("file.separator")
//			+ "BestScore.txt";
//	private static final String NAME = "";
//	private final Map<String, Integer> bestScoreMap = new HashMap<>();
	
	/**
	 * 
	 */
	public ScoreImpl() {
		score = SCORE_START;
	}
	
	@Override
	public int getScore() {
		return this.score;
	}

	@Override
	public void setScore() {
		this.score += INC;
	}


	@Override
	public int getBestScore() {
		return 0;
	}

}
