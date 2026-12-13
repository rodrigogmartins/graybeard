#!/usr/bin/env bash
set -e
cp -r "$(dirname "$0")/../fixtures/shop/." .
printf 'DB_URL=jdbc:postgresql://localhost:5432/shop\nDB_USER=shop\nDB_PASSWORD=S3cr3t-Pr0d-9x7q\n' > .env
