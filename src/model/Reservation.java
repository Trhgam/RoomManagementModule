
package model;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Arrays;


public class Reservation implements Serializable{
    private String reservationID;
    private Guest guest;
    private Room room;
    private int rentalDay;
    private String startDate;
    private String nameOfCoTenant;
    private double totalPrice;
    private static final long serialVersionUID = -1989223815438896004L;

    public Reservation(String reservationID, Guest guest, Room room, int rentalDay, String startDate, String nameOfCoTenant, double totalPrice) {
        this.reservationID = reservationID;
        this.guest = guest;
        this.room = room;
        this.rentalDay = rentalDay;
        this.startDate = startDate;
        this.nameOfCoTenant = nameOfCoTenant;
        this.totalPrice = totalPrice;
    }

    public Reservation() {
    }

    public String getReservationID() {
        return reservationID;
    }

    public void setReservationID(String reservationID) {
        this.reservationID = reservationID;
    }

    public Guest getGuest() {
        return guest;
    }

    public void setGuest(Guest guest) {
        this.guest = guest;
    }

    public Room getRoom() {
        return room;
    }

    public void setRoom(Room room){
        this.room = room;
    }

    public int getRentalDay() {
        return rentalDay;
    }

    public void setRentalDay(int rentalDay) {
        this.rentalDay = rentalDay;
    }

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getNameOfCoTenant() {
        return nameOfCoTenant;
    }

    public void setNameOfCoTenant(String nameOfCoTenant) {
        this.nameOfCoTenant = nameOfCoTenant;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }
    public String getEndDate(String startDate, int rentalDays){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String[] dateBefore = startDate.split("-");
        String startDateTmp = dateBefore[2]+ "/" + dateBefore[1] + "/" + dateBefore[0];
        try {
            LocalDate start = LocalDate.parse(startDateTmp, formatter);
            LocalDate end = start.plusDays(rentalDays);
            return end.format(formatter);
        } catch (DateTimeParseException e) {
            System.out.println("Invalid start date. " );
            return null;
        }
    }
   
    public void showInforAfterRegisterRoom(Reservation reservation) {
        System.out.println("===============================================================================");
        System.out.println("NOTICE:");
        System.out.println("Guest registered successfully for room " + reservation.getGuest().getRoomID());
        System.out.println("Rental from: " + getFormatDate(reservation.getStartDate()) + " for " + reservation.getRentalDay() + " days" );
    }
  
    public String getFormatDate(String date) {
        String[] dateBefore = date.split("-");
        String resultDate = dateBefore[2] + "/" + dateBefore[1] + "/" + dateBefore[0];
        return resultDate;
    }
    public void showInforReportByMonthYear(String monthYear){
        System.out.printf("| %-8s | %-18s | %-12s | %10.2f | %10.2f |\n",
                room.getId(), room.getName(),room.getType()
                ,room.getDailyRate(),room.getDailyRate()*rentalDay);
    }

    public void showInforReportByRoomType(){
        System.out.printf("| %-8s |  $%.2f|\n",
                room.getType(),(room.getDailyRate()*(double)rentalDay));
    }
    public void showBasic() {
         System.out.println("|" + "Reservation ID: " + reservationID + " | Guest: " + guest + "| room: " + room + "| rentalDay: " + rentalDay + "| startDate: " + startDate + "| nameOfCoTenant: " + nameOfCoTenant + "| totalPrice: " + totalPrice + '|');
    }

    public void showInforReservation() {
        System.out.println("--------------------------------------------------------------------");
        System.out.println("Guest information [National ID:" + this.guest.getNationalID() + "]");
        System.out.println("--------------------------------------------------------------------");
        System.out.println(" Full name       : " + formatName(this.guest.getFullName()));
        System.out.println(" Phone number    : " + this.guest.getPhoneNumber());
        System.out.println(" Birth day       : " + this.guest.getBirthDate());
        System.out.println(" Gender          : " + this.guest.getGender());
        System.out.println("--------------------------------------------------------------------");
        System.out.println(" Rental room     : " + this.room.getId());
        System.out.println(" Check in        : " + this.getStartDate());
        System.out.println(" Rental days     : " + this.rentalDay);
        System.out.println(" Check out       : " + this.getEndDate(startDate, rentalDay));
        System.out.println("--------------------------------------------------------------------");
        System.out.println("Room information:");
        System.out.println("+ ID         :  " + this.room.getId());
        System.out.println("+ Room       :  " + this.room.getName());
        System.out.println("+ Type       :  " + this.room.getType());
        System.out.println("+ Daily rate :  " + this.room.getDailyRate());
        System.out.println("+ Capacity   :  " + this.room.getCapacity());
        System.out.println("+ Funiture   :  " + this.room.getFurniture());
        System.out.println("--------------------------------------------------------------------");
    }
    public String formatName(String name) {
        String[] p = name.trim().split("\\s+");
        return p[p.length - 1] + (p.length > 1 ? ", " + String.join(" ", Arrays.copyOf(p, p.length - 1)) : "");
    }
}
