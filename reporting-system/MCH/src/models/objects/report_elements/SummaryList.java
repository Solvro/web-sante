package models.objects.report_elements;

import models.interfaces.Header;
import models.reports.BaseHeader;

import java.util.Arrays;

public class SummaryList {
    Header header;
    String title;
    String[][] data;
    String description;

    public SummaryList(Header header, String title, String[][] data, String description) {
        this.header = header;
        this.title = title;
        this.data = data;
        this.description = description;
    }

    public Header getParentReportHeader() {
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

    //ToDo: Remove before release
    @Override
    public String toString() {
        return "SummaryList:" +
                "\nheader: " + header +
                "\ntitle: " + title +
                "\ndata:\n" + getListedData() +
                "description: " + description;
    }

    //ToDo: Remove before release
    private String getListedData() {
        StringBuilder list = new StringBuilder();
        for (String[] record: data) {
            list.append(Arrays.toString(record)).append("\n");
        }
        return list.toString();
    }
}

