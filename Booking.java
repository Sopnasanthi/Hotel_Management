import java.io.*;
import java.time.LocalDate;
public class Booking {
     private String bookingId;
     private String roomId;
     private String guestName;
     private LocalDate checkIn;
     private LocalDate chechOut;
     private int totalAmount;
     private String status;

    Booking(String bookingId,String roomId,String guestName,LocalDate checkIn,LocalDate chechOut,int totalAmount,String status){
        this.bookingId=bookingId;
        this.roomId=roomId;
        this.guestName=guestName;
        this.checkIn=checkIn;
        this.chechOut=chechOut;
        this.totalAmount=totalAmount;
        this.status=status;
    }

    public String getBookingId() {
        return bookingId;
    }

    public void setBookingId(String bookingId) {
        this.bookingId = bookingId;
    }

    public String getRoomId() {
        return roomId;
    }

    public void setRoomId(String roomId) {
        this.roomId = roomId;
    }

    public String getGuestName() {
        return guestName;
    }

    public void setGuestName(String guestName) {
        this.guestName = guestName;
    }

    public LocalDate getCheckIn() {
        return checkIn;
    }

    public void setCheckIn(LocalDate checkId) {
        this.checkIn = checkId;
    }

    public LocalDate getChechOut() {
        return chechOut;
    }

    public void setChechOut(LocalDate chechOut) {
        this.chechOut = chechOut;
    }


    public int getTotalAmount() {
        return totalAmount;
    }


    public void setTotalAmount(int totalAmount) {
        this.totalAmount = totalAmount;
    }


    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "BookingId: "+bookingId+" | "+"RoomID: "+roomId+" | "+"GuestName: "+guestName+" | "
        +"CheckIn: "+checkIn+" | "+"CheckOut: "+chechOut+" | "+"TotalAmount: "+totalAmount+" | "+"Status: "+status;
    }
}
