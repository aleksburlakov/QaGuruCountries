#!/bin/bash

docker stop $(docker ps -a -q)
docker rm $(docker ps -a -q)

docker run --name countries -p 5432:5432 -e POSTGRES_PASSWORD=postgres -v pgdata_for_country:/var/lib/postgresql/data -e POSTGRES_DB=country_db -d postgres:15.1
