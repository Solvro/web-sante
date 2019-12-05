package views.reports;

import views.reports.interfaces.ReportPart;

public abstract class ReportBuilder {
    protected ReportPart header;
    protected ReportPart statistics;

    public String generate(String data) {
        StringBuilder mdReport = new StringBuilder();

        mdReport.append(header.generate(data));
        mdReport.append(statistics.generate(data));

        return mdReport.toString();
    }
}
