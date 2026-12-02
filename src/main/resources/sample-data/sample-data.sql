-- Crumbs and Chaos: the sample data every new account starts with.
--
-- SampleDataService runs this script right after a user registers, with the session
-- variable @uid set to the new user's id, so every row below belongs to that user.
-- It is the same data the demo user got from db/migration/V2__sample_data.sql
-- (that migration has already run and must never change, so it keeps its own copy).
-- If you change the sample data here, the integration test that compares a new user
-- with the demo user will tell you the two have drifted apart.

-- Stores ---------------------------------------------------------------------
INSERT INTO store (user_id, name, notes) VALUES
    (@uid, 'Lidl',       'Weekly big shop'),
    (@uid, 'Kaufland',   NULL),
    (@uid, 'Mega Image', 'Close to home, good for quick top-ups'),
    (@uid, 'Carrefour',  NULL);

-- Ingredients (prices in RON, for one package) --------------------------------
INSERT INTO ingredient (user_id, name, category, brand, unit, package_size, price, calories_per_100, notes) VALUES
    (@uid, 'Chicken breast',    'PROTEIN',      NULL,          'G',    1000, 32.99, 120,  'Fresh, skinless'),
    (@uid, 'Eggs',              'PROTEIN',      NULL,          'PCS',    10, 12.99, NULL, 'Size M'),
    (@uid, 'Greek yogurt',      'PROTEIN',      'Olympus',     'G',     400,  8.49,  97,  '2% fat'),
    (@uid, 'Red lentils',       'PROTEIN',      NULL,          'G',     500,  7.99, 350,  NULL),
    (@uid, 'Salmon fillet',     'PROTEIN',      NULL,          'G',     250, 24.99, 208,  'Frozen is fine'),
    (@uid, 'Canned tuna',       'PROTEIN',      'Rio Mare',    'G',     160,  7.99, 116,  'In olive oil'),
    (@uid, 'Milk',              'PROTEIN',      'Zuzu',        'ML',   1000,  7.49,  64,  '3.5% fat'),
    (@uid, 'Rolled oats',       'CARBOHYDRATE', NULL,          'G',     500,  5.49, 370,  NULL),
    (@uid, 'Basmati rice',      'CARBOHYDRATE', NULL,          'G',    1000, 11.99, 350,  NULL),
    (@uid, 'Wholewheat pasta',  'CARBOHYDRATE', 'Barilla',     'G',     500,  6.99, 350,  NULL),
    (@uid, 'Potatoes',          'CARBOHYDRATE', NULL,          'G',    2000,  7.99,  77,  NULL),
    (@uid, 'Wholegrain bread',  'CARBOHYDRATE', NULL,          'G',     500,  6.49, 250,  'Sliced'),
    (@uid, 'Honey',             'CARBOHYDRATE', NULL,          'G',     400, 19.99, 304,  NULL),
    (@uid, 'Broccoli',          'FIBER',        NULL,          'G',     500,  7.99,  34,  NULL),
    (@uid, 'Baby spinach',      'FIBER',        NULL,          'G',     200,  5.99,  23,  NULL),
    (@uid, 'Tomatoes',          'FIBER',        NULL,          'G',    1000,  9.99,  18,  NULL),
    (@uid, 'Carrots',           'FIBER',        NULL,          'G',    1000,  3.99,  41,  NULL),
    (@uid, 'Onion',             'FIBER',        NULL,          'G',    1000,  2.99,  40,  NULL),
    (@uid, 'Garlic',            'FIBER',        NULL,          'PCS',     1,  1.50, NULL, 'One clove = 1 pcs is close enough'),
    (@uid, 'Apples',            'FIBER',        NULL,          'G',    1000,  4.99,  52,  NULL),
    (@uid, 'Frozen berries',    'FIBER',        NULL,          'G',     450, 14.99,  50,  'Mixed'),
    (@uid, 'Olive oil',         'FAT',          'Monini',      'ML',    750, 39.99, 884,  'Extra virgin'),
    (@uid, 'Butter',            'FAT',          'President',   'G',     200, 10.99, 717,  NULL),
    (@uid, 'Walnuts',           'FAT',          NULL,          'G',     200, 15.99, 654,  'Shelled'),
    (@uid, 'Peanut butter',     'FAT',          NULL,          'G',     350, 13.99, 588,  'No added sugar'),
    (@uid, 'Salt',              'OTHER',        NULL,          'G',    1000,  2.49, NULL, NULL),
    (@uid, 'Black pepper',      'OTHER',        NULL,          'G',      50,  4.99, NULL, 'Ground');

-- Which store sells what ----------------------------------------------------
-- Staples are everywhere ...
INSERT INTO ingredient_store (ingredient_id, store_id)
SELECT i.id, s.id FROM ingredient i CROSS JOIN store s
WHERE i.user_id = @uid AND s.user_id = @uid
  AND i.name IN ('Chicken breast', 'Eggs', 'Milk', 'Rolled oats', 'Basmati rice', 'Potatoes',
                 'Onion', 'Carrots', 'Tomatoes', 'Garlic', 'Apples', 'Salt', 'Butter', 'Wholegrain bread');
-- ... the rest only in some stores.
INSERT INTO ingredient_store (ingredient_id, store_id)
SELECT i.id, s.id FROM ingredient i JOIN store s ON s.user_id = i.user_id
WHERE i.user_id = @uid AND (
       (i.name IN ('Greek yogurt', 'Salmon fillet', 'Frozen berries', 'Walnuts', 'Olive oil') AND s.name IN ('Lidl', 'Kaufland', 'Carrefour'))
    OR (i.name IN ('Red lentils', 'Canned tuna', 'Wholewheat pasta', 'Honey', 'Black pepper') AND s.name IN ('Kaufland', 'Mega Image', 'Carrefour'))
    OR (i.name IN ('Broccoli', 'Baby spinach', 'Peanut butter') AND s.name IN ('Lidl', 'Mega Image'))
);

-- Recipes ---------------------------------------------------------------------
INSERT INTO recipe (user_id, name, category, description, servings, active_minutes, total_minutes, needs_prep, prep_notes, utensils, steps) VALUES
    (@uid, 'Overnight oats with berries', 'BREAKFAST', 'Creamy oats that wait for you in the fridge.', 2, 10, 490, TRUE,
     'Make it the evening before; it needs at least 8 hours in the fridge.', '2 jars with lids, spoon, measuring cup',
     '1. Split the oats between two jars.\n2. Add yogurt and milk, stir well.\n3. Top with berries and honey.\n4. Close the jars and refrigerate overnight.'),
    (@uid, 'Scrambled eggs on toast', 'BREAKFAST', 'Quick, warm breakfast with a bit of green.', 2, 10, 15, FALSE,
     NULL, 'Non-stick pan, spatula, toaster',
     '1. Toast the bread.\n2. Melt the butter in the pan over low heat.\n3. Whisk the eggs with salt, pour into the pan and stir gently.\n4. Add the spinach for the last minute.\n5. Serve on the toast.'),
    (@uid, 'Chicken, rice and broccoli bowl', 'LUNCH', 'A balanced bowl that also works as a lunchbox.', 4, 25, 40, FALSE,
     NULL, 'Pot, frying pan, knife, cutting board',
     '1. Cook the rice according to the package.\n2. Dice the chicken, season with salt and fry in olive oil with the garlic.\n3. Steam the broccoli for 5 minutes.\n4. Serve everything in bowls.'),
    (@uid, 'Red lentil soup', 'LUNCH', 'Thick, comforting soup that freezes well.', 6, 20, 50, FALSE,
     NULL, 'Large pot, hand blender, knife, cutting board',
     '1. Chop the onion, carrots and garlic and soften them in olive oil.\n2. Add the rinsed lentils, chopped tomatoes and 1.5 l of water.\n3. Simmer 30 minutes, season with salt.\n4. Blend until smooth.'),
    (@uid, 'Apple slices with peanut butter', 'SNACK', 'Crunchy and filling.', 1, 5, 5, FALSE,
     NULL, 'Knife', '1. Slice the apple.\n2. Serve with peanut butter for dipping.'),
    (@uid, 'Yogurt with walnuts and honey', 'SNACK', 'Sweet snack with healthy fats.', 1, 3, 3, FALSE,
     NULL, 'Bowl, spoon', '1. Put the yogurt in a bowl.\n2. Top with chopped walnuts and a drizzle of honey.'),
    (@uid, 'Baked salmon with potatoes and broccoli', 'DINNER', 'One tray, little washing up.', 4, 20, 50, TRUE,
     'Take the salmon out of the freezer in the morning.', 'Baking tray, baking paper, knife',
     '1. Heat the oven to 200 C.\n2. Cut the potatoes into wedges, toss with half the oil and salt, bake 20 minutes.\n3. Add the salmon and broccoli, drizzle the rest of the oil, season with salt and pepper.\n4. Bake 15 more minutes.'),
    (@uid, 'Tuna pasta with tomatoes', 'DINNER', 'Pantry dinner in 25 minutes.', 4, 15, 25, FALSE,
     NULL, 'Pot, frying pan, colander',
     '1. Cook the pasta.\n2. Soften the chopped onion in olive oil, add the chopped tomatoes and cook 10 minutes.\n3. Stir in the drained tuna and salt.\n4. Mix with the pasta.');

-- Helper to add recipe ingredients by name.
INSERT INTO recipe_ingredient (recipe_id, ingredient_id, quantity, note, position)
SELECT r.id, i.id, x.qty, x.note, x.pos
FROM (
              SELECT 'Overnight oats with berries' AS recipe, 'Rolled oats' AS ingredient, 100 AS qty, NULL AS note, 1 AS pos
    UNION ALL SELECT 'Overnight oats with berries', 'Greek yogurt', 200, NULL, 2
    UNION ALL SELECT 'Overnight oats with berries', 'Milk', 200, NULL, 3
    UNION ALL SELECT 'Overnight oats with berries', 'Frozen berries', 150, NULL, 4
    UNION ALL SELECT 'Overnight oats with berries', 'Honey', 20, NULL, 5
    UNION ALL SELECT 'Scrambled eggs on toast', 'Eggs', 4, NULL, 1
    UNION ALL SELECT 'Scrambled eggs on toast', 'Butter', 10, NULL, 2
    UNION ALL SELECT 'Scrambled eggs on toast', 'Wholegrain bread', 120, '4 slices', 3
    UNION ALL SELECT 'Scrambled eggs on toast', 'Baby spinach', 60, NULL, 4
    UNION ALL SELECT 'Scrambled eggs on toast', 'Salt', 2, NULL, 5
    UNION ALL SELECT 'Chicken, rice and broccoli bowl', 'Chicken breast', 600, 'diced', 1
    UNION ALL SELECT 'Chicken, rice and broccoli bowl', 'Basmati rice', 300, NULL, 2
    UNION ALL SELECT 'Chicken, rice and broccoli bowl', 'Broccoli', 500, 'florets', 3
    UNION ALL SELECT 'Chicken, rice and broccoli bowl', 'Olive oil', 30, NULL, 4
    UNION ALL SELECT 'Chicken, rice and broccoli bowl', 'Garlic', 2, 'crushed', 5
    UNION ALL SELECT 'Chicken, rice and broccoli bowl', 'Salt', 6, NULL, 6
    UNION ALL SELECT 'Red lentil soup', 'Red lentils', 400, 'rinsed', 1
    UNION ALL SELECT 'Red lentil soup', 'Carrots', 300, 'diced', 2
    UNION ALL SELECT 'Red lentil soup', 'Onion', 200, 'chopped', 3
    UNION ALL SELECT 'Red lentil soup', 'Tomatoes', 400, 'chopped', 4
    UNION ALL SELECT 'Red lentil soup', 'Olive oil', 30, NULL, 5
    UNION ALL SELECT 'Red lentil soup', 'Garlic', 3, NULL, 6
    UNION ALL SELECT 'Red lentil soup', 'Salt', 8, NULL, 7
    UNION ALL SELECT 'Apple slices with peanut butter', 'Apples', 150, NULL, 1
    UNION ALL SELECT 'Apple slices with peanut butter', 'Peanut butter', 30, NULL, 2
    UNION ALL SELECT 'Yogurt with walnuts and honey', 'Greek yogurt', 150, NULL, 1
    UNION ALL SELECT 'Yogurt with walnuts and honey', 'Walnuts', 20, 'chopped', 2
    UNION ALL SELECT 'Yogurt with walnuts and honey', 'Honey', 10, NULL, 3
    UNION ALL SELECT 'Baked salmon with potatoes and broccoli', 'Salmon fillet', 500, NULL, 1
    UNION ALL SELECT 'Baked salmon with potatoes and broccoli', 'Potatoes', 800, 'wedges', 2
    UNION ALL SELECT 'Baked salmon with potatoes and broccoli', 'Broccoli', 300, NULL, 3
    UNION ALL SELECT 'Baked salmon with potatoes and broccoli', 'Olive oil', 30, NULL, 4
    UNION ALL SELECT 'Baked salmon with potatoes and broccoli', 'Salt', 6, NULL, 5
    UNION ALL SELECT 'Baked salmon with potatoes and broccoli', 'Black pepper', 2, NULL, 6
    UNION ALL SELECT 'Tuna pasta with tomatoes', 'Wholewheat pasta', 400, NULL, 1
    UNION ALL SELECT 'Tuna pasta with tomatoes', 'Canned tuna', 320, '2 cans, drained', 2
    UNION ALL SELECT 'Tuna pasta with tomatoes', 'Tomatoes', 400, 'chopped', 3
    UNION ALL SELECT 'Tuna pasta with tomatoes', 'Onion', 100, NULL, 4
    UNION ALL SELECT 'Tuna pasta with tomatoes', 'Olive oil', 20, NULL, 5
    UNION ALL SELECT 'Tuna pasta with tomatoes', 'Salt', 6, NULL, 6
) x
JOIN recipe r     ON r.name = x.recipe     AND r.user_id = @uid
JOIN ingredient i ON i.name = x.ingredient AND i.user_id = @uid;

-- Family ----------------------------------------------------------------------
INSERT INTO family_member (user_id, name, member_type, birth_date, notes) VALUES
    (@uid, 'Ana',   'ADULT', NULL,         NULL),
    (@uid, 'Mihai', 'ADULT', NULL,         'Does not like mushrooms'),
    (@uid, 'Sofia', 'CHILD', '2018-05-14', NULL),
    (@uid, 'Luca',  'CHILD', '2021-09-02', 'Allergic to kiwi');

-- Calendar: today and tomorrow, the whole family eats the same ----------------
INSERT INTO meal_plan_entry (user_id, plan_date, meal_slot, member_id, recipe_id)
SELECT @uid, DATE_ADD(CURDATE(), INTERVAL p.day_offset DAY), p.slot, m.id, r.id
FROM (
              SELECT 0 AS day_offset, 'BREAKFAST' AS slot, 'Overnight oats with berries' AS recipe
    UNION ALL SELECT 0, 'MORNING_SNACK',   'Apple slices with peanut butter'
    UNION ALL SELECT 0, 'LUNCH',           'Red lentil soup'
    UNION ALL SELECT 0, 'AFTERNOON_SNACK', 'Yogurt with walnuts and honey'
    UNION ALL SELECT 0, 'DINNER',          'Baked salmon with potatoes and broccoli'
    UNION ALL SELECT 1, 'BREAKFAST',       'Scrambled eggs on toast'
    UNION ALL SELECT 1, 'MORNING_SNACK',   'Apple slices with peanut butter'
    UNION ALL SELECT 1, 'LUNCH',           'Chicken, rice and broccoli bowl'
    UNION ALL SELECT 1, 'AFTERNOON_SNACK', 'Yogurt with walnuts and honey'
    UNION ALL SELECT 1, 'DINNER',          'Tuna pasta with tomatoes'
) p
JOIN recipe r ON r.name = p.recipe AND r.user_id = @uid
CROSS JOIN family_member m
WHERE m.user_id = @uid;

-- Two older shopping lists, so the Lists page has something to show ------------
INSERT INTO shopping_list (user_id, name, store_id, start_date, end_date, notes, created_at)
SELECT @uid, 'Last week''s basics', s.id, DATE_SUB(CURDATE(), INTERVAL 10 DAY), DATE_SUB(CURDATE(), INTERVAL 8 DAY),
       'Example list', DATE_SUB(NOW(), INTERVAL 10 DAY)
FROM store s WHERE s.user_id = @uid AND s.name = 'Kaufland';

INSERT INTO shopping_list (user_id, name, store_id, start_date, end_date, notes, created_at)
SELECT @uid, 'Weekend top-up', s.id, DATE_SUB(CURDATE(), INTERVAL 3 DAY), DATE_SUB(CURDATE(), INTERVAL 2 DAY),
       'Example list', DATE_SUB(NOW(), INTERVAL 3 DAY)
FROM store s WHERE s.user_id = @uid AND s.name = 'Lidl';

INSERT INTO shopping_list_item (list_id, ingredient_id, name, category, quantity, unit, packages, estimated_cost, available_in_store, checked)
SELECT l.id, i.id, i.name, i.category, x.qty, i.unit, CEIL(x.qty / i.package_size),
       ROUND(CEIL(x.qty / i.package_size) * i.price, 2), TRUE, x.checked
FROM (
              SELECT 'Last week''s basics' AS list, 'Milk' AS ingredient, 2000 AS qty, TRUE AS checked
    UNION ALL SELECT 'Last week''s basics', 'Eggs', 10, TRUE
    UNION ALL SELECT 'Last week''s basics', 'Basmati rice', 1000, TRUE
    UNION ALL SELECT 'Last week''s basics', 'Onion', 1000, FALSE
    UNION ALL SELECT 'Weekend top-up', 'Apples', 1000, FALSE
    UNION ALL SELECT 'Weekend top-up', 'Greek yogurt', 800, FALSE
    UNION ALL SELECT 'Weekend top-up', 'Chicken breast', 1000, TRUE
) x
JOIN shopping_list l ON l.name = x.list AND l.user_id = @uid
JOIN ingredient i    ON i.name = x.ingredient AND i.user_id = @uid;
