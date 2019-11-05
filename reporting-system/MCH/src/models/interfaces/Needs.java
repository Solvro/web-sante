package models.interfaces;

import models.objects.report_elements.Need;

import java.sql.SQLException;
import java.util.ArrayList;

public interface Needs {
    String getTitle();
    String getGeneralTarget();
    ArrayList<Need> getNeeds() throws SQLException;
}
