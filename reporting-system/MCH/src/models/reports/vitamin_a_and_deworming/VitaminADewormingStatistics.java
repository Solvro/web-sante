package models.reports.vitamin_a_and_deworming;

import database.SurveyDatasource;
import models.objects.report_elements.GeneralStatistics;
import models.objects.report_elements.Target;
import models.reports.BaseReport;
import models.interfaces.Statistics;
import models.reports.BaseStatistics;

import java.sql.SQLException;
import java.util.ArrayList;

public class VitaminADewormingStatistics extends BaseStatistics {
    public VitaminADewormingStatistics(BaseReport report) throws SQLException {
        super(report);
    }

    //ToDo: implement
    @Override
    public ArrayList<Target> getTargetPopulation() {
        return null;
    }
}
