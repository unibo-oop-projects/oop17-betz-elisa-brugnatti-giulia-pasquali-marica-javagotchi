package javagotchi.controller;

import java.io.BufferedInputStream;
import java.util.Collections;
import java.io.BufferedOutputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javagotchi.model.Javagotchi;

public class InfoManagerImpl implements InfoManager {
    private static final String JAVAGOTCHI_FILE = System.getProperty("user.home") + System.getProperty("file.separator") + "infoTamagotchi.dat";    //file che puï¿½ contenere qulasiasi tipo di dato, non ne si conosce il contenuto finchï¿½ non li si apre
    private List<String> avatarUnavailable;
    private List<Javagotchi> listJavagotchi;
    private Object o = null;                        ////////////////////
    private int index;

    public InfoManagerImpl() {
        this.avatarUnavailable = new ArrayList<>();
        this.listJavagotchi = new ArrayList<>();
    }

    //RECUPERARE AVATAR SALVATI PRECEDENTEMENTE
    public void resumeFile() {
        try (ObjectInputStream objectInputStream = new ObjectInputStream(new BufferedInputStream(new FileInputStream(JAVAGOTCHI_FILE)))) {
            System.out.println("[JavagotchiManager] information file found.");
            //REINIZIALIZZO LA LISTA DEGLI AVATAR SALVATI
           while ((o = objectInputStream.readObject()) != null) {
                this.listJavagotchi.add((Javagotchi) o);
                o = null;
            }
           //REINIZIALIZZO LA LISTA DEGLI AVATAR NON DISPONIBILI
           this.listJavagotchi.forEach(l -> {
                System.out.println("read " + l.getInformation().getName().toUpperCase());
                this.avatarUnavailable.add(l.getInformation().getAvatar().toString());
            });
       } catch (FileNotFoundException e2) {
           System.out.println("[JavagotchiManager] information file not found. Trying to create a new one...");
           this.writeNewInfoFile();
           System.out.println("[JavagotchiManager] information file created.");
        } catch (ClassNotFoundException e2) {
            e2.printStackTrace();
        } catch (EOFException eof) {

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    //NUOVO FILE CONTENENTE 0 AVATAR
    public void writeNewInfoFile() {
        try {
            File f = new File(JAVAGOTCHI_FILE);
            f.createNewFile();
            System.out.println("[JavagotchiManager] Created new Information file in " + JAVAGOTCHI_FILE);
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    //SCRITTURA SU FILE DELLA LISTA DEGLI AVATAR SALVATI
    public final void writeOnFile(final List<Javagotchi> javagotchi) {
          try (ObjectOutputStream objectOutputStream = new ObjectOutputStream(new BufferedOutputStream(new FileOutputStream(JAVAGOTCHI_FILE)))) {
              listJavagotchi.forEach(e -> { 
              try {
                  objectOutputStream.writeObject(listJavagotchi.get(this.listJavagotchi.indexOf(e)));
              } catch (IOException e1) {
                  e1.printStackTrace();
              }
          });
          objectOutputStream.close();
          System.out.println("[JavagotchiManager] Writing Info object to " + JAVAGOTCHI_FILE);
          } catch (IOException e1) {
              e1.printStackTrace();
          }
      }
    //AGGIUNTA DI UN AVATAR ALLA LISTA (NON AL FILE)
    public final void addAvatarToList(final Javagotchi javagotchi) {
        this.listJavagotchi.add(javagotchi);
        this.avatarUnavailable.add(javagotchi.getInformation().getAvatar().toString());
        this.writeOnFile(listJavagotchi);                                         //SOLO FINCHè ELI NON METTE IL PULSANTE DI SALVATAGGIO
    }

    //ELIMINAZIONE DI UN AVATAR DALLA LISTA (NON DAL FILE)
    public void deleteAvatar(String element) {
        this.listJavagotchi.forEach(l -> {
            if (l.getInformation().getName().equalsIgnoreCase(element)) {
                index = this.listJavagotchi.indexOf(l);
            }
        });
        this.listJavagotchi.remove(index);
        this.avatarUnavailable.remove(index);
    }


      public final List<Javagotchi> getListJavagotchi() {
          return listJavagotchi;
      }

       public final List<String> getListUnavatarAvailable() {
         return this.avatarUnavailable;
     }

      /*
     //ELIMINAZIONE DI UN AVATAR
     @Override
     public void deleteAvatar(List<String> list) {
         this.listInt = new ArrayList<>();
         //COSì FUNZIONA
         list.forEach(i->{
             listJavagotchi.forEach(e-> {
                 if (e.getInformation().getName().equalsIgnoreCase(i)) {
                     System.out.println("UGUALI" + listJavagotchi.indexOf(e) + list.indexOf(i));
                     listInt.add(this.listJavagotchi.indexOf(e));
                 }
             });
             System.out.println("finito salvataggio  lunghezza lista" + this.listInt.size());
         });
         //Collections.reverse(listInt);
         listInt.forEach (e->{
             int index= listInt.indexOf(e);
             System.out.println("inizio rimozione");
             System.out.println("indice e " + e + this.listJavagotchi.get(e).getInformation().getName());
             this.listJavagotchi.remove(index);
         });

         File f = new File(JAVAGOTCHI_FILE);
         try {
             f.createNewFile();
         } catch (IOException e2) {
             e2.printStackTrace();
         }
         try (ObjectOutputStream objectOutputStream = new ObjectOutputStream(new BufferedOutputStream(new FileOutputStream(JAVAGOTCHI_FILE)))) {
             this.avatarUnavailable = new ArrayList<>();
               listJavagotchi.forEach(e -> {
               this.avatarUnavailable.add(e.getInformation().getAvatar().toString());
               try {
                   objectOutputStream.writeObject(listJavagotchi.get(this.listJavagotchi.indexOf(e)));
               } catch (IOException e1) {
                   e1.printStackTrace();
               }
               });
               objectOutputStream.close();
         } catch (IOException e2) {    //aggiungi il controllo sulla NON esistenza del file
             e2.printStackTrace();
         }
     }*/
  }
