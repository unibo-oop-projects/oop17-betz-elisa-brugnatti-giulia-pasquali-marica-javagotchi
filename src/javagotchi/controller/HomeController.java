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

    private final EventHandler<ActionEvent> play = e -> this.javagotchi.play();
    private final EventHandler<ActionEvent> cure = e -> this.javagotchi.cure();
    private final EventHandler<ActionEvent> clean = e -> this.javagotchi.clean();
    private final EventHandler<ActionEvent> sleep = e -> this.javagotchi.sleep();
    private final EventHandler<ActionEvent> feed = e -> this.javagotchi.feed();
    private final EventHandler<ActionEvent> scold = e -> this.javagotchi.scold();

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
