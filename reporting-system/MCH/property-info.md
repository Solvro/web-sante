# Configuration

Add following file into `config.properties` in `pom.xml` directory:

```
user=user #database user
password=password #database password

# Database properties
autoReconnect=false
connectTimeout=10000
socketTimeout=10000
loginTimeout=10000
enableQueryTimeouts=true
initialTimeout=2
maxReconnects=5
useSSL=false

# Database connection properties
db.host=localhost                # Host of database
db.port=3306                     # Port of database
db.name=limesurvey               # Database name
db.surveyName=survey_841669      # Name of survey
db.questionsColumnName=questions # Column name of questions

#Pdf Generator
pdfGen.location=${root-directory}/../PdfConverter/dist
pdfGen.commandToRun=./pdfconventer-linux

QUERY_EXEC_TIMEOUT=2000
QUERY_ERR_LIMIT=5
DEFAULT_TIMEOUT=100
MAX_RECONNECTS=5
QUERY_TIMEOUT=10000

SCHEMA_LIMESURVEY=limesurvey
TABLE_PREDEFINED_ANSWERS=${SCHEMA_LIMESURVEY}.answers
TABLE_MONTHS=${SCHEMA_LIMESURVEY}.labels
COLUMN_CODE=code
COLUMN_TITLE=title

#######################################
## Census unit configurations
#######################################
SCHEMA_CENSUS_UNIT_DATA=census_unit_data
#Table names preceded by schema name with its location
TABLE_REGIONS=census_unit_data.Regions
TABLE_PROVINCE=census_unit_data.Provinces
TABLE_DISTRICT=census_unit_data.Districts
TABLE_LLG=census_unit_data.LLGs
TABLE_WARD=census_unit_data.Wards
TABLE_CENSUS_UNIT=census_unit_data.Census_Units

COLUMN_REGION=Region

COLUMN_PROVINCE=Province
COLUMN_DISTRICT=District
COLUMN_LLG=LLG
COLUMN_WARD=Ward
COLUMN_CENSUS_UNIT=Census_Unit
COLUMN_NAME=Name
COLUMN_HOUSEHOLDS=Household
COLUMN_MALE=Males
COLUMN_FEMALE=Females
COLUMN_U18=U18
COLUMN_18A=18A
COLUMN_PERSON=Person
COLUMN_K20_p_HEAD=K20_p_Head

```
