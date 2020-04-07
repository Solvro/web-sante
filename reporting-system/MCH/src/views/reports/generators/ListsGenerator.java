package views.reports.generators;

import models.objects.report_elements.SummaryList;
import views.reports.FileSupport;
import views.reports.report_parts.MdHeader;

import java.io.IOException;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;

public class ListsGenerator {
    public void generateLists(ArrayList<SummaryList> lists, String path) throws IOException {

        MdHeader header = new MdHeader();
        FileSupport fileSupport = new FileSupport();

        for (SummaryList list : lists) {
            String fileName = Paths.get(
                    path,
                    String.format("list_%d.md", lists.indexOf(list))
            ).toString();

            String out = header.generate(list.getParentReportHeader(), list.getTitle()) +
                    "<div class=\"block related\">\n\n" +
                    generateMarkdownTable(list) +
                    "\n</div>\n";

            fileSupport.printToFile(out, fileName);
        }
    }

    private String generateMarkdownTable(SummaryList list) {
        StringBuilder markdownCode = new StringBuilder();
        int headerIndex = 0;

        StringBuilder headerRow = new StringBuilder();
        StringBuilder tableDividerRow = new StringBuilder();
        for (String columnName : list.getData()[headerIndex]) {
            headerRow.append(String.format("| %s ", columnName));
            tableDividerRow.append("|----");
        }
        headerRow.append("|\n");
        tableDividerRow.append("|\n");

        markdownCode.append(headerRow.toString());
        markdownCode.append(tableDividerRow.toString());

        for (String[] listRow : list.getData()) {
            if (Arrays.asList(list.getData()).indexOf(listRow) == headerIndex) {
                continue;
            }
            for (String listColumn : listRow) {
                markdownCode.append(String.format("| %s ", listColumn));
            }
            markdownCode.append("|\n");
        }

        return markdownCode.toString();
    }
}
