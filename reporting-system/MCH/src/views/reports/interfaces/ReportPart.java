package views.reports.interfaces;

import models.interfaces.Report;

public interface ReportPart {
    String generate(Report data);
}
