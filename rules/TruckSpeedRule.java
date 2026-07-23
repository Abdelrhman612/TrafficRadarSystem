package rules;

import models.VehicleObservation;
import models.Fine;

public class TruckSpeedRule implements Rule {
    @Override
    public Fine evaluate(VehicleObservation obs) {
        if ("Truck".equalsIgnoreCase(obs.type) && obs.speed > 80) {
            return new Fine(200, "Truck Speed Limit Exceeded (" + obs.speed + " km/h)");
        }
        return null;
    }
}