package rules;

import models.VehicleObservation;
import models.Fine;

public class SeatbeltRule implements Rule {
    @Override
    public Fine evaluate(VehicleObservation obs) {
        if (!obs.hasSeatbelt) {
            return new Fine(100, "Seatbelt not fastned"); 
        }
        return null;
    }
}