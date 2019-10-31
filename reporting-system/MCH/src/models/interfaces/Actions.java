package models.interfaces;

import java.util.ArrayList;
import models.objects.report_elements.*;

public interface Actions {
    String getTitle();
    String getComment();
    String getTarget();
    ArrayList<Action> getActions();
}
