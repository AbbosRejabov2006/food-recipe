-- User 1 follows User 2
INSERT INTO users_followers (user_id, followers_id)
VALUES (1, 2);

-- User 2 follows User 3
INSERT INTO users_followers (user_id, followers_id)
VALUES (2, 3);

-- Chef 1 follows User 1
INSERT INTO users_followers (user_id, followers_id)
VALUES (3, 1);

-- Chef 2 follows User 3
INSERT INTO users_followers (user_id, followers_id)
VALUES (4, 3);

-- User 3 follows Chef 2
INSERT INTO users_followers (user_id, followers_id)
VALUES (5, 4);
