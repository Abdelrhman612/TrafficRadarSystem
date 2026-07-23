import models.VehicleObservation;
import models.Violation;
import rules.*;
import reports.ReportService;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Radar radar = new Radar();
        radar.addRule(new PrivateCarSpeedRule());
        radar.addRule(new TruckSpeedRule());
        radar.addRule(new SeatbeltRule());

        List<VehicleObservation> cars = new ArrayList<>();
        cars.add(new VehicleObservation("ABC1234", "Car", 101, true));  
        cars.add(new VehicleObservation("XYZ9876", "Truck", 90, false));
        cars.add(new VehicleObservation("MEOW555", "Car", 75, false));
       

        ReportService reportService = new ReportService();

        for (VehicleObservation car : cars) {
            List<Violation> violations = radar.inspect(car);
            reportService.generateReport(car.plate, violations);
        }
    }
}