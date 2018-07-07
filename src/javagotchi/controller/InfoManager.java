package javagotchi.controller;

import java.util.List;

import javagotchi.model.Information;

public interface InfoManager {
	public void writeOnFile();
	public List<String> readFromFile();
}
