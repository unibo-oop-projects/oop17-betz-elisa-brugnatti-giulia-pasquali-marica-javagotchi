package javagotchi.model.information;
/**
 * 
 * @author giulia
 *
 */
public interface Information {
    /**
     * this method return the name of the Javagotchi.
     * @return name
     */
    String getName();
    /**
     * this method return the avatar of the Javagotchi.
     * @return avatar
     */
    Avatar getAvatar();
    /**
     * this method return the gender of the Javagotchi.
     * @return name
     */
    Gender getGender();
    /**
     * this method return the age of the Javagotchi.
     * @return name
     */
    Integer getAge();
    /**
     * this method make the Javagotchi get older.
     * 
     */
    void getOlder();
    /**
     * this method set the name for the Javagotchi.
     * @param name name
     */
    void setName(String name);
}
