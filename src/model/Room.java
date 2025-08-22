
package model;

import java.io.Serializable;

public class Room implements Serializable{
    private String id;
    private String name;
    private String type;
    private double dailyRate;
    private String capacity;
    private String furniture;
    private static final long serialVersionUID =-326880541011717368L;
    public Room() {
    }

    public Room(String id, String name, String type, double dailyRate, String capacity, String furniture) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.dailyRate = dailyRate;
        this.capacity = capacity;
        this.furniture = furniture;
    }

    public Room(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public double getDailyRate() {
        return dailyRate;
    }

    public void setDailyRate(double dailyRate) {
        this.dailyRate= dailyRate;
    }

    public String getCapacity() {
        return capacity;
    }

    public void setCapacity(String capacity) {
        this.capacity = capacity;
    }

    public String getFurniture() {
        return furniture;
    }

    public void setFurniture(String furniture) {
        this.furniture = furniture;
    }

    @Override
    public String toString() {
        return "Room{" + "id=" + id + ", name=" + name + ", type=" + type + ", rate=" + dailyRate+ ", capacity=" + capacity + ", furniture=" + furniture + '}';
    }
    public void showInfor(){
        String str = String.format("| %-8s | %-19s  | %-10s | %-8s | %8s | %-20s\n",
                     this.getId(), this.getName(), this.getType(), this.getDailyRate(), this.getCapacity(), this.getFurniture());
        System.out.println(str);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Room room = (Room) obj;
        return id.equalsIgnoreCase(room.id); 
    }

    @Override
    public int hashCode() {
        return id.toLowerCase().hashCode();
    }
}
