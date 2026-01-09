import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class RoomBooking {

    DataExtract roomBook=new DataExtract();
    Scanner scan=new Scanner(System.in);

    public  void viewAllRooms()throws IOException{
        DataExtract roomData=new DataExtract();
        for(Room availRoom:roomData.RoomData()){
            System.out.println(availRoom);
        }
        
    }

    public  void availableRoom()throws IOException{     
        LocalDate curDate=LocalDate.now();
        System.out.print("Enter your Check in date: ");
        String checkIn = scan.next();
        LocalDate cIn=LocalDate.parse(checkIn);
        System.out.print("Enter your Check out date: ");
        String checkOut = scan.next();
        LocalDate cOut=LocalDate.parse(checkOut);
         System.out.print("Enter room capacity: ");
        int capacity=scan.nextInt();
        System.out.print("Enter Room type: ");
        String roomType=scan.next();
        boolean isavail=false;
        boolean isoverlap=false;
        if (curDate.isBefore(cIn)) {
            isoverlap=true;
         for(Room rooms:roomBook.RoomData()){
           if ( roomHistory(rooms.getRoomId(), cIn, cOut,capacity,roomType)) {
                System.out.println(rooms);
                isavail=true;
           }
        } 
       } 
       if(!isoverlap){
            System.out.println("Incorrect Date");
           
        }else{
            if (!isavail) {
            System.out.println("No available room.....");
             } else{
                System.out.println("1.book a Room \n2.back");
                int choice=scan.nextInt();
                switch (choice) {
                     case 1:
                        booking();
                        break;
                    case 2:
                        break;
           
                    default:
                        System.out.println("Enter valid choice...");
                        break;
                }
            }
        }


    }
    public boolean roomHistory(String roomId,LocalDate cIn,
        LocalDate cOut,int capacity,String roomType)throws IOException{
        for(Booking room:roomBook.BookingData()){
            if (room.getRoomId().equals(roomId)) {
                 if ((cIn.isAfter(room.getChechOut()) && cOut.isAfter(room.getChechOut())) ||
                (cIn.isBefore(room.getCheckIn()) && cOut.isBefore(room.getCheckIn()))) {
                   return capacitycheck(capacity,roomType,room.getRoomId());
                    
                 }
            }

        }
        return capacitycheck(capacity, roomType, roomId);       
    }
    public boolean capacitycheck(int capacity,String type,String roomId)throws IOException{
        for(Room r:roomBook.RoomData()){
            if (roomId.equals(r.getRoomId())) {
                if (capacity==r.getCapacity()&&type.equalsIgnoreCase (r.getType())) {
                    return true;

                }
            }
        }
        return false;

    }
    public void booking() throws IOException{
        List<Booking>bookList=roomBook.BookingData();
        String bookingId="BK00"+bookList.size()+1;
        System.out.print("ENTER YOUR NAME: ");
        String guestName=scan.next();
        int amount;
        System.out.println(bookList);
    }
}
