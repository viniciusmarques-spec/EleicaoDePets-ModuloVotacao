FROM mysql:8.4

ENV MYSQL_ROOT_PASSWORD=change-me
ENV MYSQL_DATABASE=mydb

COPY --chmod=644 dump.sql /docker-entrypoint-initdb.d/