package minigame.controller;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javax.swing.SwingUtilities;

import org.apache.commons.lang3.Pair;

import javagotchi.model.Javagotchi;
import minigame.main.MiniGame;

import minigame.model.FactoryModel.GameState;
import minigame.model.GameTable;
import minigame.model.Score;
import minigame.model.Time;
import minigame.utility.Utility;

import minigame.view.MenuMiniGame;
import minigame.view.ViewMiniGame;
/**
 * 
 * @author maric
 *
 */
public final class ControllerMiniGameImpl implements ControllerMiniGame {

	/**
	 * 
	 */
	private static Javagotchi javagotchi;

	private GameState gameState = GameState.NULL;
	private MenuMiniGame menu;

	private GameTable gameTable = MiniGame.getFactoryController().getFactoryModel().createGameTable();
	private Time time;
	private Score score;
	private ViewMiniGame actualGame;

	private static class LazyController {
		private static final ControllerMiniGame CONTROLLER = new ControllerMiniGameImpl();
	}

	private ControllerMiniGameImpl() {
	}

	/**
	 * 
	 * @return Controller instance
	 */
	public static ControllerMiniGame getInstance() {
		return LazyController.CONTROLLER;
	}

	/**
	 * 
	 * @return javagotchi chosen
	 */
	public Javagotchi getGotchi() {
		return javagotchi;
	}

	/**
	 * 
	 * @param java
	 *            javagotchi chosen
	 */
	public void setGotchi(final Javagotchi java) {
		Utility.log("Set Javagotchi");
		javagotchi = java;
	}

	@Override
	public String getFileBestScore() {
		return System.getProperty("user.home") + System.getProperty("file.separator") + "BestScore.txt";
	}

	private String getSaveGame() {
		return System.getProperty("user.home") + System.getProperty("file.separator") + "SaveGame"
				+ javagotchi.getInformation().getName() + ".txt";
	}

	@Override
	public boolean existFileSaveGame() {
		return existFile(getSaveGame());
	}

	@Override
	public boolean existFileBestScore() {
		return existFile(getFileBestScore());
	}

	private boolean existFile(final String path) {
		return Utility.createFile(path).exists();
	}
	
	@Override
	public void newGame() {
		initModel();
		actualGame = MiniGame.getFactoryController().getFactoryView().createViewMiniGame(null);
		actualGame.display();
		this.deleteGameSaved();
	}

	private void initModel() {
		score = MiniGame.getFactoryController().getFactoryModel().createScore();
		gameTable = MiniGame.getFactoryController().getFactoryModel().createGameTable();
		time = MiniGame.getFactoryController().getFactoryModel().createTime(null);
	}
	
	private void deleteGameSaved() {
		if (existFileSaveGame()) {
			Utility.createFile(getSaveGame()).delete();
		}
	}

	@Override
	public void startGame() {
		this.setGameState(GameState.STARTED);
		time.start();
		check();
	}

	@Override
	public void playGame() {
		this.move();
		score.setScore();
		updateScoreGui();
		actualGame.repaintWorld();
	}

	private void move() {
		gameTable.move();
		final Iterator<Pair<Integer, Integer>> it = gameTable.getCoords().iterator();
		actualGame.getButtons().forEach(b -> b.setCoord(it.next()));
	}

	private void updateScoreGui() {
		if (this.isInUseViewGame()) {
			SwingUtilities.invokeLater(() -> actualGame.setScore(score.textScore()));
		}
	}

	private boolean isInUseViewGame() {
		return actualGame != null;
	}

	@Override
	public void pauseGame() {
		actualGame.reActive(false);
		if (this.isGameState(GameState.STARTED)) {
			time.stopTimer();
		}
		this.setGameState(GameState.PAUSE);
		MiniGame.getFactoryController().getFactoryView().createViewPause().display();
		check();
	}

	@Override
	public void resumeGame() {
		actualGame.reActive(true);
		if (time.isTimeGame()) {
			this.setTime(time.restart());
			time.start();
			this.setGameState(GameState.STARTED);
		} else if (time.isTimeStart()) {
			this.setGameState(GameState.NULL);
		} else {
			MiniGame.getFactoryController().getFactoryView().createViewGameOver();
			this.setGameState(GameState.OVER);
		}
		check();
	}

	@Override
	public void endGame() {
		this.setGameState(GameState.OVER);
		check();
		time.stopTimer();
		MiniGame.getFactoryController().getFactoryView().createViewGameOver();
	}

	@Override
	public void resetGame() {
		actualGame.dispose();
		this.newGame();
	}

	@Override
	public void saveGame() {
		this.writeGame();
		actualGame.dispose();
		menu.setEnableContinueGame(true);
		menu.display();
	}

	private void writeGame() {
		try (ObjectOutputStream objectOutputStream = new ObjectOutputStream(
				new BufferedOutputStream(new FileOutputStream(getSaveGame())))) {

			objectOutputStream.writeObject(score);
			objectOutputStream.writeObject(actualGame.getButtons());
			objectOutputStream.writeObject(time.getSeconds());

			objectOutputStream.close();
		} catch (IOException e1) {
			e1.printStackTrace();
		}
	}

	@Override
	public void continueGame() {
		this.setGame(readGameSaved());
		actualGame.reActive(true);
		actualGame.display();
		time.start();
		this.setGameState(GameState.STARTED);
		check();
	}

	private List<Object> readGameSaved() {

		final List<Object> list = new ArrayList<>();
		boolean check = true;
		try (ObjectInputStream objectInputStream = new ObjectInputStream(
				new BufferedInputStream(new FileInputStream(getSaveGame())))) {
			while (check) {
				try {
					list.add(objectInputStream.readObject());
				} catch (EOFException e) {
					check = false;
				}
			}
			objectInputStream.close();
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} 
		return list;
	}

	@SuppressWarnings("unchecked")
	private void setGame(final List<Object> readObject) {
		score = (Score) readObject.get(0);
		actualGame = MiniGame.getFactoryController().getFactoryView()
				.createViewMiniGame(((List<minigame.view.component.GameButton>) readObject.get(1)));
		this.setTime(MiniGame.getFactoryController().getFactoryModel().createTime((int) readObject.get(2)));
		actualGame.setTime(time.getSeconds());
	}

	@Override
	public void backToMenu() {
		check();
		if (this.isGameState(GameState.OVER)) {
			this.deleteGameSaved();
			menu.setEnableContinueGame(false);
		}
		actualGame.dispose();
		menu.display();
	}

	@Override
	public void exit() {
		MiniGame.getFactoryController().getMusic().closeAudio();

		Utility.log("Before: " + javagotchi.getHappiness().getLevel() + "," + javagotchi.getEnergy().getLevel() + ","
				+ javagotchi.getCleanliness().getLevel() + "," + javagotchi.getDiscipline().getLevel() + ","
				+ javagotchi.getHunger().getLevel());
		if (this.isGameState(GameState.OVER)) { // Se ha giocato
			// System.out.println("ELI DEVE AGGIORNARE HAPPINESS O ALTRO ");
			javagotchi.play();
			Utility.log("After: " + javagotchi.getHappiness().getLevel() + "," + javagotchi.getEnergy().getLevel() + ","
					+ javagotchi.getCleanliness().getLevel() + "," + javagotchi.getDiscipline().getLevel() + ","
					+ javagotchi.getHunger().getLevel());
		}
		System.exit(0);
	}

	@Override
	public MenuMiniGame getMenu() {
		if (menu == null) {
			menu = MiniGame.getFactoryController().getFactoryView().createMenu();
		}
		return menu;
	}

	@Override
	public ViewMiniGame getViewMiniGame() {
		return actualGame;
	}

	@Override
	public GameTable getGameTable() {
		return gameTable;
	}

	@Override
	public Time getTime() {
		if (time == null) {
			time = MiniGame.getFactoryController().getFactoryModel().createTime(null);
		}
		return time;
	}

	private void setTime(final Time time) {
		this.time = time;
	}

	@Override
	public Score getScore() {
		return score;
	}

	@Override
	public void setGameState(final GameState state) {
		gameState = state;
	}

	@Override
	public boolean isGameState(final GameState state) {
		return gameState.equals(state);
	}

	@Override
	public void updateTimeGui(final int sec) {
		if (this.isInUseViewGame()) {
			SwingUtilities.invokeLater(() -> actualGame.setTime(sec));
		}
	}

	// DEBUGGING
	@Override
	public String toString() {
		return "GameState: " + gameState + ", Time: " + time.getSeconds() + ", Score : " + score.getScore();
	}

	private void check() {
		Utility.log("Controller: " + this.toString());
	}

}
