
package controler;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.time.LocalDate;
import java.util.ArrayList;
import model.Reservation;
import model.Room;

public class ReservationList extends ArrayList<Reservation> implements Workable<Reservation>{
    private final String pathFile = "reservationInfo.dat";
    private static final long serialVersionUID =  -5284773293154951632L;
    
    
    public  double calculateTotalPayment(Reservation reservation){
        return reservation.getRentalDay()*reservation.getRoom().getDailyRate();
    }
    
    public ArrayList<Room> isNotAvailableRoomForNow(){
        ArrayList<Room> roomWasReservation = new ArrayList<>();
        LocalDate dateNow = LocalDate.now();
        for (Reservation rev : this) {
            String endDate = rev.getEndDate(rev.getStartDate(), rev.getRentalDay());
            String[] tmp = endDate.split("/");
            endDate = tmp[2] + "-" + tmp[1] + "-" + tmp[0];
            LocalDate endDateLocal = LocalDate.parse(endDate);
            if(!dateNow.isAfter(endDateLocal)){
                roomWasReservation.add(rev.getRoom());
            }
        }
        return roomWasReservation;
    }
     
    public void showBasic(){
        for (Reservation rev : this) {
            rev.showBasic();
        }
    }

    @Override
    public void display() {
        System.out.println("List of reservations:");
        if(isEmpty()){
            System.out.println("List is empty.");
        }
        for (Reservation reservation : this) {
            reservation.showInforReservation();
                    
        }
    }
   
    public void display(String nationalID) {
        System.out.println("List of reservations: ");
        if (isEmpty()) {
            System.out.println("List is empty.");
        }
        for (Reservation reservation : this) {
            if(reservation.getGuest().getNationalID().equals(nationalID)){
                 reservation.showInforReservation();
            }
        }
    }

    @Override
    public boolean create(Reservation x) {
        this.add(x);
        return true;
    }

    @Override
    public boolean update(Reservation x) {
       return true;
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
            ArrayList<Reservation> temp = (ArrayList<Reservation>) of.readObject();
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
    public Reservation searchById(String id) {
        for (Reservation resevation : this) {
            if(resevation.getReservationID().equals(id)){
                return resevation;
            }
        }
       return null;
    }
   
    
}
