package javagotchi.model.information;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.Serializable;

import javax.swing.Timer;

import org.graalvm.compiler.virtual.phases.ea.PartialEscapeBlockState.Final;


public class InformationImpl implements Information, Serializable {

	private static final long serialVersionUID = 6317661835084379622L;
	private String name;
	private int age;
	private Gender gender;
	private Avatar avatar;
	
	/**
     * Constructor; it sets the initial field of the Javagotchi.
     */
	public InformationImpl(String name, Gender gender, Avatar avatar) {
		this.name = name;
		this.gender = gender;
		this.avatar = avatar;
		this.age = 0;
	}


	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setGender(Gender gender) {
		this.gender = gender;
	}

	public Gender getGender() {
		return gender;
	}

	public Avatar getAvatar() {
		return avatar;
	}

	public void setAvatar(Avatar avatar) {
		this.avatar = avatar;
	}

	public Integer getAge() {
		return age;
	}

	public void getOlder() {
		this.age++;
	}
}
