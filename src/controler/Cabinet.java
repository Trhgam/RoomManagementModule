package controler;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import model.Guest;
import model.Reservation;
import model.Room;
import util.Inputter;

public class Cabinet {

    private RoomList roomList = new RoomList();
    private GuestList guestList = new GuestList();
    private ReservationList reservationList = new ReservationList();

    public void importDataFromAllFile() {
        reservationList.readFromFile();
        guestList.readFromFile();
        roomList.readFromFile(false);
    }

    public void readFileRoomAndInformation() {
        roomList.readFromFile();
    }

    public void displayRoomAvailable() {
        if (roomList.isEmpty()) {
            System.out.println("Room list is currently empty,not loaded yet");
        } else {
            roomList.display();
        }
    }
    public void enterNewInformationGuest() {
        String nationalID;
        String name;
        String phone;
        String birthDay;
        String gender;
        String startDate;
        Room foundRoom = null;
        ArrayList<Room> roomNull = new ArrayList<>();
        int rentalDays = 0;
        while (true) {
            nationalID = Inputter.inputString("Nhập số CCCD: ", "CCCD is invalid format", "^\\d{12}$");
            if (guestList.isIdExist(nationalID)) {
                Guest guestHadReservation = guestList.searchById(nationalID);
                name = guestHadReservation.getFullName();
                birthDay = guestHadReservation.getBirthDate();
                gender = guestHadReservation.getGender();
                phone = guestHadReservation.getPhoneNumber();
            } else {              
                String firstName = Inputter.formatEachWord(Inputter.inputString("Enter first name: ", "Invalid format. Please try again.", "^[A-Za-z ]+$"));
                String lastName = Inputter.formatEachWord(Inputter.inputString("Enter last name: ", "Invalid format. Please try again.", "^[A-Za-z ]+$"));
                name = lastName + " " + firstName;
                while (true) {
                    LocalDate dateNow = LocalDate.now();   
                    String birthDayTmp = Inputter.inputString("Enter  birthday (DD/MM/YYYY): ", "Please enter the date in the correct format (e.g., DD/MM/YYYY)..", "^(0[1-9]|[12]\\d|3[01])/(0[1-9]|1[0-2])/\\d{4}$");// vdu 23/09/2025
                    String[] date = birthDayTmp.split("/");
                    String convertedDate = date[2] + "-" + date[1] + "-" + date[0];
                    try {
                        LocalDate birthDayLocalDate = LocalDate.parse(convertedDate);
                        if (!birthDayLocalDate.isBefore(dateNow)) {
                            System.out.println("Birthday must be in the past!!!");
                            throw new Exception();
                        }else if(birthDayLocalDate.getYear() < 1920){
                            System.out.println("Year must be 1925 or later.");
                            throw new Exception();
                        }else {
                            birthDay = birthDayLocalDate.toString();
                            break;
                        }
                    }catch(Exception e){
                        System.out.print("Valid birthday entered!!");
                    }
                }
                gender = Inputter.formatEachWord(Inputter.inputString("Enter your gender : ", "Please enter true format", "^(?i)(male|female)$"));
                phone = Inputter.inputPhoneNumber("Enter phone number: ", "Invalid phone number format. Phone number must start with 09, 03, or 07 and be 10 digits long.");
            }
         
            while (true) {
                LocalDate dateNow = LocalDate.now();
                String[] date = Inputter.inputString("Please enter the start date dd/mm/yyyy: ", "Please folow string format", "^(0[1-9]|[12][0-9]|3[01])/(0[1-9]|1[0-2])/([0-9]{4})$").split("/");
                String convertedDate = date[2] + "-" + date[1] + "-" + date[0];
                try {
                    LocalDate futureToOrganize = LocalDate.parse(convertedDate);//luu ngay to chuc tiec trong tuong lai 
                    if (!futureToOrganize.isAfter(dateNow)) {
                        System.out.println("Order date must be in the future!!!");
                        continue;
                    } else {
                        startDate = futureToOrganize.toString();
                        rentalDays = Inputter.inputInt("Please enter the number of rental days: ", "Not empty", 1, 30);
                        roomNull = isAvailableRoomForDateOrrder(startDate, rentalDays, null);
                    }
                    if (roomNull.isEmpty()) {
                        System.out.println("No rooms are available for the selected period. Please choose a different date");
                    } else {
                        break;
                    }
                } catch (Exception E) {
                    System.out.println("Invalid format day!!!");
                }
            }
            
            for (Room room : roomNull) {
                room.showInfor();
            }
            
            while (true) {
                String roomIdTmp = Inputter.inputString("Enter roomID ", "Not null", "^R\\d{3}$");
                for (Room room : roomNull) {
                    if (room.getId().equalsIgnoreCase(roomIdTmp)) {  
                        foundRoom = room;
                        break;
                    }
                }
                if (foundRoom != null) {
                    break; 
                } else {
                    System.out.println("RoomID not found. Please try again.");
                }
            }
            double totalPrice = foundRoom.getDailyRate() * rentalDays;
            Date currentDate = new Date();
            SimpleDateFormat sdf = new SimpleDateFormat("ddMMyyyyHHmmss");              
            String formattedDate = sdf.format(currentDate);
            String reservationID = formattedDate;
            String nameOfCotenant = Inputter.inputStringToAcceptNull("Please enter the name of co-tenant (if any, if not enter null): ");
            Guest newGuest = new Guest(nationalID, name, birthDay, gender, phone, foundRoom.getId());
            Reservation newRer = new Reservation(reservationID, newGuest, foundRoom, rentalDays, startDate, nameOfCotenant, totalPrice);
            if (newRer != null) {
                newRer.showInforAfterRegisterRoom(newRer);
                guestList.add(newGuest);
                reservationList.add(newRer);
                break;
            } else {
                System.out.println("Failed to add.");
            }
            String choice = Inputter.inputString("Do you want to continue? [y/n]: ", " Cannot be empty !!", "^[YyNn]$");
            if (choice.equalsIgnoreCase("n")) {
                break;
            }
        }
    }
    public ArrayList<Room> isAvailableRoomForDateOrrder(String startDate, int rentalDates,Reservation reservationToIgnore) {
        ArrayList<Room> roomAvailable = new ArrayList<>();
        LocalDate newStart = LocalDate.parse(startDate);
        LocalDate newEnd = newStart.plusDays(rentalDates - 1);
        for (Room room : roomList) {
            boolean isAvailable = true;
            for (Reservation rev : reservationList) {
                if (rev == reservationToIgnore) continue;
                if (rev.getRoom().equals(room)) {
                    LocalDate existingStart = LocalDate.parse(rev.getStartDate());
                    LocalDate existingEnd = existingStart.plusDays(rev.getRentalDay() - 1);
                    if (!(newEnd.isBefore(existingStart) || newStart.isAfter(existingEnd))) {
                        isAvailable = false;
                        break;
                    }
                }
            }
            if (isAvailable) {
                roomAvailable.add(room);
            }
        }
        return roomAvailable;
    }
    public void updateGuestAccommodationInfor() {
        String phoneUpdate;
        String startDate;
        Reservation reservationUpdate;
        String iDToSearch;
        String dateToReservation;
        LocalDate dateNow = LocalDate.now();
        while (true) {
            while (true) {
                iDToSearch = Inputter.inputString("Enter CCCD number to update: ", "CCCD is invalid format", "^\\d{12}$");
                Guest updateGuest = guestList.searchById(iDToSearch);
                if (updateGuest != null) {
                    break;
                } else {
                    System.out.println("No guest found with requested ID!");
                }
            }
            for (Reservation reservation : reservationList) {
                if (reservation.getGuest().getNationalID().equals(iDToSearch)) {
                    reservation.showBasic();
                }
            }
            while (true) {
                String reserVationIDUpdate = Inputter.inputString("Enter ID of Rvation to update: ", "ID is invalid format");
                reservationUpdate = reservationList.searchById(reserVationIDUpdate);
                if (reservationUpdate != null) {
                    LocalDate startDateOfReservationUpdate = LocalDate.parse(reservationUpdate.getStartDate());
                    if (!startDateOfReservationUpdate.isAfter(dateNow)) {
                        System.out.println("The room booking for this guest cannot be updated (already started or past)!");
                        String choice = Inputter.inputString("Do you want to update information for another guest? [y/n] ",
                                "Please enter valid input.Cannot be empty!!", "^[YyNn]$");
                        if (choice.equalsIgnoreCase("n")) {
                            return;
                        }
                    } else {
                        break;
                    }
                } else {
                    System.out.println("No reservation found with that ID.");
                }
            }
            phoneUpdate = Inputter.inputPhoneNumberAcceptNull("Enter phone number: ", "Invalid phone number format. Phone number must start with 09, 02, or 07 and be 10 digits long.");
            if (phoneUpdate == null) {
                phoneUpdate = reservationUpdate.getGuest().getPhoneNumber();
            }
            while (true) {
                try {
                    dateToReservation = Inputter.inputString("Please enter the start date dd/mm/yyyy: ", " Please folow string format", "^(0[1-9]|[12][0-9]|3[01])/(0[1-9]|1[0-2])/([0-9]{4})$");
                    String[] date = dateToReservation.split("/");
                    String convertedDate = date[2] + "-" + date[1] + "-" + date[0];
                    LocalDate futureToOrganize = LocalDate.parse(convertedDate);//luu ngay to chuc tiec trong tuong lai 
                    if (!futureToOrganize.isAfter(dateNow)) {
                        System.out.println("Order date must be in the future!!!");
                    } else {
                        startDate = futureToOrganize.toString();
                        break;
                    }
                } catch (Exception E) {
                    System.out.println("Invalid format day!!");
                }
            }
            int rentalDays = Inputter.inputInt("Please enter the number of rental days: ", "Date cannot be empty.", 1, 30);
            ArrayList<Room> roomNull = isAvailableRoomForDateOrrder(startDate, rentalDays,reservationUpdate);
            Room foundRoom = null; 
            for (Room room : roomNull) {
                room.showInfor();
            }
            while (true) {
                String roomIdTmp = Inputter.inputString("Enter roomID to update: ", "Not null", "^R\\d{3}$");
                for (Room room : roomNull) {
                    if (room.getId().equalsIgnoreCase(roomIdTmp)) {  //nhớ còn ql check trống ko
                        foundRoom = room;
                        break;
                    }
                }
                if (foundRoom != null) {
                    break;
                } else {
                    System.out.println("RoomID not found. Please enter different room!!.");
                }
            }
            double totalPrice = foundRoom.getDailyRate() * rentalDays;
            String nameOfCotenant = Inputter.inputStringToAcceptNull("Please enter the name of co-tenant (if any, if not enter null): ");
            String confirm = Inputter.inputString("Do you really want to update this guest's room booking? [Y/N] ",
                    "Please enter the correct format.", "^[YyNn]$");
            if (confirm.equalsIgnoreCase("y")) {
                reservationUpdate.getGuest().setPhoneNumber(phoneUpdate);
                reservationUpdate.setRoom(foundRoom);
                reservationUpdate.setStartDate(startDate);
                reservationUpdate.setRentalDay(rentalDays);
                reservationUpdate.setTotalPrice(totalPrice);
                reservationUpdate.setNameOfCoTenant(nameOfCotenant);
                System.out.println("Updating successfullly!!");
                reservationUpdate.showInforAfterRegisterRoom(reservationUpdate);
            }
            String choice = Inputter.inputString("Do you want to update information for another guest? [y/n] ",
                    "Please enter valid input.Cannot be empty!!", "^[YyNn]$");
            if (choice.equalsIgnoreCase("n")) {
                break;
            }
        }
    }

    public void searchGuestByNationalID() {
        while (true) {
            String iDToSearch = Inputter.inputString("Enter CCCD number to search: ",
                    "CCCD is invalid format", "^\\d{12}$");
            if (guestList.searchById(iDToSearch) != null) {
                reservationList.display(iDToSearch);
            } else {
                System.out.println("No guest found with the requested ID " + "'" + iDToSearch + "'");
            }
            String choice = Inputter.inputString("Do you want to continue? [y/n ]",
                    "Please enter valid input.Cannot be empty", "^[YyNn]$");
            if (choice.equalsIgnoreCase("n")) {
                break;
            }
        }
       
    }

    public void deleteGuestReservationBeforeArrival() {
        String iDToSearch, idReservationToDelete;
        Reservation reservationToDelete = null;
        while (true) {
            while (true) {
                iDToSearch = Inputter.inputString("Enter CCCD number to delete reservation: ",
                        "CCCD is invalid format", "^\\d{12}$");
                Guest deleteGuest = guestList.searchById(iDToSearch);
                if (deleteGuest != null) {
                    break;
                }
                System.out.println("Booking details for ID " + iDToSearch + " could not be found.");
                String tryAgain = Inputter.inputString("Do you want to try another CCCD? [Y/N]: ",
                        "Please enter the correct format.", "^[YyNn]$");
                if (tryAgain.equalsIgnoreCase("n")) {
                    return;
                }
            }
            ArrayList<Reservation> reservationFromIDSeartch = new ArrayList<>();
            for (Reservation reservation : reservationList) {
                if (reservation.getGuest().getNationalID().equals(iDToSearch)) {
                    reservationFromIDSeartch.add(reservation);
                }
            }

            if (reservationFromIDSeartch.isEmpty()) {
                System.out.println("This guest has no reservations.");
                return;
            }

            if (reservationFromIDSeartch.size() > 1) {
                for (Reservation reservation : reservationFromIDSeartch) {
                    reservation.showBasic();
                }

                while (true) {
                    idReservationToDelete = Inputter.inputString("Enter the order ID to cancel:  ",
                            "This field cannot be empty.");
                    reservationToDelete = reservationList.searchById(idReservationToDelete);
                    if (reservationToDelete != null
                            && reservationToDelete.getGuest().getNationalID().equals(iDToSearch)) {
                        break;
                    }
                    System.out.println("No order found with this ID ");
                    String tryAgain = Inputter.inputString("Do you want to try another CCCD? [Y/N]: ",
                            "Please enter the correct format.", "^[YyNn]$");
                    if (tryAgain.equalsIgnoreCase("n")) {
                        return;
                    }
                }
            } else {
                reservationToDelete = reservationFromIDSeartch.get(0);
            }
            LocalDate now = LocalDate.now();
            LocalDate startDate = LocalDate.parse(reservationToDelete.getStartDate());
            if (!startDate.isAfter(now)) {
                System.out.println("The room booking for this guest cannot be canceled (already started or past)!");
                break;
            } else {
                reservationToDelete.showInforReservation();
                String confirm = Inputter.inputString("Do you really want to cancel this guest's room booking? [Y/N] ",
                        "Please enter the correct format.", "^[YyNn]$");
                if (confirm.equalsIgnoreCase("y")) {
                    reservationList.remove(reservationToDelete);
                    System.out.println("Cancel Successfully");
                }
            }
            String choice = Inputter.inputString("Do you want to continue? [y/n ]", "Please enter valid input.Cannot be empty", "^[YyNn]$");
            if (choice.equalsIgnoreCase("n")) {
                break;
            }
        }
    }

    //7
    public void displayRoomNull() {
        ArrayList<Room> roomWasReservation = reservationList.isNotAvailableRoomForNow();
        ArrayList<Room> roomAvailable = new ArrayList<>();
        for (Room room : roomList) {
            if (!roomWasReservation.contains(room)) {
                roomAvailable.add(room); 
            }
        }
        if (roomAvailable.isEmpty()) {
            System.out.println("All rooms are currently rented out-no availability at the moment!");
        } else {
            System.out.println("List of available rooms:");
            System.out.println("===========================================================================================================");
            System.out.println(String.format("| %-8s | %-19s  | %-10s | %-8s | %-8s | %-20s\n",
                    "RoomID", "RoomName", "Type", "Rate", "Capacity", "Furniture"));
            System.out.println("===========================================================================================================");
            for (Room room : roomAvailable) {
                room.showInfor();
            }
        }
    }

    public void reportIncomeByMonth() {
        while (true) {
            boolean flag = false;
            String monthToReport = Inputter.inputString("Enter the period you want to view revenue for (e.g., month/year): ",
                    "Invalid format. Please try again!", "^(0[1-9]|1[0-2])\\/(19|20)\\d{2}$"); 
            String date[] = monthToReport.split("/");
            for (Reservation reservation : reservationList) {
                String startDateSearch[] = reservation.getStartDate().split("-"); 
                if (startDateSearch[1].equals(date[0]) && startDateSearch[0].equals(date[1])) {
                    reservation.showInforReportByMonthYear(monthToReport);
                    flag = true;
                }
            }
            if (flag != true) {
                System.out.println("Not has revenue");
            }
            String choice = Inputter.inputString("Do you want to continue? [y/n ]", "Please enter valid input.Cannot be empty", "^[YyNn]$");
            if (choice.equalsIgnoreCase("n")) {
                break;
            }
    }
}

    public void reportIncomeByRoomType() {
        String roomTyPeToShowRevenue;
        LocalDate dateNow = LocalDate.now();
        while (true) {
            boolean check = false;
            while (true) {
                roomTyPeToShowRevenue = Inputter.inputString("Enter the room type to display revenue for: ", "Room type cannot be empty");
                if (roomList.serachByTypeRoom(roomTyPeToShowRevenue)) {
                    break;
                } else {
                    System.out.println("Invalid room type!");
                }
            }
            for (Reservation rev : reservationList) {
                if (rev.getRoom().getType().equalsIgnoreCase(roomTyPeToShowRevenue)) {
                    LocalDate dateInReservation = LocalDate.parse(rev.getStartDate());
                    if(!dateInReservation.isAfter(dateNow)){
                         rev.showInforReportByRoomType();
                    }
                    check = true;
                }
            }
            if (check == false) {
                System.out.println("There is no revenue for room type  " + roomTyPeToShowRevenue);
            }
            String choice = Inputter.inputString("Do you want to continue? [y/n ]", "Please enter valid input.Cannot be empty", "^[YyNn]$");
            if (choice.equalsIgnoreCase("n")) {
                break;
            }
        }
    }
    public void saveInformationGuest() {
        reservationList.saveToFile();
        guestList.saveToFile();
        System.out.println("Guest information has been successfully saved to 'guestInfo.dat'!");
    }
}
