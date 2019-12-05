package views.reports;

import views.reports.report_parts.MdHeader;
import views.reports.report_parts.MdStatistics;

public class MdReport extends ReportBuilder {
    public MdReport() {
        header = new MdHeader();
        statistics = new MdStatistics();
    }
}
