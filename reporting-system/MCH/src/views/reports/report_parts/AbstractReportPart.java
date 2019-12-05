package views.reports.report_parts;

import views.reports.interfaces.ReportPart;

import java.util.ArrayList;
import java.util.Arrays;

public abstract class AbstractReportPart implements ReportPart {
    protected ArrayList<String> getHeaderParts(String data, String firstRow, String lastRow) {
        ArrayList<String> lines = new ArrayList<>(
                Arrays.asList(data.split("\n"))
        );

        ArrayList<String> header = new ArrayList<>();
        int first = lines.indexOf(firstRow);
        int last = lines.indexOf(lastRow);

        for (int i = first; i < last; ++i) {
            header.add(lines.get(i));
        }

        return header;
    }

    protected String getName(ArrayList<String> data, int index) {
        return data.get(index).split(": ")[0];
    }

    protected String getValue(ArrayList<String> data, int index, String regex) {
        return data.get(index).split(regex)[1];
    }

}
