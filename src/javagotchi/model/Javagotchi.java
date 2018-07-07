package javagotchi.model;

import java.util.ArrayList;
import java.util.List;

public interface Javagotchi {
	void setInfo (String name, Gender gender, Avatar avatar);
	public Information getInfo();
}
