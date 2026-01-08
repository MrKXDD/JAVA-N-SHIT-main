package Object_Oriented_Thunking;

public class Student {
    String studentID = "";
    String name = "";
    Address address;
    public Student(String stuID, String nam, Address add) {
        studentID = stuID;
        name = nam;
        address = add;
    }

    public String getStudentInfo() {
        return "ID:" + studentID + " Name:" + name + " Address:" + address.getstreet() + " " + address.getcity() + " " + address.getzipcode();
    }
}
