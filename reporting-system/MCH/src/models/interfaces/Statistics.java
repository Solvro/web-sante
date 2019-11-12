package models.interfaces;

import models.objects.report_elements.*;
import java.util.ArrayList;

public interface Statistics {
    GeneralStatistics getGeneralStatistics();
    ArrayList<Target> getTargetPopulation();
}
