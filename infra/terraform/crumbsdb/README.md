# crumbsDb on Google Cloud SQL (MySQL 8.4) with Terraform

> **Already created it from another folder?** Keep using that folder: its `terraform.tfstate` file is how
> Terraform knows the instance exists. Running `terraform apply` here without that file would try to create
> a second `crumbs-mysql` and fail. To manage it from here instead, copy `terraform.tfstate` and
> `terraform.tfvars` into this folder first (both are git-ignored, never commit them).

This folder creates:

- A Cloud SQL instance `crumbs-mysql` running **MySQL 8.4** (Enterprise edition, single zone, 10 GB SSD, daily backups)
- A database named **`crumbsDb`** (utf8mb4)
- An app user `crumbs_app` with a strong generated password (never written in the code)

| File | What it does |
|---|---|
| `versions.tf` | Terraform + provider versions, Google provider setup |
| `variables.tf` | Settings you can change (project, region, tier, ...) |
| `main.tf` | The instance, database and user |
| `outputs.tf` | Connection name, IP, user, password (hidden) |
| `terraform.tfvars.example` | Template for your own values |

## Cost and safety, read first

- **This is not free.** Cloud SQL bills every hour the instance exists, even when idle. With the defaults (`db-f1-micro`, 10 GB SSD, backups) expect roughly **US$10–15 per month**, depending on region. Check the [Cloud SQL pricing page](https://cloud.google.com/sql/pricing) for your region. Bigger tiers cost much more.
- `db-f1-micro` is shared-core: fine for learning and small apps, but it has no SLA. If Google rejects it for MySQL 8.4 in your region, use `tier = "db-g1-small"` or `tier = "db-custom-1-3840"`.
- **Deletion protection is ON by default.** Neither `terraform destroy` nor the Console can delete the instance until you turn it off (see step 9). This prevents accidentally losing your data.
- The password is kept in the Terraform state file (`terraform.tfstate`). Keep that file private and never commit it (the included `.gitignore` already excludes it).

## Step by step

### 1. Install the tools

- **Terraform** 1.5 or newer: https://developer.hashicorp.com/terraform/install  
  (macOS: `brew tap hashicorp/tap && brew install hashicorp/tap/terraform`; Windows: `winget install Hashicorp.Terraform`)
- **Google Cloud CLI (gcloud)**: https://cloud.google.com/sdk/docs/install
- Optional, for connecting: a MySQL client (`mysql`) and the [Cloud SQL Auth Proxy](https://cloud.google.com/sql/docs/mysql/sql-proxy).

Check: `terraform version` and `gcloud version`.

### 2. Pick or create a project with billing

In https://console.cloud.google.com/ select (or create) a project and make sure **billing is enabled** for it. Note the **Project ID** (not the name), e.g. `crumbs-and-chaos-123456`.

### 3. Log in with gcloud

```bash
gcloud auth login                              # your user account
gcloud auth application-default login          # credentials Terraform uses
gcloud config set project YOUR_PROJECT_ID
```

### 4. Enable the Cloud SQL Admin API

```bash
gcloud services enable sqladmin.googleapis.com
```

(Or in the Console: APIs & Services → Enable APIs → "Cloud SQL Admin API".) It can take a minute to become active.

### 5. Set your values

Copy the example file and edit it:

```bash
cp terraform.tfvars.example terraform.tfvars
```

At minimum set `project_id`. Region defaults to `europe-west1`; pick one close to you or your app.

To use your own password instead of a generated one, don't write it in the file, set it in your shell:

```bash
export TF_VAR_db_password='a-long-strong-password'
```

### 6. Initialise Terraform

```bash
terraform init
```

Downloads the Google and Random providers.

### 7. Preview and create

```bash
terraform plan     # shows what will be created: 1 instance, 1 database, 1 user, 1 password
terraform apply    # type "yes" to confirm
```

Creating the instance usually takes **5–15 minutes**. When done you'll see outputs like:

```
instance_connection_name = "your-project:europe-west1:crumbs-mysql"
database_name            = "crumbsDb"
db_user                  = "crumbs_app"
db_password              = <sensitive>
```

See the password with:

```bash
terraform output -raw db_password
```

You'll also find the instance in the Console under **SQL**.

### 8. Connect to crumbsDb

By default nothing on the internet can connect directly (no authorized networks, SSL required). Pick one way:

**A. Quickest: gcloud** (temporarily allowlists your IP for 5 minutes)

```bash
gcloud sql connect crumbs-mysql --user=crumbs_app --database=crumbsDb
```
Paste the password from `terraform output -raw db_password` when asked. Needs the `mysql` client installed.

**B. Recommended for apps and GUI tools: Cloud SQL Auth Proxy**

```bash
cloud-sql-proxy "$(terraform output -raw instance_connection_name)" --port 3306
```
Then, in another terminal (or MySQL Workbench / DBeaver / your app):

```bash
mysql -h 127.0.0.1 -P 3306 -u crumbs_app -p crumbsDb
```
App connection string example: `mysql://crumbs_app:<password>@127.0.0.1:3306/crumbsDb`

**C. Direct public IP**: add your IP in `terraform.tfvars`, e.g. `authorized_networks = ["203.0.113.7/32"]`, run `terraform apply`, then connect to `terraform output -raw public_ip_address` with SSL enabled.

### 9. Delete everything (stop paying)

Deletion protection must be turned off first:

1. In `terraform.tfvars` add: `deletion_protection = false`
2. `terraform apply` (only flips the protection flag)
3. `terraform destroy` and type `yes`

This **permanently deletes the instance, crumbsDb and its backups**. Export anything you need first (`gcloud sql export sql crumbs-mysql gs://YOUR_BUCKET/crumbsDb.sql --database=crumbsDb`). Note the instance name `crumbs-mysql` can't be reused for about a week after deletion.

To just pause costs without deleting, you can stop the instance (you then pay only for storage):
`gcloud sql instances patch crumbs-mysql --activation-policy=NEVER` (start again with `ALWAYS`).

## Changing settings later

Edit `terraform.tfvars` (e.g. a bigger `tier`) and run `terraform plan` then `terraform apply`. Changing the tier restarts the instance for a few minutes.

## Troubleshooting

- **"API not enabled" / 403**: redo step 4 and wait a minute.
- **"Invalid tier for edition"**: change `tier` to `db-g1-small` or `db-custom-1-3840`.
- **"could not find default credentials"**: run `gcloud auth application-default login`.
- **"instance name already used"**: change `instance_name` in `terraform.tfvars`.
- **destroy fails with deletion protection**: follow step 9 in order.
