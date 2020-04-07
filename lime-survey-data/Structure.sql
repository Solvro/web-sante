create schema if not exists census_unit_data;

create table if not exists census_unit_data.Census_Units
(
    Province    text null,
    District    text null,
    LLG         text null,
    Ward        text null,
    Census_Unit text null,
    Name        text null,
    Household   int  null,
    Males       int  null,
    Females     int  null,
    U18         int  null,
    `18A`       int  null,
    Person      int  null,
    K20_p_Head  int  null
);

create table if not exists census_unit_data.Districts
(
    Province text null,
    District text null,
    Name     text null
);

create table if not exists census_unit_data.LLGs
(
    Province text null,
    District text null,
    LLG      text null,
    Name     text null
);

create table if not exists census_unit_data.Provinces
(
    Province text null,
    Name     text null
);

create table if not exists census_unit_data.Regions
(
    Region   text null,
    Province text null
);

create table if not exists census_unit_data.Wards
(
    Province text null,
    District text null,
    LLG      text null,
    Ward     text null,
    Name     text null
);


load data infile '/var/lib/mysql-files/census_unit_data_Census_Units.csv' into table census_unit_data.Census_Units fields terminated by ',' enclosed by '"' lines terminated by '\n';
load data infile '/var/lib/mysql-files/census_unit_data_Districts.csv' into table census_unit_data.Districts fields terminated by ',' enclosed by '"' lines terminated by '\n';
load data infile '/var/lib/mysql-files/census_unit_data_LLGs.csv' into table census_unit_data.LLGs fields terminated by ',' enclosed by '"' lines terminated by '\n';
load data infile '/var/lib/mysql-files/census_unit_data_Provinces.csv' into table census_unit_data.Provinces fields terminated by ',' enclosed by '"' lines terminated by '\n';
load data infile '/var/lib/mysql-files/census_unit_data_Regions.csv' into table census_unit_data.Regions fields terminated by ',' enclosed by '"' lines terminated by '\n';
load data infile '/var/lib/mysql-files/census_unit_data_Wards.csv' into table census_unit_data.Wards fields terminated by ',' enclosed by '"' lines terminated by '\n';

