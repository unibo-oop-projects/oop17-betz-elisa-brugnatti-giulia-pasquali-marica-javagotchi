package Controller;

import java.util.List;

import Model.Information;

public interface InfoManager {
	public void writeOnFile();
	public List<String> readFromFile();
}
