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

import org.apache.commons.lang3.Pair;

import javagotchi.controller.home.HomeController;
import minigame.main.MiniGame;

import minigame.model.Model;
import minigame.model.ModelImpl;
import minigame.model.Score;
import minigame.model.TimeImpl;
import minigame.utility.Utility;

import minigame.view.View;
import minigame.view.ViewImpl;
/**
 * 
 * @author maric
 *
 */
public final class ControllerMiniGameImpl implements ControllerMiniGame {

	/**
	 * 
	 */
	private final View view = new ViewImpl();
	private final Model model = new ModelImpl();
	private HomeController hc;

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

	@Override
	public void newGame() {
		model.initModel();
		view.setViewMiniGame(MiniGame.getFactoryController().getFactoryView().createViewMiniGame(null));
		view.getViewMiniGame().display();
		this.deleteGameSaved();
	}

	private void deleteGameSaved() {
		if (existFileSaveGame()) {
			Utility.createFile(getSaveGame()).delete();
		}
	}

	@Override
	public void startGame() {
		model.setGameState(Model.GameState.STARTED);
		model.getTime().start();
		check();
	}

	@Override
	public void playGame() {
		this.move();
		model.getScore().setScore();
		view.updateScoreGui(model.getScore().textScore());
		view.getViewMiniGame().repaintWorld();
	}

	private void move() {
		final Iterator<Pair<Integer, Integer>> it = model.getGameTable().move().iterator();
		view.getViewMiniGame().getButtons().forEach(b -> b.setCoord(it.next()));
	}


	@Override
	public void pauseGame() {
		view.getViewMiniGame().reActive(false);
		if (model.isGameState(Model.GameState.STARTED)) {
			model.getTime().stopTimer();
		}
		model.setGameState(Model.GameState.PAUSE);
		MiniGame.getFactoryController().getFactoryView().createViewPause().display();
		check();
	}

	@Override
	public void resumeGame() {
		view.getViewMiniGame().reActive(true);
		if (model.getTime().isTimeGame()) {
			model.setTime(model.getTime().restart());
			model.getTime().start();
			model.setGameState(Model.GameState.STARTED);
		} else if (model.getTime().isTimeStart()) {
			model.setGameState(Model.GameState.NULL);
		} else {
			MiniGame.getFactoryController().getFactoryView().createViewGameOver();
			model.setGameState(Model.GameState.OVER);
		}
		check();
	}

	@Override
	public void endGame() {
		model.setGameState(Model.GameState.OVER);
		check();
		model.getTime().stopTimer();
		MiniGame.getFactoryController().getFactoryView().createViewGameOver();
	}

	@Override
	public void resetGame() {
		view.getViewMiniGame().dispose();
		this.newGame();
	}

	@Override
	public void saveGame() {
		this.writeGame();
		view.getViewMiniGame().dispose();
		view.getMenu().setEnableContinueGame(true);
		view.getMenu().display();
	}

	private void writeGame() {
		try (ObjectOutputStream objectOutputStream = new ObjectOutputStream(
				new BufferedOutputStream(new FileOutputStream(getSaveGame())))) {

			objectOutputStream.writeObject(model.getScore());
			objectOutputStream.writeObject(view.getViewMiniGame().getButtons());
			objectOutputStream.writeObject(model.getTime().getSeconds());

			objectOutputStream.close();
		} catch (IOException e1) {
			e1.printStackTrace();
		}
	}

	@Override
	public void continueGame() {
		this.setGame(readGameSaved());
		view.getViewMiniGame().reActive(true);
		view.getViewMiniGame().display();
		model.getTime().start();
		model.setGameState(Model.GameState.STARTED);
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
		model.setScore((Score) readObject.get(0));
		view.setViewMiniGame(MiniGame.getFactoryController().getFactoryView()
				.createViewMiniGame(((List<minigame.view.component.GameButton>) readObject.get(1))));
		model.setTime(new TimeImpl((int) readObject.get(2)));
		view.getViewMiniGame().setTime(model.getTime().getSeconds());
	}

	@Override
	public void backToMenu() {
		check();
		if (model.isGameState(Model.GameState.OVER)) {
			this.deleteGameSaved();
			view.getMenu().setEnableContinueGame(false);
		}
		view.getViewMiniGame().dispose();
		view.getMenu().display();
	}

	@Override
	public void exit() {
		MiniGame.getFactoryController().getMusic().closeAudio();
		this.hc.getTimers().start();
	}
	
	@Override
	public Model getModel() {
		return model;
	}
	
	@Override
	public View getView() {
		return view;
	}

	private String getSaveGame() {
		return System.getProperty("user.home") + System.getProperty("file.separator") + "SaveGame"
				+ model.getGotchi().getInformation().getName() + ".txt";
	}

	@Override
	public boolean existFileSaveGame() {
		return Utility.existFile(getSaveGame());
	}


	private void check() {
		Utility.log("Controller: " + model.toString());
	}

	@Override
	public void setHomeController(final HomeController hc) {
		this.hc = hc;
	}
}
