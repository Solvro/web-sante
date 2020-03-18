# Papua

Run app with

```
docker-compose up
```

At first time you have to configure app.

1. Go to `http://localhost`
1. Click Next until you reach the *Database configuration* screen
1. Then enter the following in the field:
   - **Database type:** MySQL
   - **Database location:** mysql
   - **Database user:** root
   - **Database password:**
   - **Database name:** limesurvey
   - **Table prefix:** lime_
1. Then click `Create database`, then `Populate database` and after that `Next`
1. Next step is to log in:
   - Go to `http://localhost/limesurvey/admin` or click `Administration` button
   - Optionally you can walk through short tutorial.
1. Lastly you have to import survey:
   - Click `Create Survey` block
   - Choose `import` tab and find file, that is in
    `lime-survey-data/survey_841669_structure_and_data.lsa` 

Thats all!