package javagotchi.controller;

import java.util.List;

import javagotchi.model.Javagotchi;
import javagotchi.model.information.Information;


public interface InfoManager {	
	public void writeOnFile(Javagotchi javagotchi);
	public List<Javagotchi> getListJavagotchi() ;
	public List<String> getListUnavatarAvailable();
	public void writeNewInfoFile();
	public void deleteAvatar(List<String> list);
	public void resumeFile();
}