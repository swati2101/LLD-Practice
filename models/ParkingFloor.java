package models;

import java.util.HashMap;
import java.util.Map;

import enums.VehicleType;

public class ParkingFloor {
    private final String id;
    private final Map<String,ParkingSpot> parkingSpots=new HashMap<>();

    public ParkingFloor(String id) {
        this.id = id;
    }
    public void addSpot(ParkingSpot spot){
        parkingSpots.put(spot.getId(), spot);
    }
    public String getId() {
        return id;
    }

    public Map<String, ParkingSpot> getParkingSpots() {
        return parkingSpots;
    }

    public ParkingSpot findAvailableSpot(VehicleType vehicle){
        for(ParkingSpot spot:parkingSpots.values()){
            if(spot.getAllowedType()==vehicle && spot.tryOccupy()){
                return spot;
            }
        }
        return null;
    }
    
}
