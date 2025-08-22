
package util;


/**
 *
 * @author TranHongGam
 */
public class Menu {
    public static int showMenu() {
        System.out.println("-------------Menu of ATZ Comple Resort ---------------");
        System.out.println("1. Import Room Data From Text File                   |");
        System.out.println("2. Display Avaiable Room List                        |");
        System.out.println("3. Enter Guest Information                           |");
        System.out.println("4. Update Guest Stay Information                     |");
        System.out.println("5. Search Guest by National ID                       |");
        System.out.println("6. Delete Guest Reservation Before Arrival           |");
        System.out.println("7. List Vacnat Rooms                                 |");
        System.out.println("8. Monthly Revenue Report                            |");
        System.out.println("9. Revenue Report by Room Type                       |");
        System.out.println("10.Save Guest Information                            |");
        System.out.println("0. Quit                                              |");// exit
        System.out.println("------------------------------------------------------");
        return Inputter.inputInt("Please choose an option: ","Valid option", 0, 10);
    }
   
}
