package rules;

import models.VehicleObservation;
import models.Fine;

public interface Rule {
    Fine evaluate(VehicleObservation obs);
}