
package view;

import controler.Cabinet;

import util.Menu;

public class Program {
     public static void main(String[] args) {
        Menu menu = new Menu();
        Cabinet cabinet = new Cabinet();
        cabinet.importDataFromAllFile();
        while (true) {
            int choice = menu.showMenu();
            switch (choice) {
                case 1: {
                    cabinet.readFileRoomAndInformation();
                    break;
                }
                case 2: {
                    cabinet.displayRoomAvailable();
                    break;
                }
                case 3: {
                    cabinet.enterNewInformationGuest();
                    break;
                    }
                case 4: {
                    cabinet.updateGuestAccommodationInfor();
                    break;
                }
                case 5: {
                    cabinet.searchGuestByNationalID();
                    break;
                }
                case 6: {
                    cabinet.deleteGuestReservationBeforeArrival();
                    break;
                }
                case 7: {
                    cabinet.displayRoomNull();
                    break;
                }
                case 8: {
                    cabinet.reportIncomeByMonth();
                    break;
                }
                case 9: {
                    cabinet.reportIncomeByRoomType();
                    break;
                }
                case 10: {
                    cabinet.saveInformationGuest();
                    break;
                }
                case 0: {  
                    System.out.println("Pye Pye");
                    return;
                }

            }
        }
    }

}
