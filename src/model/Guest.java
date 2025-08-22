
package model;


import java.io.Serializable;


public class Guest implements Serializable{   
    private String nationalID;
    private String fullName;
    private String birthDate;
    private String gender;
    private String phoneNumber;
    private String roomID;

    public Guest(String nationalID, String fullName, String birthDate, String gender, String phoneNumber, String roomID) {
        this.nationalID = nationalID;
        this.fullName = fullName;
        this.birthDate = birthDate;
        this.gender = gender;
        this.phoneNumber = phoneNumber;
        this.roomID = roomID;
    }

    
    public Guest() {
    }

    public String getNationalID() {
        return nationalID;
    }

    public void setNationalID(String nationalID) {
        this.nationalID = nationalID;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(String birthDate) {
        this.birthDate = birthDate;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getRoomID() {
        return roomID;
    }

    public void setRoomID(String roomID) {
        this.roomID = roomID;
    }

    @Override
    public String toString() {
        return "Guest{" + "nationalID=" + nationalID + ", fullName=" + fullName + ", birthDate=" + birthDate + ", gender=" + gender + ", phoneNumber=" + phoneNumber + ", roomID=" + roomID + '}';
    }
    

   
    public  void showInfor(){

        System.out.println("Guest{" + "nationalID=" + nationalID + ", fullName=" + fullName + ", birthDate=" + birthDate + ", gender=" + gender + ", phoneNumber=" + phoneNumber + ", roomID=" + roomID + '}');
    }
   
}
