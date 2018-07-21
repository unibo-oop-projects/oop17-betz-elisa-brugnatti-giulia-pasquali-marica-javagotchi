package javagotchi.controller;

import java.util.List;

import javagotchi.model.Javagotchi;
import javagotchi.model.information.Information;


public interface InfoManager {	
	public void writeOnFile(List <Javagotchi> javagotchi);
	public void writeNewInfoFile();
	public List<Javagotchi> resumeFile();
	///////////////////////////////////////////////////////////////////////////////////////////////////////
	/*
	public void addAvatarToList(final Javagotchi javagotchi);
	public List<Javagotchi> getListJavagotchi() ;
	public List<String> getListUnavatarAvailable();
	public void deleteAvatar(String element);
	*/
}