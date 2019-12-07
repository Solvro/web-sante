package views.reports.generators;

import models.objects.report_elements.SummaryList;
import views.reports.FileSupport;
import views.reports.report_parts.MdHeader;

import java.util.ArrayList;

public class ListsGenerator {
    public void generateLists(ArrayList<SummaryList> lists, String path) {

        MdHeader header = new MdHeader();
        FileSupport fileSupport = new FileSupport();

        for (SummaryList list : lists) {
            if (list.getData().length <= 1) {
                continue;
            }

            String fileName = path + fileSupport.getFileName(list.getTitle()) + ".md";

            String out = header.generate(list.getParentReportHeader()) +
                    "<div class=\"block related-table\">\n\n" +
                    generateMarkdownTable(list) +
                    "\n</div>\n";

            fileSupport.printToFile(out, fileName);
        }
    }

    private String generateMarkdownTable(SummaryList list) {
        int rowWidth = list.getData()[0].length;
        StringBuilder out = new StringBuilder();


        for(int i = 0; i < rowWidth; ++i) {
            out.append("| ")
                    .append(list.getData()[0][i])
                    .append(" ");
        }
        out.append("|\n")
                .append("|----".repeat(rowWidth))
                .append("|\n");


        String[][] listArray = list.getData();
        for (int i = 1; i < listArray.length; ++i) {
            for (int j = 0; j < listArray[i].length; ++j) {
                out.append("| ")
                        .append(listArray[i][j])
                        .append(" ");
            }
            out.append("|\n");
        }

        return out.toString();
    }
}
