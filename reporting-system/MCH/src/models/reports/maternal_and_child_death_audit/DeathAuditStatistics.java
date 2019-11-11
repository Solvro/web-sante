package models.reports.maternal_and_child_death_audit;

import models.objects.report_elements.Target;
import models.reports.BaseReport;
import models.reports.BaseStatistics;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class DeathAuditStatistics extends BaseStatistics {
    ArrayList<Target> targetPopulation;

    public DeathAuditStatistics(BaseReport report) throws SQLException {
        super(report);
        this.targetPopulation = generateTargetPopulation();
    }

    @Override
    public ArrayList<Target> getTargetPopulation() {
        return targetPopulation;
    }

    private ArrayList<String> fetchTargetPopulation() throws SQLException{
        String geoCodeFilter = getGeoCodeFilter(report.getHeader().getProvince(),
                report.getHeader().getDistrict(), report.getHeader().getLLG(),
                report.getHeader().getWard(), report.getHeader().getCensusUnit());

        String query = "SELECT SUM(" + COLUMN_EAD149 + "), SUM(" + COLUMN_ENC006 + "), SUM(" + COLUMN_ENR115 +
                ") FROM " + TABLE_ANSWERS +
                " WHERE " + COLUMN_IDD000 + " LIKE \"" + report.getHeader().getYear().getCode() +
                "\" AND " + COLUMN_IDD001 + " LIKE \"" + report.getHeader().getMonth().getCode() +
                "\" AND " + COLUMN_IDD002 + " LIKE \"" + geoCodeFilter + "\"";

        System.out.println("DeathAudit.fetchTargetPopulation.geoCodeFilter: " + geoCodeFilter);
        System.out.println("Query: "+ query);

        try(Statement statement = connection.createStatement();
            ResultSet results = statement.executeQuery(query)) {
            ArrayList<String> data = new ArrayList<>();
            if (results.next()) {
                data.add(Integer.toString(results.getInt(1)));
                data.add(Integer.toString(results.getInt(2)));
                data.add(Integer.toString(results.getInt(3)));
            } else {
                //ToDo: How to treat this scenario?
                System.err.println("DeathAudit.fetchTargetPopulation: Wrong result set");
                throw new SQLException();
            }
            return data;

        } catch (SQLException exception) {
            exception.printStackTrace();
            throw exception;
        }
    }

    private ArrayList<Target> generateTargetPopulation() throws SQLException{
        ArrayList<String> data = fetchTargetPopulation();
        ArrayList<Target> targets = new ArrayList<>();
        targets.add(new Target("Women in reproductive age", data.get(0)));  //In original reproductice?
        targets.add(new Target("Newborn children", data.get(1)));
        targets.add(new Target("Children 0-14 years old", data.get(2)));
        return targets;
    }
}
