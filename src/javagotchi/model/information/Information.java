package javagotchi.model.information;

public interface Information {

	String getName();

	Avatar getAvatar();

	Gender getGender();

	Integer getAge();

	void getOlder();

	void setName(String name);

	void setAvatar(Avatar avatar);

	void setGender(Gender gender);

}
