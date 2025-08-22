
package controler;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import model.Guest;


public class GuestList extends ArrayList<Guest> implements  Workable<Guest>{
    private final String pathFile = "guestInfo.dat";
    private static final long  serialVersionUID = 8287410985316197474L;
    @Override
    public void display() {
        for (Guest guest : this) {
            guest.showInfor();
        }
    }
  @Override
    public boolean create(Guest x) {
        this.add(x);
        return true;
    }

    @Override
    public boolean update(Guest x) {
       boolean check = false;
       Guest search = searchById(x.getNationalID());
       if(search != null){
          search.setFullName(x.getFullName());
          search.setBirthDate(x.getBirthDate());
          search.setGender(x.getGender());
          search.setPhoneNumber(x.getPhoneNumber());
          search.setRoomID(x.getRoomID());
          check = true;
       }
       return check;
    }

    @Override
    public boolean readFromFile() {
        FileInputStream f = null;
        ObjectInputStream of = null;
        File checkFile = new File(pathFile);
        if (!checkFile.exists()) {
            try {
                checkFile.createNewFile();
                return true; 
            } catch (IOException e) {
                System.err.println("Failed to create new file: " + e.getMessage());
                return false;
            }
        }
        if (checkFile.length() == 0) {
            return true; 
        }
        try {
            f = new FileInputStream(pathFile);
            of = new ObjectInputStream(f);
            ArrayList<Guest> temp = (ArrayList<Guest>) of.readObject();
            this.clear();        
            this.addAll(temp); 
            return true;
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error reading file: " + e.getMessage());
            return false;
        } finally {
            try {
                if (of != null) {
                    of.close();
                }
                if (f != null) {
                    f.close();
                }
            } catch (IOException e) {
                System.err.println("Error closing file " + e.getMessage());
            }
        }
    }

    @Override
    public boolean saveToFile() {
        FileOutputStream f = null;
        ObjectOutputStream of = null;
        try {
            f = new FileOutputStream(pathFile);
            of = new ObjectOutputStream(f);
            of.writeObject(this);
            return true;
        } catch (IOException e) {
            System.out.println("error file" + e.getMessage());
            return false;
        } finally {
            try {
                if (of != null) {
                    of.close();
                }
                if (f != null) {
                    f.close();
                }
            } catch (IOException e) {
                System.out.println("error closing file" + e.getMessage());
            }
        }
    }

    @Override
    public Guest searchById(String nationalID) {
        for (Guest guest : this) {
            if(guest.getNationalID().equals(nationalID)){
                return guest;
            }
        }
        return null;
    }
    public boolean isIdExist(String nationalID){
         for (Guest guest : this) {
            if(guest.getNationalID().equals(nationalID)){
                return true;
            }
        }
        return false;
    }
}
