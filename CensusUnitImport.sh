#!/bin/bash

read databasePassword
docker exec -i -w "/var/lib/mysql-files" papua_mysql_1 /bin/bash -c \
 "mysql -u root --password=$databasePassword limesurvey < Structure.sql"
