package database;

import models.ReportDataT1;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class LimeSurveyDatasource {
    private static final String SCHEMA_LIMESURVEY = "limesurvey";

    private static final String TABLE_ANSWERS = SCHEMA_LIMESURVEY + "." + "lime_survey_841669";
    private static final String TABLE_PREDEFINED_ASWERS = SCHEMA_LIMESURVEY + "." + "lime_answers";
    private static final String TABLE_MONTHS = SCHEMA_LIMESURVEY + "." + "lime_labels";

    public static final String COLUMN_CODE = "code";
    public static final String COLUMN_TITLE = "title";

    public static final String COLUMN_ID = "id";
    public static final String COLUMN_TOKEN = "token";
    public static final String COLUMN_SUBMITDATE = "submitdate";
    public static final String COLUMN_LASTPAGE = "lastpage";
    public static final String COLUMN_STARTLANGUAGE = "startlanguage";
    public static final String COLUMN_SEED = "seed";
    public static final String COLUMN_IDD000 = "841669X81X1288";
    public static final String COLUMN_IDD001 = "841669X81X1036";
    public static final String COLUMN_IDD002 = "841669X81X1287";
    public static final String COLUMN_IDD003 = "841669X81X1037";
    public static final String COLUMN_IDD004 = "841669X81X1038";
    public static final String COLUMN_HHH001 = "841669X80X1039";
    public static final String COLUMN_HHH002 = "841669X80X1040";
    public static final String COLUMN_HHH003 = "841669X80X1041";
    public static final String COLUMN_HHH004 = "841669X80X1042";
    public static final String COLUMN_HHH005 = "841669X80X1043";
    public static final String COLUMN_HHH006 = "841669X80X1044";
    public static final String COLUMN_HHH007 = "841669X80X1045";
    public static final String COLUMN_HHH008 = "841669X80X1046";
    public static final String COLUMN_HHH009 = "841669X80X1047";
    public static final String COLUMN_HHH010 = "841669X80X1048";
    public static final String COLUMN_HHH011 = "841669X80X1049";
    public static final String COLUMN_HHH012 = "841669X80X1050";
    public static final String COLUMN_HHH013 = "841669X80X1051";
    public static final String COLUMN_HHH014 = "841669X80X1052";
    public static final String COLUMN_HHH015 = "841669X80X1058";
    public static final String COLUMN_HHH016 = "841669X80X1059";
    public static final String COLUMN_HHH017 = "841669X80X1060";
    public static final String COLUMN_HHH018 = "841669X80X1061";
    public static final String COLUMN_HHH019 = "841669X80X1062";
    public static final String COLUMN_HHH020 = "841669X80X1063";
    public static final String COLUMN_HHH021 = "841669X80X1064";
    public static final String COLUMN_HHH022 = "841669X80X1065";
    public static final String COLUMN_HHH023 = "841669X80X1066";
    public static final String COLUMN_HHH024 = "841669X80X1067";
    public static final String COLUMN_HHH025 = "841669X80X1068";
    public static final String COLUMN_HHH026 = "841669X80X1069";
    public static final String COLUMN_HHH027 = "841669X80X1070";
    public static final String COLUMN_HHH028 = "841669X80X1071";
    public static final String COLUMN_HHH029 = "841669X80X1072";
    public static final String COLUMN_HHH030 = "841669X80X1073";
    public static final String COLUMN_HHH031 = "841669X80X1074";
    public static final String COLUMN_HHH032 = "841669X80X1075";
    public static final String COLUMN_EVA001 = "841669X82X1053";
    public static final String COLUMN_EVA002 = "841669X82X1054";
    public static final String COLUMN_EVA003 = "841669X82X1055";
    public static final String COLUMN_EVA004 = "841669X82X1056";
    public static final String COLUMN_EVA005 = "841669X82X1057";
    public static final String COLUMN_ENC006 = "841669X83X1076";
    public static final String COLUMN_ENC007 = "841669X83X1077";
    public static final String COLUMN_ENC008 = "841669X83X1078";
    public static final String COLUMN_ENC009 = "841669X83X1079";
    public static final String COLUMN_ENC010 = "841669X83X1080";
    public static final String COLUMN_ENC011 = "841669X83X1081";
    public static final String COLUMN_ENC012 = "841669X83X1082";
    public static final String COLUMN_ENC013 = "841669X83X1083";
    public static final String COLUMN_ENC014 = "841669X83X1084";
    public static final String COLUMN_ENC015 = "841669X83X1085";
    public static final String COLUMN_ECC016 = "841669X84X1086";
    public static final String COLUMN_ECC017 = "841669X84X1087";
    public static final String COLUMN_ECC018 = "841669X84X1088";
    public static final String COLUMN_ECC019 = "841669X84X1089";
    public static final String COLUMN_ECC020 = "841669X84X1090";
    public static final String COLUMN_ECC021 = "841669X84X1091";
    public static final String COLUMN_ECC022 = "841669X84X1092";
    public static final String COLUMN_ECC023 = "841669X84X1093";
    public static final String COLUMN_ECC024 = "841669X84X1094";
    public static final String COLUMN_ECC025 = "841669X84X1095";
    public static final String COLUMN_ECC026 = "841669X84X1096";
    public static final String COLUMN_ECC027 = "841669X84X1097";
    public static final String COLUMN_ECC028 = "841669X84X1098";
    public static final String COLUMN_ECC029 = "841669X84X1099";
    public static final String COLUMN_ECC030 = "841669X84X1100";
    public static final String COLUMN_ECC031 = "841669X84X1101";
    public static final String COLUMN_ECC032 = "841669X84X1102";
    public static final String COLUMN_ECC033 = "841669X84X1103";
    public static final String COLUMN_ECC034 = "841669X84X1104";
    public static final String COLUMN_ECC035 = "841669X84X1105";
    public static final String COLUMN_ECC036 = "841669X84X1106";
    public static final String COLUMN_ECC037 = "841669X84X1107";
    public static final String COLUMN_ECC038 = "841669X84X1108";
    public static final String COLUMN_ECC039 = "841669X84X1109";
    public static final String COLUMN_ECC040 = "841669X84X1110";
    public static final String COLUMN_ECC041 = "841669X84X1111";
    public static final String COLUMN_ECC042 = "841669X84X1112";
    public static final String COLUMN_ECC043 = "841669X84X1113";
    public static final String COLUMN_ECC044 = "841669X84X1114";
    public static final String COLUMN_ECC045 = "841669X84X1115";
    public static final String COLUMN_ECC046 = "841669X84X1116";
    public static final String COLUMN_ECP047 = "841669X85X1117";
    public static final String COLUMN_ECP048 = "841669X85X1118";
    public static final String COLUMN_ECP049 = "841669X85X1119";
    public static final String COLUMN_ENU050 = "841669X86X1120";
    public static final String COLUMN_ENU051 = "841669X86X1121";
    public static final String COLUMN_ENU052 = "841669X86X1122";
    public static final String COLUMN_ENU053 = "841669X86X1123";
    public static final String COLUMN_ENU054 = "841669X86X1124";
    public static final String COLUMN_ENU055 = "841669X86X1125";
    public static final String COLUMN_ENU056 = "841669X86X1126";
    public static final String COLUMN_ENU057 = "841669X86X1127";
    public static final String COLUMN_ENU058 = "841669X86X1128";
    public static final String COLUMN_ENU059 = "841669X86X1129";
    public static final String COLUMN_ENU060 = "841669X86X1130";
    public static final String COLUMN_EIB061 = "841669X87X1131";
    public static final String COLUMN_EIB062 = "841669X87X1132";
    public static final String COLUMN_EIB063 = "841669X87X1133";
    public static final String COLUMN_EIB064 = "841669X87X1134";
    public static final String COLUMN_EIB065 = "841669X87X1135";
    public static final String COLUMN_EIB066 = "841669X87X1136";
    public static final String COLUMN_EIB067 = "841669X87X1137";
    public static final String COLUMN_EIB068 = "841669X87X1138";
    public static final String COLUMN_EIB069 = "841669X87X1139";
    public static final String COLUMN_EIB070 = "841669X87X1140";
    public static final String COLUMN_EIB071 = "841669X87X1141";
    public static final String COLUMN_EIB072 = "841669X87X1142";
    public static final String COLUMN_EIB073 = "841669X87X1143";
    public static final String COLUMN_EIB074 = "841669X87X1144";
    public static final String COLUMN_EIB075 = "841669X87X1145";
    public static final String COLUMN_EIB076 = "841669X87X1146";
    public static final String COLUMN_EIB077 = "841669X87X1147";
    public static final String COLUMN_EIB078 = "841669X87X1148";
    public static final String COLUMN_EIB079 = "841669X87X1149";
    public static final String COLUMN_EIB080 = "841669X87X1150";
    public static final String COLUMN_EIB081 = "841669X87X1151";
    public static final String COLUMN_EIB082 = "841669X87X1152";
    public static final String COLUMN_EIB083 = "841669X87X1153";
    public static final String COLUMN_EIB084 = "841669X87X1154";
    public static final String COLUMN_EIB085 = "841669X87X1155";
    public static final String COLUMN_EIA086 = "841669X88X1156";
    public static final String COLUMN_EIA087 = "841669X88X1157";
    public static final String COLUMN_EIA088 = "841669X88X1158";
    public static final String COLUMN_EIA089 = "841669X88X1159";
    public static final String COLUMN_EIA090 = "841669X88X1160";
    public static final String COLUMN_EIA091 = "841669X88X1161";
    public static final String COLUMN_EIA092 = "841669X88X1162";
    public static final String COLUMN_EIA093 = "841669X88X1163";
    public static final String COLUMN_EIA094 = "841669X88X1164";
    public static final String COLUMN_EIA095 = "841669X88X1165";
    public static final String COLUMN_EIA096 = "841669X88X1166";
    public static final String COLUMN_EIA097 = "841669X88X1167";
    public static final String COLUMN_EIA098 = "841669X88X1168";
    public static final String COLUMN_EIA099 = "841669X88X1169";
    public static final String COLUMN_EIA100 = "841669X88X1170";
    public static final String COLUMN_EIA101 = "841669X88X1171";
    public static final String COLUMN_EIA102 = "841669X88X1172";
    public static final String COLUMN_EIA103 = "841669X88X1173";
    public static final String COLUMN_EIA104 = "841669X88X1174";
    public static final String COLUMN_EIA105 = "841669X88X1175";
    public static final String COLUMN_EIA106 = "841669X88X1176";
    public static final String COLUMN_EIA107 = "841669X88X1177";
    public static final String COLUMN_EIA108 = "841669X88X1178";
    public static final String COLUMN_EOH109 = "841669X89X1179";
    public static final String COLUMN_EOH110 = "841669X89X1180";
    public static final String COLUMN_EOH111 = "841669X89X1181";
    public static final String COLUMN_EOH112 = "841669X89X1182";
    public static final String COLUMN_ENR113 = "841669X90X1183";
    public static final String COLUMN_ENR114 = "841669X90X1184";
    public static final String COLUMN_ENR115 = "841669X90X1185";
    public static final String COLUMN_ENR116 = "841669X90X1186";
    public static final String COLUMN_ECH117 = "841669X91X1187";
    public static final String COLUMN_ECH118 = "841669X91X1188";
    public static final String COLUMN_EAD119 = "841669X92X1189";
    public static final String COLUMN_EAD120 = "841669X92X1190";
    public static final String COLUMN_EAD121 = "841669X92X1191";
    public static final String COLUMN_EAD122 = "841669X92X1192";
    public static final String COLUMN_EAD123 = "841669X92X1193";
    public static final String COLUMN_EAD124 = "841669X92X1194";
    public static final String COLUMN_EAD125 = "841669X92X1195";
    public static final String COLUMN_EAD126 = "841669X92X1196";
    public static final String COLUMN_EAD127 = "841669X92X1197";
    public static final String COLUMN_EAD128 = "841669X92X1198";
    public static final String COLUMN_EAD129 = "841669X92X1199";
    public static final String COLUMN_EAD130 = "841669X92X1200";
    public static final String COLUMN_EAD131 = "841669X92X1201";
    public static final String COLUMN_EAD132 = "841669X92X1202";
    public static final String COLUMN_EAD133 = "841669X92X1203";
    public static final String COLUMN_EAD134 = "841669X92X1204";
    public static final String COLUMN_EAD135 = "841669X92X1205";
    public static final String COLUMN_EAD136 = "841669X92X1206";
    public static final String COLUMN_EAD137 = "841669X92X1207";
    public static final String COLUMN_EAD138 = "841669X92X1208";
    public static final String COLUMN_EAD139 = "841669X92X1209";
    public static final String COLUMN_EAD140 = "841669X92X1210";
    public static final String COLUMN_EAD141 = "841669X92X1211";
    public static final String COLUMN_EAD142 = "841669X92X1212";
    public static final String COLUMN_EAD143 = "841669X92X1213";
    public static final String COLUMN_EAD144 = "841669X92X1214";
    public static final String COLUMN_EAD145 = "841669X92X1215";
    public static final String COLUMN_EAD146 = "841669X92X1216";
    public static final String COLUMN_EAD147 = "841669X92X1217";
    public static final String COLUMN_EAD148 = "841669X92X1218";
    public static final String COLUMN_EAD149 = "841669X92X1219";
    public static final String COLUMN_EAD150 = "841669X92X1220";
    public static final String COLUMN_EAD151 = "841669X92X1221";
    public static final String COLUMN_EAD152 = "841669X92X1222";
    public static final String COLUMN_EAD153 = "841669X92X1223";
    public static final String COLUMN_EAD154 = "841669X92X1224";
    public static final String COLUMN_EAD155 = "841669X92X1225";
    public static final String COLUMN_EAD156 = "841669X92X1226";
    public static final String COLUMN_EFP157 = "841669X93X1227";
    public static final String COLUMN_EFP158 = "841669X93X1228";
    public static final String COLUMN_EFP159 = "841669X93X1229";
    public static final String COLUMN_EFP160 = "841669X93X1230";
    public static final String COLUMN_EFP161 = "841669X93X1231";
    public static final String COLUMN_EFP162 = "841669X93X1232";
    public static final String COLUMN_EAH163 = "841669X94X1233";
    public static final String COLUMN_EAH164 = "841669X94X1234";
    public static final String COLUMN_EAH165 = "841669X94X1235";
    public static final String COLUMN_EAH166 = "841669X94X1236";
    public static final String COLUMN_EAH167 = "841669X94X1237";
    public static final String COLUMN_EAH168 = "841669X94X1238";
    public static final String COLUMN_EAH169 = "841669X94X1239";
    public static final String COLUMN_EAH170 = "841669X94X1240";
    public static final String COLUMN_EAH171 = "841669X94X1241";
    public static final String COLUMN_EAH172 = "841669X94X1242";
    public static final String COLUMN_EAH173 = "841669X94X1243";
    public static final String COLUMN_EAH174 = "841669X94X1244";
    public static final String COLUMN_EAH175 = "841669X94X1245";
    public static final String COLUMN_EAH176 = "841669X94X1246";
    public static final String COLUMN_ETO177 = "841669X95X1247";
    public static final String COLUMN_ETO178 = "841669X95X1248";
    public static final String COLUMN_ETO179 = "841669X95X1249";
    public static final String COLUMN_ETO180 = "841669X95X1250";
    public static final String COLUMN_ETO181 = "841669X95X1251";
    public static final String COLUMN_ETO182 = "841669X95X1252";
    public static final String COLUMN_ETO183 = "841669X95X1253";
    public static final String COLUMN_ETO184 = "841669X95X1254";
    public static final String COLUMN_ETO185 = "841669X95X1255";
    public static final String COLUMN_ETO186 = "841669X95X1256";
    public static final String COLUMN_ETO187 = "841669X95X1257";
    public static final String COLUMN_ETO188 = "841669X95X1258";
    public static final String COLUMN_ETO189 = "841669X95X1259";
    public static final String COLUMN_ETO190 = "841669X95X1260";
    public static final String COLUMN_EDA191 = "841669X96X1261";
    public static final String COLUMN_EDA192 = "841669X96X1262";
    public static final String COLUMN_EDA193 = "841669X96X1263";
    public static final String COLUMN_EDA194 = "841669X96X1264";
    public static final String COLUMN_EDA195 = "841669X96X1265";
    public static final String COLUMN_EDA196 = "841669X96X1266";
    public static final String COLUMN_EDA197 = "841669X96X1267";
    public static final String COLUMN_EDA198 = "841669X96X1268";
    public static final String COLUMN_EDA199 = "841669X96X1269";
    public static final String COLUMN_EEE200 = "841669X97X1270";
    public static final String COLUMN_EEE201 = "841669X97X1271";
    public static final String COLUMN_EEE202 = "841669X97X1272";
    public static final String COLUMN_EEE203 = "841669X97X1273";
    public static final String COLUMN_EEE204 = "841669X97X1274";
    public static final String COLUMN_EEE205 = "841669X97X1275";
    public static final String COLUMN_EEE206 = "841669X97X1276";
    public static final String COLUMN_EEE207 = "841669X97X1277";
    public static final String COLUMN_EEE208 = "841669X97X1278";
    public static final String COLUMN_EEE209 = "841669X97X1279";
    public static final String COLUMN_EEE210 = "841669X97X1280";
    public static final String COLUMN_EEE211 = "841669X97X1281";
    public static final String COLUMN_EEI212 = "841669X98X1282";
    public static final String COLUMN_EEI213 = "841669X98X1283";
    public static final String COLUMN_EEI214 = "841669X98X1284";
    public static final String COLUMN_EEI215 = "841669X98X1285";
    public static final String COLUMN_EEI216 = "841669X98X1286";


    public static String getGeocodeFilter(String provCode, String disCode, String llgCode, String wardCode, String censusCode) {
        return buildCode(provCode, 2) + "." + buildCode(disCode, 2) + "." + buildCode(llgCode, 2) +
                "." + buildCode(wardCode, 2) + "." + buildCode(censusCode, 3);
    }

    private static String buildCode(String code, int length) {
        StringBuilder codeBuilder = new StringBuilder(code);
        while (codeBuilder.length() < length) {
            codeBuilder.insert(0, "0");
        }
        return codeBuilder.toString();
    }

    /*public class Answers<T> {
        public List<T> getAnswers(String geoCodeFilter, String clusterFilter, String target) throws SQLException{
            //TODO: generate answers
            try (Statement statement = Datasource.connection.createStatement();
                 ResultSet results = statement.executeQuery("SELECT " + target + " FROM " + TABLE_ANSWERS +
                         " WHERE " + COLUMN_WARD + " LIKE " + wardCode  + " AND " + COLUMN_LLG + " LIKE " +
                         llgCode + " AND " + COLUMN_DISTRICT + " LIKE " + disCode + " AND " + COLUMN_PROVINCE + " LIKE " + provCode)) {
                return list;
            } catch (SQLException exception) {
                throw exception;
            }

            return null;
        }
    }*/

    //TODO: Add the quering only households that agreed on assesment?
    public static ArrayList<ReportDataT1> getRDImmMeaslesRubela(Year year, Month month, String geoCodeFilter,
                                                                String clusterFilter) throws SQLException{
        try (Statement statement = Datasource.connection.createStatement();
             ResultSet results = statement.executeQuery("SELECT COUNT(" + COLUMN_IDD000 + "), SUM(" + COLUMN_ETO177 +
                     "), SUM(" + COLUMN_ECC031 + "), SUM(" + COLUMN_ECC032 + "), SUM(" + COLUMN_ECC033 + "), SUM(" + COLUMN_ECC034 +
                     "), SUM(" + COLUMN_ECC037 + "), SUM(" + COLUMN_ECC038 + "), " + COLUMN_IDD001 + " FROM " +
                     TABLE_ANSWERS + " WHERE " + COLUMN_IDD000 + " LIKE " + year.getCode() +
                     " AND " + COLUMN_IDD002 + " LIKE \"" + geoCodeFilter + "\" AND " + COLUMN_IDD003 + " LIKE \"" +
                     clusterFilter + "\" GROUP BY " + COLUMN_IDD001)) {
            ArrayList<ReportDataT1> reports = new ArrayList<>();
            while (results.next()) {
                ReportDataT1 report = new ReportDataT1();
                //TODO: How to get area?
                report.setArea(0);
                report.setHouseholds(results.getInt(1));
                report.setPopulation(results.getInt(2));
                report.setMonth(Month.getMonth(results.getString(9)));
                report.getTargetPopulation().add(results.getInt(3));
                report.getTargetPopulation().add(results.getInt(5));
                report.getTargetPopulation().add(results.getInt(7));
                report.getAssessmentList().add(results.getInt(4));
                report.getAssessmentList().add(results.getInt(6));
                report.getAssessmentList().add(results.getInt(8));
                reports.add(report);
            }
            return reports;
        } catch (SQLException exception) {
            throw exception;
        }
    }

    public static ArrayList<ReportDataT1> getRDImmBirthBCG(Year year, Month month) throws SQLException {
        try (Statement statement = Datasource.connection.createStatement();
             ResultSet results = statement.executeQuery("SELECT 1")) {
            ArrayList<ReportDataT1> reports = new ArrayList<>();

            return reports;
        } catch (SQLException exception) {
            throw exception;
        }
    }

    public static ArrayList<ReportDataT1> getRDImmPCV13(Year year, Month month) throws SQLException {
        try (Statement statement = Datasource.connection.createStatement();
             ResultSet results = statement.executeQuery("SELECT 2")) {
            ArrayList<ReportDataT1> reports = new ArrayList<>();

            return reports;
        } catch (SQLException exception) {
            throw exception;
        }
    }
    public static ArrayList<ReportDataT1> getRDImmPolio(Year year, Month month) throws SQLException {
        try (Statement statement = Datasource.connection.createStatement();
             ResultSet results = statement.executeQuery("SELECT 3")) {
            ArrayList<ReportDataT1> reports = new ArrayList<>();

            return reports;
        } catch (SQLException exception) {
            throw exception;
        }
    }




    public enum Month {
        JANUARY {
            @Override
            public String getCode() {
                return "01";
            }

            @Override
            public String getLabel() {
                return "January";
            }

        },
        FEBRUARY {
            @Override
            public String getCode() {
                return "02";
            }

            @Override
            public String getLabel() {
                return "February";
            }
        },
        MARCH {
            @Override
            public String getCode() {
                return "03";
            }

            @Override
            public String getLabel() {
                return "March";
            }
        },
        APRIL {
            @Override
            public String getCode() {
                return "04";
            }

            @Override
            public String getLabel() {
                return "April";
            }
        },
        MAY {
            @Override
            public String getCode() {
                return "05";
            }

            @Override
            public String getLabel() {
                return "May";
            }
        },
        JUNE {
            @Override
            public String getCode() {
                return "06";
            }

            @Override
            public String getLabel() {
                return "June";
            }
        },
        JULY {
            @Override
            public String getCode() {
                return "07";
            }

            @Override
            public String getLabel() {
                return "July";
            }
        },
        AUGUST {
            @Override
            public String getCode() {
                return "08";
            }

            @Override
            public String getLabel() {
                return "August";
            }
        },
        SEPTEMBER {
            @Override
            public String getCode() {
                return "09";
            }

            @Override
            public String getLabel() {
                return "September";
            }
        },
        OCTOBER {
            @Override
            public String getCode() {
                return "10";
            }

            @Override
            public String getLabel() {
                return "October";
            }
        },
        NOVEMBER {
            @Override
            public String getCode() {
                return "11";
            }

            @Override
            public String getLabel() {
                return "November";
            }
        },
        DECEMBER {
            @Override
            public String getCode() {
                return "12";
            }

            @Override
            public String getLabel() {
                return "December";
            }
        };

        public String getCode() {
            return "";
        }

        public String getLabel() {
            return "";
        }

        public  static String getMonth(String code) {
            for (Month month: Month.values()) {
                if (month.getCode().equals(code)) {
                    return month.getLabel();
                }
            }
            return "";
        }
    }

    public enum Year {
        _2018("2018", "1"),
        _2019("2019", "2"),
        _2020("2020", "3");

        private String label;
        private String code;

        Year(String label, String code){
            this.label = label;
            this.code = code;
        }
        public String  getLabel() {
            return label;
        }

        public String getCode() {
            return code;
        }

        public static String getYear(String code) {
            for (Year year: Year.values()) {
                if (year.getCode().equals(code)) {
                    return year.getLabel();
                }
            }
            return "";
        }
    }
}
