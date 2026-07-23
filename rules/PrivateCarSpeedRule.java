package rules;

import models.VehicleObservation;
import models.Fine;

public class PrivateCarSpeedRule implements Rule {
    @Override
    public Fine evaluate(VehicleObservation obs) {
        if ("Car".equalsIgnoreCase(obs.type) && obs.speed > 100) {
           return new Fine(300, "speed of " + (int)obs.speed + " exceeded max allowed 80");
        }
        return null;
    }
}