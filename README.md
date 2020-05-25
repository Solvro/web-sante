# Solvro Sante

Health system for Papua in New Guinea is a collection of tools that are part of *Mother and Child Health Accountability Programme*. This programme includes two parts:

- *Household Monitoring Tool* that collects data on the clusters, and the houses that belong to it with answers from questionnaire.
- *Family Immunization Card* that collects household identification data, dates of birth and vaccination, supplementation of the children living in the household, and prenatal care of pregnant women.

## System modules

Solvro Sante implements *Mother and Child Health Accountability Programme* using three modules. Thanks to this distinction in the architecture each part can be easily extended horizontally or even replaced.

### Data collecting system

System uses [LimeSurvey](https://www.limesurvey.org/) to collect data about households and keep it on a local instance of region.

### Data gathering system

Sources with data about survey are decentralised and divided into many instances according to hierarchy. This part of system transports the data to higher levels of administrative division.

### Reporting system

Reporting system downloads data from server and creates reports about collected data specified by user.

# Installation

## Requirements
 
- **[Docker](https://www.docker.com/)** for installation of LimeSurvey and MySQL database
- **[Java](https://www.java.com) v.11** for reporting system on local machine

## Usage

##### LimeSurvey setup:

1. Start by defining `.env` file in the `docker-compose.yml`'s directory. Link to [docummentation](https://gitlab.com/solvro/papua/-/wikis/Running-docker-instance-of-LimeSurvey)

2. Start application with:

```bash
docker-compose up
```

3. After initialization of database and limesurvey import data about Census Units. Use:

```bash
./CensusUnitImport.sh # System will wait for root password to database
# OR
echo "<root password to database>" | ./CensusUnitImport.sh
```

#### Setup Data Gathering System

Please read this [README.md](./papua-admin/README.md) for details.

#### Setup Reporting System

Please read this [README.md](./reporting-system/MCH/README.md) for more details.

# Contributors

- **Paweł Narolski** - project leader
- **Mateusz Walczak** - technical leader
- **Marcel Krakowiak** - developer
- **Miłosz Korman** - developer
- **Kuba Maciążek** - developer
- **Damian Kokot** - developer
- **Martin Kansik** - developer
