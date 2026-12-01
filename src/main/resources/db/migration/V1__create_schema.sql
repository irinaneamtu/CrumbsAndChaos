-- Crumbs and Chaos: database schema for crumbsDb (MySQL 8.4).
-- Flyway runs this automatically when the app starts. Never edit a migration that
-- already ran; add a new file (V3__..., V4__...) instead.

-- People who can log in. Every other row belongs to one user (user_id).
CREATE TABLE app_user (
    id            BIGINT AUTO_INCREMENT PRIMARY KEY,
    username      VARCHAR(50)  NOT NULL,
    display_name  VARCHAR(100) NOT NULL,
    password_hash VARCHAR(100) NOT NULL,
    created_at    TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT uk_app_user_username UNIQUE (username)
);

-- Shops where ingredients can be bought (Lidl, Kaufland, ...).
CREATE TABLE store (
    id      BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT       NOT NULL,
    name    VARCHAR(100) NOT NULL,
    notes   VARCHAR(255),
    CONSTRAINT fk_store_user FOREIGN KEY (user_id) REFERENCES app_user (id) ON DELETE CASCADE,
    CONSTRAINT uk_store_user_name UNIQUE (user_id, name)
);

-- Ingredients. Price is for one package of package_size units,
-- e.g. 5.99 RON for 500 g  ->  unit = G, package_size = 500, price = 5.99.
CREATE TABLE ingredient (
    id                BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id           BIGINT        NOT NULL,
    name              VARCHAR(100)  NOT NULL,
    category          VARCHAR(20)   NOT NULL,  -- PROTEIN, CARBOHYDRATE, FIBER, FAT, OTHER
    brand             VARCHAR(100),
    unit              VARCHAR(10)   NOT NULL,  -- G, KG, ML, L, PCS, TBSP, TSP
    package_size      DECIMAL(10,2) NOT NULL DEFAULT 1,
    price             DECIMAL(10,2),
    calories_per_100  DECIMAL(7,1),            -- kcal per 100 g / 100 ml (optional)
    notes             VARCHAR(500),
    created_at        TIMESTAMP     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at        TIMESTAMP     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_ingredient_user FOREIGN KEY (user_id) REFERENCES app_user (id) ON DELETE CASCADE,
    INDEX ix_ingredient_user_name (user_id, name)
);

-- Which stores sell which ingredient (many-to-many).
CREATE TABLE ingredient_store (
    ingredient_id BIGINT NOT NULL,
    store_id      BIGINT NOT NULL,
    PRIMARY KEY (ingredient_id, store_id),
    CONSTRAINT fk_ingstore_ingredient FOREIGN KEY (ingredient_id) REFERENCES ingredient (id) ON DELETE CASCADE,
    CONSTRAINT fk_ingstore_store FOREIGN KEY (store_id) REFERENCES store (id) ON DELETE CASCADE
);

-- Recipes. servings = how many adult portions the quantities below make.
CREATE TABLE recipe (
    id             BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id        BIGINT       NOT NULL,
    name           VARCHAR(150) NOT NULL,
    category       VARCHAR(20)  NOT NULL,  -- BREAKFAST, LUNCH, SNACK, DINNER
    description    VARCHAR(500),
    servings       INT          NOT NULL DEFAULT 1,
    active_minutes INT,
    total_minutes  INT,
    needs_prep     BOOLEAN      NOT NULL DEFAULT FALSE,
    prep_notes     VARCHAR(500),            -- e.g. "soak beans overnight"
    utensils       VARCHAR(500),
    steps          TEXT,
    created_at     TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at     TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_recipe_user FOREIGN KEY (user_id) REFERENCES app_user (id) ON DELETE CASCADE,
    INDEX ix_recipe_user_name (user_id, name)
);

-- Ingredients of a recipe. quantity is in the ingredient's unit.
-- An ingredient used in a recipe cannot be deleted (RESTRICT).
CREATE TABLE recipe_ingredient (
    id            BIGINT AUTO_INCREMENT PRIMARY KEY,
    recipe_id     BIGINT        NOT NULL,
    ingredient_id BIGINT        NOT NULL,
    quantity      DECIMAL(10,2) NOT NULL,
    note          VARCHAR(150),             -- e.g. "finely chopped"
    position      INT           NOT NULL DEFAULT 0,
    CONSTRAINT fk_recing_recipe FOREIGN KEY (recipe_id) REFERENCES recipe (id) ON DELETE CASCADE,
    CONSTRAINT fk_recing_ingredient FOREIGN KEY (ingredient_id) REFERENCES ingredient (id) ON DELETE RESTRICT
);

-- Family members. A CHILD eats half an adult portion.
CREATE TABLE family_member (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id     BIGINT       NOT NULL,
    name        VARCHAR(100) NOT NULL,
    member_type VARCHAR(10)  NOT NULL,  -- ADULT, CHILD
    birth_date  DATE,
    notes       VARCHAR(255),            -- allergies, likes, dislikes
    CONSTRAINT fk_member_user FOREIGN KEY (user_id) REFERENCES app_user (id) ON DELETE CASCADE
);

-- The calendar: which recipe a family member eats on a day, at a meal slot.
CREATE TABLE meal_plan_entry (
    id         BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id    BIGINT      NOT NULL,
    plan_date  DATE        NOT NULL,
    meal_slot  VARCHAR(20) NOT NULL,  -- BREAKFAST, MORNING_SNACK, LUNCH, AFTERNOON_SNACK, DINNER
    member_id  BIGINT      NOT NULL,
    recipe_id  BIGINT      NOT NULL,
    notes      VARCHAR(255),
    CONSTRAINT fk_plan_user FOREIGN KEY (user_id) REFERENCES app_user (id) ON DELETE CASCADE,
    CONSTRAINT fk_plan_member FOREIGN KEY (member_id) REFERENCES family_member (id) ON DELETE CASCADE,
    CONSTRAINT fk_plan_recipe FOREIGN KEY (recipe_id) REFERENCES recipe (id) ON DELETE CASCADE,
    INDEX ix_plan_user_date (user_id, plan_date)
);

-- Shopping lists, generated from the calendar for a date range and a store.
CREATE TABLE shopping_list (
    id         BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id    BIGINT       NOT NULL,
    name       VARCHAR(150) NOT NULL,
    store_id   BIGINT,
    start_date DATE         NOT NULL,
    end_date   DATE         NOT NULL,
    notes      VARCHAR(500),
    created_at TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_list_user FOREIGN KEY (user_id) REFERENCES app_user (id) ON DELETE CASCADE,
    CONSTRAINT fk_list_store FOREIGN KEY (store_id) REFERENCES store (id) ON DELETE SET NULL,
    INDEX ix_list_user_created (user_id, created_at)
);

-- Lines of a shopping list. Name/unit/category are copied so the list stays
-- readable even if the ingredient is later edited or deleted.
CREATE TABLE shopping_list_item (
    id                 BIGINT AUTO_INCREMENT PRIMARY KEY,
    list_id            BIGINT        NOT NULL,
    ingredient_id      BIGINT,
    name               VARCHAR(100)  NOT NULL,
    category           VARCHAR(20),
    quantity           DECIMAL(10,2) NOT NULL,
    unit               VARCHAR(10)   NOT NULL,
    packages           INT,
    estimated_cost     DECIMAL(10,2),
    available_in_store BOOLEAN       NOT NULL DEFAULT TRUE,
    checked            BOOLEAN       NOT NULL DEFAULT FALSE,
    CONSTRAINT fk_item_list FOREIGN KEY (list_id) REFERENCES shopping_list (id) ON DELETE CASCADE,
    CONSTRAINT fk_item_ingredient FOREIGN KEY (ingredient_id) REFERENCES ingredient (id) ON DELETE SET NULL
);
