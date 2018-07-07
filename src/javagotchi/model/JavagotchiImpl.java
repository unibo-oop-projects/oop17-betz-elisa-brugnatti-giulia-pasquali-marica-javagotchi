package javagotchi.model;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import Model.NeedImpl;


public class JavagotchiImpl implements Javagotchi {
    private Information info;
	//private NeedImpl needs = NeedImpl.getInstance();
	private NeedImpl needs;
	
	
	public JavagotchiImpl() {
		info= new InformationImpl();
		needs= new NeedImpl();
	}
	
	public void setInfo (String name, Gender gender, Avatar avatar) {
		this.info.setName(name);
		this.info.setGender(gender);
		this.info.setAvatar(avatar);
		System.out.println("JAVAGOTCHIIMPL saved \n\t"+  "NAME : " + this.info.getName() +
												"\n\tGENDER : " + this.info.getGender()
												+"\n\tAVATAR : " + this.info.getAvatar());
	}
	
	public Information getInfo() {
		return info;
	}
}
