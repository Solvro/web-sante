package models.interfaces;

import models.objects.report_elements.*;

import java.sql.SQLException;
import java.util.ArrayList;

public interface Statistics {
    GeneralStatistics getGeneralStatistics() throws SQLException;
    ArrayList<Target> getTargetPopulation();
}
