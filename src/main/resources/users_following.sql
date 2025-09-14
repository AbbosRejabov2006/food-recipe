-- User 2 is followed by User 1
INSERT INTO users_following (user_id, following_id)
VALUES (2, 1);

-- User 3 is followed by User 2
INSERT INTO users_following (user_id, following_id)
VALUES (3, 2);

-- User 1 is followed by Chef 1
INSERT INTO users_following (user_id, following_id)
VALUES (1, 3);

-- User 3 is followed by Chef 2
INSERT INTO users_following (user_id, following_id)
VALUES (3, 4);

-- Chef 2 is followed by User 3
INSERT INTO users_following (user_id, following_id)
VALUES (4, 5);
