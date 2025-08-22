
package controler;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.StringTokenizer;
import model.Room;



public class RoomList  extends ArrayList<Room> implements  Workable<Room>{
    private final String csvFile = "Active_Room_List.txt";
    
    public boolean serachByTypeRoom(String roomType){
        for (Room room : this) {
            if(room.getType().equals(roomType)){
                return true;
            }
        }
        return false;
    }
    @Override
    public void display() {  
        System.out.println("==========================================================================================================="); 
        System.out.println(String.format("| %-8s | %-19s  | %-10s | %-8s | %-8s | %-20s\n",
                     "RoomID", "RoomName", "Type", "Rate", "Capacity", "Furniture"));
        System.out.println("===========================================================================================================");
        for (Room room : this) {
            room.showInfor();
        }
        System.out.println("===========================================================================================================");
    }
   
    
    @Override
    public boolean readFromFile() { 
        return readFromFile(true);
    }

    public boolean readFromFile(boolean showResult) {
        int valid = 0;
        int invalid = 0;
        File file = new File(csvFile);
        FileReader f = null;
        BufferedReader bf = null;
        if (!file.exists()) {
            System.out.println("File " + csvFile + " does not exist.");
            return false;
        }

        try {
            f = new FileReader(file);
            bf = new BufferedReader(f);
            String line = "";
            this.clear();
            while (bf.ready()) {
                try {
                    line = bf.readLine();
                    if (line == null) {
                        break;
                    }
                    StringTokenizer st = new StringTokenizer(line, ";");
                    if (st.countTokens() < 6) {
                        invalid++;
                        //System.out.println("Nội dung không đủ");
                        throw new Exception();
                        //continue; // bỏ qua dòng này
                    }
                    String id = st.nextToken().trim();
                    if (this.searchById(id) != null) {
                        invalid++;
                        //System.out.println("ID phòng đã tồn tại");
                        throw new Exception();
                    }
                    String name = st.nextToken().trim();
                    String type = st.nextToken().trim();
                    double rate = Double.parseDouble(st.nextToken());
                    String capacity = st.nextToken().trim();
                    String furniture = st.nextToken().trim();
                    if (rate < 0 || Integer.parseInt(capacity) < 0) {
                        invalid++;
                        throw new Exception();
                    }
                    this.add(new Room(id, name, type, rate, capacity, furniture));
                    valid++;

                } catch (Exception lineError) {
                }
            }
            if(showResult){
                displayImportResult(valid, invalid);
            }
        } catch (IOException e) {
            System.out.println("Could not read data from file.Because file" + e.getMessage() + ".Please check again.");
        } finally {
            try {
                if (f != null) {
                    f.close();
                }
                if (bf != null) {
                    bf.close();//đóng file lại  
                }
            } catch (IOException e) {
                System.out.println(e.getMessage());
                System.out.println("Could not read data from file. Please check again.");
            }
        }
        return true;
    }

    public void displayImportResult(int valid, int invalid) {
        System.out.println("-------- Import Result --------");
        System.out.println(valid + " rooms loaded successfully");
        System.out.println(invalid + " rooms failed to load");
        System.out.println("Total rooms in system: " + this.size());
    }
    @Override
    public boolean saveToFile() {
       return true;
    }

    @Override
    public Room searchById(String id) {
        for (Room room : this) {
            if(room.getId().equals(id)){
                return room;
            }
        }
        return null;
    }

    @Override
    public boolean create(Room x) {
        return true;
    }

    @Override
    public boolean update(Room x) {  
    return true;
    }
    
    
}
