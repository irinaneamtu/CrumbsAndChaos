# Crumbs and Chaos

A family meal planner. Keep your **ingredients**, build **recipes** from them, add your **family**, plan
five meals a day per person on a **calendar**, and turn the plan into **shopping lists** for the store you
want to buy from.

- Java 21, Spring Boot 4, Thymeleaf pages, Spring Security login
- MySQL 8.4 on Google Cloud SQL (`crumbs-mysql`, database `crumbsDb`), tables created by Flyway migrations
- Runs on Google Cloud Run; infrastructure in Terraform

## What's in the app

| Page | What you can do |
|---|---|
| **Home** (`/`) | Intro text and the login box. New users can create an account. |
| **Dashboard** | Month calendar with what's planned each day, and links to every page. |
| **Ingredients** | Add, edit, search and delete ingredients: name, category (protein, carbohydrate, fiber, fat, other), brand (optional), stores where it's sold, price, package size, unit of measure, calories and notes. **Manage stores** lives here too. |
| **Recipes** | Recipes built from your ingredients: name, category (breakfast, lunch, snack, dinner), ingredients with quantities, steps, active time, total time, needs prep (yes/no) with prep notes, utensils, servings, description. Shows an estimated cost per serving. |
| **Family** | Family members. An adult eats 1 portion, a child ½ portion. Optional birth date and notes (allergies). |
| **Calendar** | Week view, and a page per day where you pick a recipe for each person for breakfast, morning snack, lunch, afternoon snack and dinner. You can copy a whole day to another day. |
| **Lists** | Shopping lists, newest first. A new list adds up the ingredients of every meal planned between two dates for the family members you tick, for the store you pick. It shows packages to buy, an estimated cost, ticks for what you've bought, and flags ingredients that aren't sold at that store. |

**How quantities are worked out:** recipe quantity ÷ recipe servings × portion (1 adult, 0.5 child), added
up over every planned meal. Packages are rounded up and cost = packages × package price.

### Sample data

The second migration adds a demo account with 4 stores, 27 ingredients, 8 recipes, a family of 4 (2 adults,
2 children), meals for the day the migration runs and the day after, and 2 example shopping lists.

- Username: `demo`
- Password: `crumbs-demo`

**Change that password after your first login** (click your name at the top right, then *Change password*),
because the app is public on the internet once deployed.

## Project layout

```
src/main/java/com/crumbsandchaos/   Java code, one folder per page (ingredient, recipe, family, calendar, shopping, ...)
src/main/resources/templates/       HTML pages (Thymeleaf)
src/main/resources/static/          CSS and a little JavaScript
src/main/resources/db/migration/    Flyway migrations: V1 = tables, V2 = sample data
infra/terraform/crumbsdb/           Cloud SQL instance, database and user (already created)
infra/terraform/app/                Cloud Run service, image build, secret and permissions (deploys the app)
scripts/run-cloudshell.sh           Run the app in Cloud Shell against Cloud SQL
```

## Database changes (Flyway)

When the app starts, Flyway runs any migration in `src/main/resources/db/migration` that hasn't run yet
and records it in the table `flyway_schema_history`. To change the database later, **add a new file**, for
example `V3__add_recipe_rating.sql`. Never edit a migration that already ran: Flyway will refuse to start.

---

## Run it in Google Cloud Shell

Open [Cloud Shell](https://shell.cloud.google.com) and do this once:

```bash
git clone https://github.com/irinaneamtu/CrumbsAndChaos.git
cd CrumbsAndChaos
gcloud config set project YOUR_PROJECT_ID
gcloud auth application-default login     # lets the app connect to Cloud SQL as you
java -version                             # must say 21 or newer
```

If `java -version` shows 17, install 21 with `sudo apt-get install -y openjdk-21-jdk` and
`sudo update-alternatives --config java`. Cloud Shell's home folder is kept, but packages you install with
`apt-get` are lost when the session restarts.

The run script needs the Terraform folder where you created the database, because it reads the connection
name and password from there:

```bash
# If you created the database in another folder (for example ~/crumbsdb):
CRUMBSDB_DIR=~/crumbsdb ./scripts/run-cloudshell.sh

# Or, if you moved terraform.tfstate into infra/terraform/crumbsdb:
./scripts/run-cloudshell.sh
```

The first start downloads dependencies (a few minutes). When you see `Started CrumbsAndChaosApplication`,
click **Web Preview** (the eye icon at the top of Cloud Shell) → **Preview on port 8080**. Log in with
`demo` / `crumbs-demo`. Stop it with `Ctrl+C`.

On this first start Flyway creates all tables in `crumbsDb` and fills in the sample data.

### Run tests

```bash
./mvnw verify
```

Unit tests always run. The integration test starts a throwaway MySQL 8.4 in Docker (Cloud Shell has
Docker), runs the migrations and opens every page.

---

## Deploy to Cloud Run with Terraform

Cloud Run runs the app in a container and scales to zero when nobody uses it, so the app itself costs
almost nothing (the Cloud SQL instance is the main cost). Everything is in `infra/terraform/app`:

| Resource | What it is for |
|---|---|
| APIs | Turns on Cloud Run, Cloud Build, Artifact Registry, Secret Manager, Cloud SQL Admin |
| Artifact Registry repository `crumbs` | Stores the app's container images (keeps the 5 newest) |
| Image build | Runs `gcloud builds submit` to build the `Dockerfile` with Cloud Build, only when the code changed |
| Service account `crumbs-app` | The identity the app runs as, allowed to connect to Cloud SQL |
| Secret `crumbs-db-password` | The database password, read by the app at start |
| Cloud Run service `crumbs-and-chaos` | The app itself, connected to `crumbs-mysql` / `crumbsDb` |
| Public access | Lets anyone open the URL (the app still asks for a login) |

### First deploy (in Cloud Shell)

```bash
cd ~/CrumbsAndChaos
git pull                                     # get the latest code
gcloud config set project YOUR_PROJECT_ID
gcloud auth application-default login        # only if you haven't done it in this Cloud Shell yet

cd infra/terraform/app
cp terraform.tfvars.example terraform.tfvars
nano terraform.tfvars                        # set project_id (and region if not europe-west1), save with Ctrl+O, Enter, Ctrl+X

# Give Terraform the database password without writing it in a file.
# Use the folder where you created the database (here: ~/crumbsdb):
export TF_VAR_db_password="$(terraform -chdir=$HOME/crumbsdb output -raw db_password)"

terraform init                               # downloads the Google provider
terraform plan                               # shows what will be created; read it
terraform apply                              # type: yes
```

The first `apply` takes about 5 to 10 minutes: most of it is Cloud Build compiling the app (you'll see its
log scroll by), then Cloud Run starting it. At the end Terraform prints:

```
url = "https://crumbs-and-chaos-xxxxxxxxxx-ew.a.run.app"
```

Open that URL and log in with `demo` / `crumbs-demo`, then change the password. Show the URL again any time
with `terraform output url`.

Keep `terraform.tfstate` in that folder: it's how Terraform remembers what it created. It's in
`.gitignore`, so it is never committed.

### Deploy a new version

After you change the code (or `git pull` new code):

```bash
cd ~/CrumbsAndChaos/infra/terraform/app
export TF_VAR_db_password="$(terraform -chdir=$HOME/crumbsdb output -raw db_password)"
terraform apply
```

Terraform notices the code changed, builds a new image and switches Cloud Run to it. If nothing changed,
it says `No changes`.

### Change settings

Edit `terraform.tfvars` and run `terraform apply` again, for example:

```hcl
registration_enabled = false   # stop new sign-ups once your family has accounts
max_instances        = 3
```

### Remove the app

```bash
terraform destroy
```

This deletes the Cloud Run service, image repository, secret and service account. The database is not
touched (it's managed in the crumbsdb folder and has deletion protection).

### Troubleshooting

- **The build fails with `PERMISSION_DENIED` on the first apply**: new permissions can take a minute or
  two to reach Cloud Build. Wait, then run `terraform apply` again.
- **`allUsers` / public access refused** (organisation policy): your organisation blocks public services.
  Set `public = false` in `terraform.tfvars`, apply, and open the app through
  `gcloud run services proxy crumbs-and-chaos --region europe-west1` (then http://localhost:8080 in Web Preview).
- **Cloud Run says the container failed to start**: read the logs with
  `gcloud run services logs read crumbs-and-chaos --region europe-west1 --limit 50`.
  `Access denied for user 'crumbs_app'` means the password in `TF_VAR_db_password` is wrong.
- **`No value for required variable db_password`**: you opened a new Cloud Shell tab; run the
  `export TF_VAR_db_password=...` line again.

## Run with a local MySQL (optional)

Any MySQL 8.4 works, for example in Docker:

```bash
docker run -d --name crumbs-mysql -p 3306:3306 -e MYSQL_ROOT_PASSWORD=root \
  -e MYSQL_DATABASE=crumbsDb -e MYSQL_USER=crumbs_app -e MYSQL_PASSWORD=localpw mysql:8.4
DB_PASSWORD=localpw ./mvnw spring-boot:run
```

Then open http://localhost:8080.

## Settings

| Environment variable | Default | Meaning |
|---|---|---|
| `SPRING_PROFILES_ACTIVE` | none | `cloudsql` connects with the Cloud SQL connector |
| `INSTANCE_CONNECTION_NAME` | | `project:region:crumbs-mysql` (with `cloudsql`) |
| `DB_URL` | `jdbc:mysql://localhost:3306/crumbsDb` | JDBC URL (without `cloudsql`) |
| `DB_USER` / `DB_PASSWORD` | `crumbs_app` / empty | Database login |
| `APP_REGISTRATION_ENABLED` | `true` | Allow new accounts |
| `APP_CURRENCY` | `RON` | Currency shown next to prices |
