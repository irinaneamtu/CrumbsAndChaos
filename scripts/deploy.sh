#!/usr/bin/env bash
# Builds Crumbs and Chaos from source and deploys it to Cloud Run.
# Run infra/terraform/app (terraform apply) once before the first deploy.
set -euo pipefail
cd "$(dirname "$0")/.."

TF_APP=infra/terraform/app
SERVICE="$(terraform -chdir="$TF_APP" output -raw service_name)"
REGION="$(terraform -chdir="$TF_APP" output -raw region)"
SERVICE_ACCOUNT="$(terraform -chdir="$TF_APP" output -raw service_account_email)"
INSTANCE="$(terraform -chdir="$TF_APP" output -raw instance_connection_name)"
SECRET="$(terraform -chdir="$TF_APP" output -raw db_password_secret)"

echo "Deploying $SERVICE to Cloud Run in $REGION (this takes a few minutes) ..."
gcloud run deploy "$SERVICE" \
  --source . \
  --region "$REGION" \
  --service-account "$SERVICE_ACCOUNT" \
  --set-env-vars "SPRING_PROFILES_ACTIVE=cloudsql,INSTANCE_CONNECTION_NAME=$INSTANCE" \
  --set-secrets "DB_PASSWORD=$SECRET:latest" \
  --memory 1Gi \
  --cpu 1 \
  --cpu-boost \
  --min-instances 0 \
  --max-instances 2 \
  --allow-unauthenticated \
  --quiet

echo
echo "Done. Your app is at:"
gcloud run services describe "$SERVICE" --region "$REGION" --format 'value(status.url)'
