#!/bin/bash
set -e

echo "Dropping currencydb if it exists..."
psql -U postgres -c "DROP DATABASE IF EXISTS currencydb;"

echo "Creating currencydb..."
psql -U postgres -c "CREATE DATABASE currencydb;"
