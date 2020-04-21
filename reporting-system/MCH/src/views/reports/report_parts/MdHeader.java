package views.reports.report_parts;

import models.interfaces.Header;
import models.interfaces.Report;
import views.reports.interfaces.ReportPart;

public class MdHeader implements ReportPart {

    @Override
    public String generate(Report data) {
        return getMarkdown(data.getHeader(), "Report", data.getHeader().getTitle());
    }

    public String generate(Header data, String title) {
        return getMarkdown(data, "List", title);
    }

    private String getMarkdown(Header data, String headerType, String title) {
        String region = data.getRegion().getName();
        String province = data.getProvince().getName();
        String district = data.getDistrict().getName();
        String llg = data.getLLG().getName();
        String ward = data.getWard().getName();
        String censusUnit = data.getCensusUnit().getName();
        String year = data.getYear().toString();
        String month = data.getMonth().toString();

        return "<div class=\"block\">\n" +
                "<div class=\"emblem\">\n" +
                "<img src=\"./gui.resources/NationalEmblem.png\">\n" +
                "</div>\n" +
                "<div class=\"title\">\n" +
                "\n" +
                "### NATIONAL DEPARTMENT OF HEALTH <br> HEALTH ACCOUNTABILITY PROGRAMME\n" +
                "\n" +
                String.format("**%s on:** %s\n", headerType, title) +
                "\n" +
                String.format("**Reporting period:** *Year: %s,   Month: %s*\n", year, month) +
                "\n" +
                "</div>\n" +
                "</div>\n" +
                "<div class=\"block\">\n" +
                "<div class=\"destination\">\n" +
                "\n" +
                "| Region: | Province: | District: | LLG: | Ward: | Census unit: |\n" +
                "|:-------:|:---------:|:---------:|:----:|:-----:|:------------:|\n" +
                String.format("| %s | %s | %s | %s | %s | %s |\n", region, province, district, llg, ward, censusUnit) +
                "\n" +
                "</div>\n" +
                "</div>\n";
    }
}
