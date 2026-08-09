# Deploy on Railway

This project is prepared for Railway with a Dockerfile, Railway config, MySQL variables, health check, and Railway's dynamic `PORT`.

## 1. Replace the GitHub repository contents

Upload the contents of this folder to the root of your GitHub repository. The root should contain:

- `pom.xml`
- `Dockerfile`
- `railway.toml`
- `src/`

Do not leave the old Java files in the repository root.

## 2. Create a Railway project

1. Open Railway and create a new project.
2. Add a **MySQL** database first.
3. Add a service from your GitHub repository.

The Dockerfile and `railway.toml` are detected from the repository root.

## 3. Connect the app service to MySQL

In the **application service** -> **Variables**, add these reference variables. If the MySQL service has a different name, replace `MySQL` with that service name.

```text
MYSQLHOST=${{MySQL.MYSQLHOST}}
MYSQLPORT=${{MySQL.MYSQLPORT}}
MYSQLDATABASE=${{MySQL.MYSQLDATABASE}}
MYSQLUSER=${{MySQL.MYSQLUSER}}
MYSQLPASSWORD=${{MySQL.MYSQLPASSWORD}}
```

Also add your own long random JWT secret:

```text
JWT_SECRET=PASTE_A_LONG_RANDOM_SECRET_HERE
```

Do not manually set `PORT`. Railway provides it automatically and `application.yml` already reads it.

## 4. Deploy

Redeploy the application service after adding the variables.

The health check is:

```text
/actuator/health
```

## 5. Generate a public domain

In the application service, open **Settings -> Networking -> Generate Domain**.

Then open:

```text
https://YOUR-DOMAIN/
https://YOUR-DOMAIN/swagger-ui.html
https://YOUR-DOMAIN/actuator/health
```

## 6. Local development

Start MySQL:

```bash
docker compose up -d
```

Run the API:

```bash
mvn spring-boot:run
```

Swagger will be available at:

```text
http://localhost:8080/swagger-ui.html
```
