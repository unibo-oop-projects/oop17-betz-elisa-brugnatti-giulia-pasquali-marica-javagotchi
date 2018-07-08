package javagotchi.controller;

import java.util.List;

import javagotchi.model.information.Information;


public interface InfoManager {	
	public void writeOnFile(Information info);
	public List<Information> getListInfo() ;
	public List<String> getListUnavatarAvailable();
}
