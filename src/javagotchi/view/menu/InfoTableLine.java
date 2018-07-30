package javagotchi.view.menu;

public class InfoTableLine {
	private String name;
	private String avatar;
	private String gender;
	private Integer age;
	private Boolean alive;

	public InfoTableLine(String name, String avatar, String gender, Integer age, Boolean alive) {
		super();
		this.name = name;
		this.avatar = avatar;
		this.gender = gender;
		this.age = age;
		this.alive = alive;
	}

	public String getName() {
		return name;
	}

	public String getAvatar() {
		return avatar;
	}

	public String getGender() {
		return gender;
	}

	public Integer getAge() {
		return age;
	}
	
	public String getAlive() {
		return alive.toString();
	}
}
