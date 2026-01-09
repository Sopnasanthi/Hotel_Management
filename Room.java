public class Room {
     private int floor;
     private int capacity;
     private int pricePerNight;
     private String status;
     private String type;
     private String roomId;
    Room(String roomId,String type,int floor,int capacity, int pricePerNight,String status){
        this.roomId=roomId;
        this.type=type;
        this.floor=floor;
        this.capacity=capacity;
        this.pricePerNight=pricePerNight;
        this.status=status;
    }

    public int getFloor() {
        return floor;
    }

    public void setFloor(int floor) {
        this.floor = floor;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public int getPricePerNight() {
        return pricePerNight;
    }

    public void setPricePerNight(int pricePerNight) {
        this.pricePerNight = pricePerNight;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getRoomId() {
        return roomId;
    }

    public void setRoomId(String roomId) {
        this.roomId = roomId;
    }

    @Override
    public String toString() {
        return "RoomId: "+roomId+" | "+"Type: "+type+" | "+"Floor: "+floor+
        " | "+"Capacity: "+capacity+" | "+"PricePerNight: "+pricePerNight+" | "+"Status: "+status;
    }
}
