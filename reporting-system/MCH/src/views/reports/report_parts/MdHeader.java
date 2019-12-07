package views.reports.report_parts;

import models.interfaces.Header;
import models.interfaces.Report;
import views.reports.interfaces.ReportPart;

import java.util.ArrayList;

public class MdHeader implements ReportPart {

    @Override
    public String generate(Report data) {
        return getMarkdown(data.getHeader());
    }

    public String generate(Header data) {
        return getMarkdown(data);
    }

    private String getMarkdown(Header data) {
        String title = data.getTitle();
        String region = data.getRegion().getName();
        String province = data.getProvince().getName();
        String district = data.getDistrict().getName();
        String llg = data.getLLG().getName();
        String ward = data.getWard().getName();
        String censusUnit = data.getCensusUnit().getName();
        String year = data.getYear().toString();
        String month = data.getMonth().toString();


        return "<link rel=\"stylesheet\" type=\"text/css\" href=\"resources\\styles.css\">\n" +
                "<div class=\"block header\">\n" +
                "<div class=\"inline-blocks\">\n" +
                "<img src=\"./resources/NationalEmblem.png\">\n" +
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
