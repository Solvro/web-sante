# Setup .env file

### LimeSurvey setup 

Create `${BASE_DIRECTORY}/.env` file, and setup database with these properties:

- **DB_ROOT_PASSWORD** - password of root user in database,
- **DB_USER** - lime survey database connection user,
- **DB_PASSWORD** - lime survey database connection user's password

Setup lime survey configurations:

- **LIME_DB_USER** - user to connect with a database,
- **LIME_DB_PASSWORD** - password to connect with a database,
- **LIME_ADMIN_USER** - name of admin user
- **LIME_ADMIN_PASSWORD** - password of admin
- **LIME_ADMIN_NAME** - name of admin
- **LIME_ADMIN_EMAIL** - email of admin

Sample `.env` file: [sample.env](./sample.env)
