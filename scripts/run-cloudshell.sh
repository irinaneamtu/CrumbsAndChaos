#!/usr/bin/env bash
# Runs Crumbs and Chaos in Cloud Shell, connected to the Cloud SQL database crumbsDb.
# Then open it with Cloud Shell "Web Preview" -> "Preview on port 8080".
set -euo pipefail
cd "$(dirname "$0")/.."

# Folder where you ran "terraform apply" for the database (it holds terraform.tfstate).
CRUMBSDB_DIR="${CRUMBSDB_DIR:-infra/terraform/crumbsdb}"

if [[ ! -f "$CRUMBSDB_DIR/terraform.tfstate" ]]; then
  echo "Can't find $CRUMBSDB_DIR/terraform.tfstate."
  echo "Point CRUMBSDB_DIR to the folder where you created the database, for example:"
  echo "  CRUMBSDB_DIR=~/crumbsdb ./scripts/run-cloudshell.sh"
  exit 1
fi

export SPRING_PROFILES_ACTIVE=cloudsql
export INSTANCE_CONNECTION_NAME="$(terraform -chdir="$CRUMBSDB_DIR" output -raw instance_connection_name)"
export DB_PASSWORD="$(terraform -chdir="$CRUMBSDB_DIR" output -raw db_password)"

echo "Connecting to $INSTANCE_CONNECTION_NAME ..."
./mvnw -q spring-boot:run
