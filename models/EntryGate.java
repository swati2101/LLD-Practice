package models;

import java.time.LocalDateTime;

import enums.GateType;
import service.ParkingLot;

public class EntryGate extends Gate {
    public EntryGate(String id) {
        super(id);
    }
    @Override
    public GateType getType() {
        return GateType.EntryGate;  
    }
    public Ticket parkVehicle(Vehicle vehicle,LocalDateTime entryTime) {
        // Logic to create a ticket for the parked vehicle
        return ParkingLot.getInstance().parkVehicle(vehicle, entryTime);
    }
        
    
}
