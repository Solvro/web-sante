package views.reports.report_parts;

import views.reports.interfaces.ReportPart;

import java.util.ArrayList;
import java.util.Arrays;

public class MdHeader extends AbstractReportPart {

    @Override
    public String generate(String data) {
        ArrayList<String> headerParts = getHeaderParts(data, "HEADER:", "TARGETS:");

        return getMarkdown(headerParts);
    }

    private String getMarkdown(ArrayList<String> data) {
        String title = getValue(data, 1, "title: ");
        String region = getValue(data, 2, "region: ");
        String province = getValue(data, 3, "province: ");
        String district = getValue(data, 4, "district: ");
        String llg = getValue(data, 5, "llg: ");
        String ward = getValue(data, 6, "ward: ");
        String censusUnit = getValue(data, 7, "censusUnit: ");
        String year = getValue(data, 8, "year: ");
        String month = getValue(data, 9, "month: ");


        return "<div class=\"block header\">\n" +
                "<div class=\"inline-blocks\">\n" +
                "<img src=\"NationalEmbem.png\">\n" +
                "<div class=\"title\">\n\n" +
                "### NATIONAL DEPARTMENT OF HEALTH <br> HEALTH ACCOUNTABILITY PROGRAMME\n\n" +
                "**Report on:** " + title + "\n\n" +
                "**Reporting period:** *Year: " + year + ",   Month: " + month + "*\n\n" +
                "</div>\n" +
                "</div>\n" +
                "<div class=\"destination\">\n\n" +
                "| Region: | Province: | District: | LLG: | Ward: | Census unit: |\n" +
                "|:-------:|:---------:|:---------:|:----:|:-----:|:------------:|\n" +
                "| " + region + " | " + province + " | " + district +
                " | " + llg + " | " + ward + " | " + censusUnit + " |\n\n" +
                "</div>\n" +
                "</div>\n\n";
    }
}
