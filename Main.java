import java.util.*;
class Main{            
    static Scanner scan=new Scanner(System.in);
    public static void main(String[]args)throws Exception{
        boolean run=true;
        while(run){
            System.out.println("1.View Details \n2.Room Booking \n3.Update Details \n4.Delete Details \n5.exit");
            System.out.print("Enter your choice: ");
            int choice=scan.nextInt();
            RoomBooking roomBooking = new RoomBooking();
            switch (choice) {
                case 1:
                    roomBooking.viewAllRooms();
                    break;
                 case 2:
                    roomBooking.availableRoom();
                    break;
                 case 3:
                    
                    break;
                 case 4:
                    
                    break;
                 case 5:
                    run=false;
                    break;
            
                default:
                    break;
                }
        }
        scan.close();

    }
}