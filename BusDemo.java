package BookMyBus;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.Scanner;
public class BusDemo {
    public static void main(String[] args) throws ParseException {
        ArrayList<Bus> buses=new ArrayList<>();
        ArrayList<Booking> bookings=new ArrayList<>();
        buses.add(new Bus(1,true,45));
        buses.add(new Bus(2,false,45));
        buses.add(new Bus(3,true,30));
        for(Bus b :buses){
            b.displayBusInfo();
        }
        Scanner sc=new Scanner(System.in);
        int userOption=1;
        while(userOption==1){
        System.out.println("enter 1 to book 2 to exit");
        userOption=sc.nextInt();
            if(userOption==1){
                Booking booking=new Booking(sc);
                if(booking.isAvailable(buses,bookings)){
                    bookings.add(booking);
                    System.out.println("Seat confirmed");
                }else{
                    System.out.println("Sorry bus not availbale");
                }
            }
        }

    }
}
