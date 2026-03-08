package models;
import java.time.LocalDateTime;

import enums.GateType;
import enums.PaymentMode;
import service.ParkingLot;

public class ExitGate  extends Gate{
    public ExitGate(String id) {
        super(id);
    }
    public GateType getType() {
        return GateType.ExitGate;
    }
    public void unparkVehicle(String ticketId,LocalDateTime exitTime,PaymentMode paymentMode) {
        // Unpark the vehicle and calculate the parking fee based on the ticket ID and exit time
        ParkingLot.getInstance().unparkVehicle(ticketId, exitTime, paymentMode);
    }
    
}
