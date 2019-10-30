package models.report_structure;

import models.report_elements.GeneralStatistics;
import models.report_elements.TargetPopulation;

public interface Statistics {
    GeneralStatistics getGeneralStatistics();
    TargetPopulation getTargetPopulation();
}
