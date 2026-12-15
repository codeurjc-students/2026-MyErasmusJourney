INSERT INTO city_seq (next_val)
SELECT 1 FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM city_seq);

INSERT INTO comment_seq (next_val)
SELECT 1 FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM comment_seq);

INSERT INTO experience_seq (next_val)
SELECT 1 FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM experience_seq);

INSERT INTO experience_multimedia_seq (next_val)
SELECT 1 FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM experience_multimedia_seq);

INSERT INTO user_image_seq (next_val)
SELECT 1 FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM user_image_seq);

INSERT INTO user_info_seq (next_val)
SELECT 1 FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM user_info_seq);