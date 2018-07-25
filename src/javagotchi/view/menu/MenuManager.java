package javagotchi.view.menu;

public interface MenuManager {
	void showStartMenu();		//mostra il bottone di start
	void showInfoMenu();		//mostra le info riguardo il tamagotchi
	void showGuideMenu();		//mostra una breve guida utente del gioco
	void showInitMenu();		//mostra la schermata di inizializzazione del tamagotchi: avatar, nome, genere
	void showMainMenu();		//mostra le opzioni iniziali (gioca, info, guida, ...)
	void showSavedAvatarMenu();	//mostra gli slot con gli avatar salvati permette: di eliminarne uno, di crearne uno nuovo, o di giocare
}
