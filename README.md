# Twsila Spring Boot Project - 2025

This is a Spring Boot project for the Twsila application.

## Running Locally

Before running the Twsila program locally, please follow these steps:

1. Start local MySQL server

2. Update database configuration in your `application-local.properties` file
   - For Linux:
     * Copy setEnv.sh to a different location.
     * Edit the file with your actual data.
     * Execute the script file.
     * Restart your machine.
   - For Windows:
     * Run setEnv.bat by double-clicking it
     * Restart IntelliJ

3. Run the application using the following command:

`./mvnw spring-boot: run -Dspring-boot.run.profiles=local`

4. Access the Twsila application at `http://127.0.0.1:8080/`
    
5. Test the database connection at `http://127.0.0.1:8080/check-db`

## Running Locally using Docker

1. Build your Docker image using the following command:

`docker build --build-arg spring_profile=local -t <your-application-tag> .`

2. Run your Docker image using the following command:

`docker run -p 8080:8080 <your-application-tag>`

For example:

`docker build --build-arg spring_profile=local -t twsila-backend .`

`docker run -p 8080:8080 twsila-backend`

To run in background (detached mode) you can use `--detach` or `-d`

`docker run -dp 8080:8080 twsila-backend`

Note: If you want to connect your local database running on 127.0.0.1 from your Docker container, replace `127.0.0.1` with `host.docker.internal` in `application-local.properties` file before building and running your docker container

## Connecting to dev database

### One-time setup

1. [Install GCloud SDK](https://cloud.google.com/sdk/docs/install#installation_instructions)

2. [Install Cloud SQL Proxy](https://cloud.google.com/sql/docs/mysql/sql-proxy#install)

3. Make sure your Google account has Cloud SQL Client permission

4. Run `gcloud auth login` to login to your Google account with gcloud sdk.

5. Run `gcloud auth application-default login` to generate application credentials file.

### Start Cloud SQL proxy

`./cloud-sql-proxy 'twsila:europe-central2:twsila-dev-instance'`

You can connect to this proxy server on `127.0.0.1:3306`
9001116
