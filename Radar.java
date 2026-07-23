import models.VehicleObservation;
import models.Violation;
import models.Fine;
import rules.Rule;

import java.util.ArrayList;
import java.util.List;

public class Radar {
    private List<Rule> rules = new ArrayList<>();

    public void addRule(Rule rule) {
        rules.add(rule);
    }

    public List<Violation> inspect(VehicleObservation obs) {
        List<Violation> violations = new ArrayList<>();
        for (Rule rule : rules) {
            Fine fine = rule.evaluate(obs);
            if (fine != null) {
                violations.add(new Violation(obs.plate, fine));
            }
        }
        return violations;
    }
}