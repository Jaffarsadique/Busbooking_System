package BookMyBus;
import java.text.ParseException;
import java.util.Scanner;
import java.util.*;
import java.text.SimpleDateFormat;
public class Booking {
    private String Passenger;
    private int busNo;
    private Date date;
    Booking(Scanner sc) throws ParseException {

        System.out.println("enter the name of the passenger:");
        Passenger=sc.next();
        System.out.println("enter the name of the bus Number");
        busNo=sc.nextInt();
        System.out.println("enter the Date dd-mm-yyyy");
        String dateInput=sc.next();
        SimpleDateFormat df=new SimpleDateFormat("dd-MM-yyyy");
        date=df.parse(dateInput);
    }
    boolean isAvailable(ArrayList<Bus> buses,ArrayList<Booking> bookings){
        int capcity=0;
        for(Bus bus:buses){
            if(bus.getBusNo()==busNo){
                capcity=bus.getCapcity();
            }
        }
        int booked=0;
        for (Booking b:bookings){
            if(b.busNo==busNo && b.date.equals(date)){
                booked++;
            }
        }
        return  booked<capcity?true:false;
    }
}
