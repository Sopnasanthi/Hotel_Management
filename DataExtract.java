import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class DataExtract {
    Scanner scan=new Scanner(System.in);

    public List<Room> RoomData() throws IOException {
        List<Room>roomList=new ArrayList<>();
        BufferedReader br=new BufferedReader(new FileReader("./Rooms_db.txt"));
        String line;
        br.readLine();
        while ((line=br.readLine())!=null){
            String[] rooms = line.split(",");
            String roomId = rooms[0];
            String type = rooms[1];
            int floor = Integer.parseInt(rooms[2]);
            int capacity = Integer.parseInt(rooms[3]);
            int pricePerNight = Integer.parseInt(rooms[4]);
            String status = rooms[5];
            Room room = new Room(roomId,type,floor,capacity,pricePerNight,status);
            roomList.add(room);
           
        }
        br.close();
        return roomList;
    }

    public ArrayList<Booking> BookingData() throws IOException{
         ArrayList<Booking>bookingList=new ArrayList<>();

        BufferedReader br = new BufferedReader(new FileReader("./Booking_db.txt"));
        String line;
        br.readLine();
        while ((line=br.readLine())!=null){

            String[] bookings = line.split(",");
            String bookingId = bookings[0];
            String roomId = bookings[1];
            String guestName = bookings[2];
            LocalDate checkIn = LocalDate.parse(bookings[3]);
            LocalDate checkOut = LocalDate.parse(bookings[4]);
            int totalAmount = Integer.parseInt(bookings[5]);
            String status = bookings[6];
            Booking booking = new Booking(bookingId, roomId, guestName, checkIn, checkOut, totalAmount, status);
            bookingList.add(booking);
        }
        br.close();
        return bookingList;
    }
    
}
