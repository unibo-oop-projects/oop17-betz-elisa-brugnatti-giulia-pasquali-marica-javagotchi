package javagotchi.controller;

import java.awt.event.ActionListener;
import java.io.File;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javagotchi.model.Javagotchi;
import javagotchi.model.information.Avatar;
import javagotchi.view.home.HomeView;

public class HomeController {

    private Javagotchi javagotchi;

    private final ActionListener dropCleanliness = e -> this.javagotchi.getCleanliness().decLevel();
    private final ActionListener dropEnergy = e -> this.javagotchi.getEnergy().decLevel();
    private final ActionListener dropHunger = e -> this.javagotchi.getHunger().decLevel();
    private final EventHandler<ActionEvent> play = e -> this.play();
    private final EventHandler<ActionEvent> cure = e -> this.cure();
    private final EventHandler<ActionEvent> clean = e -> this.clean();
    private final EventHandler<ActionEvent> sleep = e -> this.sleep();
    private final EventHandler<ActionEvent> feed = e -> this.feed();
    private final EventHandler<ActionEvent> scold = e -> this.scold();

     /**
     * Getter for the ActionListener dropCleanliness.
     * 
     * @return the ActionListener dropCleanliness
     */
    public final ActionListener getDropCleanliness() {
        return dropCleanliness;
    }

    /**
     * Getter for the ActionListener dropEnergy.
     * 
     * @return the ActionListener dropEnergy
     */
    public final ActionListener getDropEnergy() {
        return dropEnergy;
    }

    /**
     * Getter for the ActionListener dropHunger.
     * 
     * @return the ActionListener dropHunger
     */
    public final ActionListener getDropHunger() {
        return dropHunger;
    }

    /**
     * Getter for the EventHandler play.
     * 
     * @return the EventHandler play.
     */
    public EventHandler<ActionEvent> getPlay() {
        return play;
    }

    /**
     * Getter for the EventHandler cure.
     * 
     * @return the EventHandler cure.
     */

    public EventHandler<ActionEvent> getCure() {
        return cure;
    }

    /**
     * Getter for the EventHandler clean.
     * 
     * @return the EventHandler clean.
     */

    public EventHandler<ActionEvent> getClean() {
        return clean;
    }

    /**
     * Getter for the EventHandler sleep.
     * 
     * @return the EventHandler sleep.
     */

    public EventHandler<ActionEvent> getSleep() {
        return sleep;
    }

    /**
     * Getter for the EventHandler feed.
     * 
     * @return the EventHandler feed.
     */

    public EventHandler<ActionEvent> getFeed() {
        return feed;
    }

    /**
     * Getter for the EventHandler scold.
     * 
     * @return the EventHandler scold.
     */

    public EventHandler<ActionEvent> getScold() {
        return scold;
    }


    /**
     * Home controller constructor.
     * 
     * @param javagotchi
     *           the javagotchi chosen to play
     */
    public HomeController(final Javagotchi javagotchi) {
        this.javagotchi = javagotchi; 
    }

    /**
     * Method to feed the javagotchi. 
     * It increases the Hunger and the Happiness but makes the Cleanliness drop.
     */
    public final void feed() {
        this.javagotchi.getHunger().incLevel();
        this.javagotchi.getHappiness().incLevel();
        this.javagotchi.getCleanliness().decLevel();
    }

    /**
     * Method to cure the javagotchi. 
     * It increases the Health but makes the Happiness drop.
     */
    public final void cure() {
        this.javagotchi.getHealth().incLevel();
        this.javagotchi.getHappiness().incLevel();
    }

    /**
     * Method to clean the javagotchi. 
     * It increases the Cleanliness but makes the Happiness drop.
     */
    public final void clean() {
        this.javagotchi.getCleanliness().incLevel();
        this.javagotchi.getHappiness().decLevel();
    }

    /**
     * Method to make the javagotchi sleep. 
     * It increases the Energy but makes the Hunger drop.
     */
    public final void sleep() {
        this.javagotchi.getEnergy().incLevel();
        this.javagotchi.getHunger().decLevel();
    }

    /**
     * Method to scold the javagotchi. 
     * It increases the Discipline but makes the Happiness drop.
     */
    public final void scold() {
        this.javagotchi.getDiscipline().incLevel();
        this.javagotchi.getHappiness().decLevel();
    }

    /**
     * Method to play with the javagotchi. 
     * It increases the Happiness but makes the Energy, 
     * the Cleanliness, the Discipline and the Hunger drop.
     */
    public final void play() {
        //chiama il metodo per giocare e poi torna qua ...
        this.javagotchi.getEnergy().decLevel();
        this.javagotchi.getCleanliness().decLevel();
        this.javagotchi.getDiscipline().decLevel();
        this.javagotchi.getHunger().decLevel();
        this.javagotchi.getHappiness().incLevel();
    }
    
    public void setInitLevels(HomeView hv) {
        hv.getCleanliness().setProgress(this.javagotchi.getCleanliness().getLevel());
        hv.getDiscipline().setProgress(this.javagotchi.getDiscipline().getLevel());
        hv.getEnergy().setProgress(this.javagotchi.getEnergy().getLevel());
        hv.getHappiness().setProgress(this.javagotchi.getHappiness().getLevel());
        hv.getHealth().setProgress(this.javagotchi.getHealth().getLevel());
        hv.getHunger().setProgress(this.javagotchi.getHunger().getLevel());
    }

    public void setAvatarImage(HomeView hv) {
        String imgpath = "";
        if (this.javagotchi.getInformation().getAvatar() == Avatar.CAT) {
            imgpath = "cat.gif";
        } else if (this.javagotchi.getInformation().getAvatar() == Avatar.PANDA) {
            imgpath = "panda.gif";
        } else if (this.javagotchi.getInformation().getAvatar() == Avatar.FOX) {
            imgpath = "fox.gif";
        }
         File file = new File(HomeView.class.getClassLoader().getResource(imgpath).toExternalForm());
         Image image = new Image(file.toURI().toString());
         hv.getAvatar().setImage(image);
    }

}
