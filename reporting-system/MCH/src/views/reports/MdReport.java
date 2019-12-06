package views.reports;

import views.reports.report_parts.*;

public class MdReport extends ReportBuilder {
    public MdReport() {
        header = new MdHeader();
        statistics = new MdStatistics();
        targets = new MdTargets();
        needs = new MdNeeds();
        graph = new MdGraph();
        related = new MdRelated();
    }
}
