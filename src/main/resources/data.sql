--------------category-------------------
INSERT INTO category (name) VALUES ('Vegetarian');
INSERT INTO category (name) VALUES ('Non-Vegetarian');
INSERT INTO category (name) VALUES ('Desserts');
INSERT INTO category (name) VALUES ('Beverages');
INSERT INTO category (name) VALUES ('Appetizers');
INSERT INTO category (name) VALUES ('Healthy');
INSERT INTO category (name) VALUES ('Fast Food');
INSERT INTO category (name) VALUES ('Seafood');
INSERT INTO category (name) VALUES ('Grilled');
INSERT INTO category (name) VALUES ('Vegan');

--------------------------------------------------


----------------users-----------------------------
INSERT INTO users (username, name, role, password)
VALUES ('user1', 'User One', 'USER', '$2a$10$7Qn37y/ZRGO0xA6m6A1ysOIfx7sQVW2rN28kT.5qLNj3zd6WslhTy');
INSERT INTO users (username, name, role, password)
VALUES ('user2', 'User Two', 'USER', '$2a$10$7Qn37y/ZRGO0xA6m6A1ysOIfx7sQVW2rN28kT.5qLNj3zd6WslhTy');

INSERT INTO users (username, name, role, password)
VALUES ('chef1', 'Chef One', 'CHEF', '$2a$10$7Qn37y/ZRGO0xA6m6A1ysOIfx7sQVW2rN28kT.5qLNj3zd6WslhTy');

INSERT INTO users (username, name, role, password)
VALUES ('chef2', 'Chef Two', 'CHEF', '$2a$10$7Qn37y/ZRGO0xA6m6A1ysOIfx7sQVW2rN28kT.5qLNj3zd6WslhTy');

INSERT INTO users (username, name, role, password)
VALUES ('user3', 'User Three', 'USER', '$2a$10$7Qn37y/ZRGO0xA6m6A1ysOIfx7sQVW2rN28kT.5qLNj3zd6WslhTy');

-------------------------------------------------------

---------------------------food------------------------------
-- Food 1
INSERT INTO food (rate,category_id, chef_user_id, created_at, id, description, image, name, preparation_time)
VALUES (0,1, 3, NOW(), 1, 'Delicious pasta with creamy sauce.', NULL, 'Creamy Pasta', 30);

-- Food 2
INSERT INTO food (rate,category_id, chef_user_id, created_at, id, description, image, name, preparation_time)
VALUES (0,2, 4, NOW(), 2, 'Spicy chicken curry with rice.', NULL, 'Chicken Curry', 45);

-- Food 3
INSERT INTO food (rate,category_id, chef_user_id, created_at, id, description, image, name, preparation_time)
VALUES (0,3, 3, NOW(), 3, 'A rich and flavorful beef stew.', NULL, 'Beef Stew', 60);

-- Food 4
INSERT INTO food (rate,category_id, chef_user_id, created_at, id, description, image, name, preparation_time)
VALUES (0,4, 3, NOW(), 4, 'Fresh and healthy vegetable salad.', NULL, 'Veggie Salad', 20);

-- Food 5
INSERT INTO food (rate,category_id, chef_user_id, created_at, id, description, image, name, preparation_time)
VALUES (0,5, 4, NOW(), 5, 'Grilled salmon with a tangy lemon sauce.', NULL, 'Grilled Salmon', 40);

---------------------------------------------------------------------

---------------------food_comments--------------------
-- Comments for Food 1 (Creamy Pasta)
INSERT INTO food_comments (food_id, user_id, comment)
VALUES
    (1, 1, 'This pasta is absolutely delicious!'),
    (1, 2, 'Loved the creamy texture and the garlic flavor.'),
    (1, 3, 'It was a bit too creamy for my taste, but still tasty.');

-- Comments for Food 2 (Chicken Curry)
INSERT INTO food_comments (food_id, user_id, comment)
VALUES
    (2, 4, 'The chicken was tender and the curry flavor was spot on!'),
    (2, 5, 'Perfect balance of spices, definitely making this again.');

-- Comments for Food 3 (Beef Stew)
INSERT INTO food_comments (food_id, user_id, comment)
VALUES
    (3, 1, 'The beef was so tender and the stew was rich in flavor.'),
    (3, 2, 'This stew is a great comfort food, especially on a cold day.');

-- Comments for Food 4 (Veggie Salad)
INSERT INTO food_comments (food_id, user_id, comment)
VALUES
    (4, 3, 'Light and refreshing! Perfect for a healthy meal.'),
    (4, 4, 'I loved the lemon dressing, it added a nice touch.');

-- Comments for Food 5 (Grilled Salmon)
INSERT INTO food_comments (food_id, user_id, comment)
VALUES
    (5, 1, 'Grilled perfectly, the lemon was a nice addition.'),
    (5, 2, 'The salmon was juicy and flavorful, I will definitely make this again.');
-------------------------------------------------------------------



-----------------food_ingrident-----------------------
-- Food Ingredients for Food 1 (Creamy Pasta)
INSERT INTO food_ingridents (food_id, ingrident, measurement)
VALUES
    (1, 'Pasta', '200g'),
    (1, 'Heavy Cream', '150ml'),
    (1, 'Parmesan Cheese', '50g'),
    (1, 'Garlic', '2 cloves'),
    (1, 'Olive Oil', '1 tbsp');

-- Food Ingredients for Food 2 (Chicken Curry)
INSERT INTO food_ingridents (food_id, ingrident, measurement)
VALUES
    (2, 'Chicken', '500g'),
    (2, 'Yogurt', '200g'),
    (2, 'Curry Powder', '2 tbsp'),
    (2, 'Onions', '2 medium'),
    (2, 'Garlic', '4 cloves'),
    (2, 'Ginger', '1-inch piece'),
    (2, 'Coconut Milk', '400ml');

-- Food Ingredients for Food 3 (Beef Stew)
INSERT INTO food_ingridents (food_id, ingrident, measurement)
VALUES
    (3, 'Beef', '600g'),
    (3, 'Carrots', '2 medium'),
    (3, 'Celery', '2 stalks'),
    (3, 'Onions', '1 large'),
    (3, 'Beef Broth', '500ml'),
    (3, 'Garlic', '3 cloves'),
    (3, 'Rosemary', '1 sprig');

-- Food Ingredients for Food 4 (Veggie Salad)
INSERT INTO food_ingridents (food_id, ingrident, measurement)
VALUES
    (4, 'Lettuce', '100g'),
    (4, 'Cucumber', '1 medium'),
    (4, 'Tomatoes', '2 medium'),
    (4, 'Carrots', '2 medium'),
    (4, 'Olive Oil', '2 tbsp'),
    (4, 'Lemon Juice', '1 tbsp'),
    (4, 'Salt', 'to taste'),
    (4, 'Pepper', 'to taste');

-- Food Ingredients for Food 5 (Grilled Salmon)
INSERT INTO food_ingridents (food_id, ingrident, measurement)
VALUES
    (5, 'Salmon Fillets', '2 pieces'),
    (5, 'Lemon', '1 medium'),
    (5, 'Garlic', '3 cloves'),
    (5, 'Olive Oil', '2 tbsp'),
    (5, 'Salt', 'to taste'),
    (5, 'Pepper', 'to taste');
------------------------------------------

----------------food_steps-------------------
-- Food Steps for Food 1 (Creamy Pasta)
INSERT INTO food_steps (food_id, step_number, step)
VALUES
    (1, 1, 'Boil pasta in salted water until al dente.'),
    (1, 2, 'In a separate pan, heat cream and add seasonings.'),
    (1, 3, 'Mix the cooked pasta with the creamy sauce.'),
    (1, 4, 'Garnish with parmesan cheese and serve.');

-- Food Steps for Food 2 (Chicken Curry)
INSERT INTO food_steps (food_id, step_number, step)
VALUES
    (2, 1, 'Marinate chicken with spices and yogurt.'),
    (2, 2, 'Cook onions, garlic, and ginger in oil until fragrant.'),
    (2, 3, 'Add chicken and cook until browned.'),
    (2, 4, 'Add curry sauce and simmer until chicken is tender.'),
    (2, 5, 'Serve with steamed rice.');

-- Food Steps for Food 3 (Beef Stew)
INSERT INTO food_steps (food_id, step_number, step)
VALUES
    (3, 1, 'Brown beef chunks in a pot.'),
    (3, 2, 'Add onions, carrots, and celery, cooking until softened.'),
    (3, 3, 'Pour in broth and seasonings, bring to a boil.'),
    (3, 4, 'Reduce heat and simmer for 1-2 hours until beef is tender.'),
    (3, 5, 'Serve with mashed potatoes or bread.');

-- Food Steps for Food 4 (Veggie Salad)
INSERT INTO food_steps (food_id, step_number, step)
VALUES
    (4, 1, 'Chop all vegetables into bite-sized pieces.'),
    (4, 2, 'Toss vegetables in a large bowl.'),
    (4, 3, 'Drizzle with olive oil, lemon juice, and season with salt and pepper.'),
    (4, 4, 'Gently toss to combine and serve fresh.');

-- Food Steps for Food 5 (Grilled Salmon)
INSERT INTO food_steps (food_id, step_number, step)
VALUES
    (5, 1, 'Season salmon fillets with salt, pepper, and lemon juice.'),
    (5, 2, 'Preheat grill to medium heat.'),
    (5, 3, 'Grill salmon fillets for 4-6 minutes per side, until fully cooked.'),
    (5, 4, 'Serve with tangy lemon sauce and steamed vegetables.');
-------------------------------------------------------------




ALTER SEQUENCE food_id_seq RESTART WITH 6;