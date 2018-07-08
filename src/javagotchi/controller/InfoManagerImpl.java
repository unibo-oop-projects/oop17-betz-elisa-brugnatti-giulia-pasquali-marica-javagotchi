package javagotchi.controller;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;

import javagotchi.model.information.Information;



public class InfoManagerImpl implements InfoManager{
	private static final String INFO_FILE = System.getProperty("user.home") + System.getProperty("file.separator") + "infoTamagotchi.dat";	//file che pu� contenere qulasiasi tipo di dato, non ne si conosce il contenuto finch� non li si apre
    private List<Information> listInformation;
	private List<String> avatarUnavailable;		// ma sta lista andrà qua o nel model?

	public InfoManagerImpl() {
    	listInformation = new ArrayList<>();

    	// ma sta lista andrà qua o nel model?
    	this.avatarUnavailable = new ArrayList<>();	
	}

    public List<String> getListUnavatarAvailable(){
    	return this.avatarUnavailable;
    }

	public List<Information> getListInfo() {
		FileInputStream fileIn;
		List<Information> listInformation1 = new ArrayList<>();
		try {
			fileIn = new FileInputStream(INFO_FILE);
			ObjectInputStream in = new ObjectInputStream(fileIn);
			this.listInformation.forEach(e -> {
				try {
					listInformation1.add((Information) in.readObject());
				} catch (IOException | ClassNotFoundException e1) {
					e1.printStackTrace();
				}
				/*
				System.out.println("READING \\t\\n \" + listInformation.get(this.listInformation.indexOf(e)).getName().toUpperCase() + \"\\n\" \n" + 
						"						+ listInformation.get(this.listInformation.indexOf(e)).getAvatar().toString() + \"\\n\" \n" + 
						"						+ listInformation.get(this.listInformation.indexOf(e)).getGender().toString());\n" + 
						"						*/
			});
	        in.close();
	        fileIn.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
		System.out.println("getInfoList closing");
		return listInformation1;
	}
	
	public void writeOnFile(Information info) {
		try {
			this.listInformation.add(info);
			//this.avatarUnavailable.add(listInformation.get(0).getAvatar().toString());		// ma sta lista andrà qua o nel model?
			avatarUnavailable = new ArrayList<>();
			FileOutputStream fileOut = new FileOutputStream(INFO_FILE);
			System.out.println("file created");
			ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOut);
			listInformation.forEach(e -> {
				this.avatarUnavailable.add(e.getAvatar().toString());
				System.out.println("Added to avatarUnavailable list  " + e.getAvatar().toString());
				System.out.println("list user setting  " + listInformation.get(this.listInformation.indexOf(e)).getAvatar());
				try {
					objectOutputStream.writeObject(listInformation.get(this.listInformation.indexOf(e)));
				} catch (IOException e1) {
					e1.printStackTrace();
				}
				/*
				System.out.println("WRITING: \t\n " + listInformation.get(this.listInformation.indexOf(e)).getName().toUpperCase() + "\n" 
						+ listInformation.get(this.listInformation.indexOf(e)).getAvatar().toString() + "\n" 
						+ listInformation.get(this.listInformation.indexOf(e)).getGender().toString());
						*/
				System.out.println("[infoManagerImpl] list AvatarUnvailable " + this.avatarUnavailable.get(this.listInformation.indexOf(e)));
			});
			objectOutputStream.close();
			fileOut.close();
			System.out.println("[InfoManager] Writing Info object to " + INFO_FILE);
		} catch (IOException e1) {
			e1.printStackTrace();
		}
	}
}