package Object_Oriented_Thunking;

public class Address {
    String street = "";
    String city = "";
    String zipcode = "";

    public Address(String str, String cit, String zip){
        street = str;
        city = cit;
        zipcode = zip;
    }

    public String getstreet(){
        return street;
    }

    public String getcity(){
        return city;
    }

    public String getzipcode(){
        return zipcode;
    }
}
