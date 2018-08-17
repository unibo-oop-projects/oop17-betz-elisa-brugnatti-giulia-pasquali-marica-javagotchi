package javagotchi.view.menu;

public class InfoTableLine {
	private final String name;
	private final String avatar;
	private final String gender;
	private final Integer age;
	private final Boolean alive;
	/**
	 * This is the constructor for this class
	 */
	public InfoTableLine(final String name, final String avatar, final String gender,final Integer age, final Boolean alive) {
		super();
		this.name = name;
		this.avatar = avatar;
		this.gender = gender;
		this.age = age;
		this.alive = alive;
	}
	/**
	 * 
	 * @return
	 */
	public String getName() {
		return name;
	}
	/**
	 * 
	 * @return
	 */
	public String getAvatar() {
		return avatar;
	}
	/**
	 * 
	 * @return
	 */
	public String getGender() {
		return gender;
	}
	/**
	 * 
	 * @return
	 */
	public Integer getAge() {
		return age;
	}
	/**
	 * 
	 * @return string
	 */
	public String getAlive() {
		return alive.toString();
	}
}
