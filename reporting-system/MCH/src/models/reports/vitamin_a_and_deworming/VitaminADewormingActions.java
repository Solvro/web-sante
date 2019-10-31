package models.reports.vitamin_a_and_deworming;

import static database.SurveyDatasource.*;

import models.interfaces.Actions;
import models.objects.report_elements.Action;
import models.reports.*;

import java.util.ArrayList;


public class VitaminADewormingActions implements Actions {
    BaseReport report;

    public VitaminADewormingActions(BaseReport report) {
        this.report = report;
    }

    //ToDo: implement

    @Override
    public String getTitle() {
        return null;
    }

    @Override
    public String getComment() {
        return null;
    }

    @Override
    public String getTarget() {
        return null;
    }

    @Override
    public ArrayList<Action> getActions() {
        return null;
    }
}
