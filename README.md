# Papua

On the very beginning make sure, that you have `.env` file in main directory of project.
You can see content of it [here](https://gitlab.com/solvro/papua/-/wikis/Running-docker-instance-of-LimeSurvey)

Start application with:

```bash
docker-compose up
```

After a while you have to see log,

```terminal
mysql_1       | 2020-03-23T22:33:31.874984Z 0 [Note] mysqld: ready for connections.
mysql_1       | Version: '5.7.29'  socket: '/var/run/mysqld/mysqld.sock'  port: 3306  MySQL Community Server (GPL)
```

It means, that limesurvey and database is completely configured.
Then you can import `CensusUnitData` with:

```bash
echo "<root password to database>" | ./CensusUnitImport.sh
```

You can check in value of root password from `.env` file
