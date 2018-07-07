package javagotchi.controller;

import java.util.List;



public interface InfoManager {
	public void writeOnFile();
	public List<String> readFromFile();
}
