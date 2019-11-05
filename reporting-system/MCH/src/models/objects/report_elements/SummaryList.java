package models.objects.report_elements;

import models.reports.BaseHeader;

public class SummaryList {
    BaseHeader header;
    String title;
    String[][] data;
    String description;

    public SummaryList(BaseHeader header, String title, String[][] data, String description) {
        this.header = header;
        this.title = title;
        this.data = data;
        this.description = description;
    }

    public BaseHeader getParentReportHeader() {
        return header;
    }

    public String getTitle() {
        return title;
    }

    public String[][] getData() {
        return data;
    }

    public String getDescription() {
        return description;
    }
}
