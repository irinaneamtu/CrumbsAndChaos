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

