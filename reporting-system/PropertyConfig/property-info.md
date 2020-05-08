# Properties

To connect with the database you have to configure these variables:

- **db.host** - host of database,
- **db.port** - port of database,
- **db.name** - name to database user want to log in
- **db.surveyName** - name of survey that is working
- **db.configFilename** - filename of generated config file
- **db.questionsColumnName** - table with questions in lime survey.

You have to set connection properties that begins with 'dbc.' (Not in connection string, but properties of connection.)

- **dbc.user** - user name to connect with database
- **dbc.password** - password of user in database

Important other variables:

- **dbc.loginTimeout** - timeout after which login in will be rejected
- **dbc.connectTimeout** - timeout after which connection in will be rejected
- **reconnectionSleepTime** - pause between reconnects,
- **maxReconnects** - maximal amount of reconnects,

## Example config.properties file

```properties
db.host=localhost
db.port=3306
db.name=limesurvey
db.surveyName=survey_841669
db.configFilename=dbConfig
db.questionsColumnName=questions

dbc.user=user
dbc.password=password
dbc.loginTimeout=1000
dbc.connectTimeout=1000
dbc.socketTimeout=1000
reconnectionSleepTime=5000
maxReconnects=5
```
