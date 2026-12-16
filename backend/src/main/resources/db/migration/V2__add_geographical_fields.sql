
-- 1. Add geographical columns to city
ALTER TABLE city
    ADD COLUMN latitude DOUBLE NULL,
    ADD COLUMN longitude DOUBLE NULL;


-- 2. Populate existing cities with their coordinates
UPDATE city
SET
    latitude = CASE
        WHEN name = 'Copenhagen' AND country = 'Denmark' THEN 55.6867243
        WHEN name = 'Paris' AND country = 'France' THEN 48.8534951
        WHEN name = 'Rome' AND country = 'Italy' THEN 41.8933203
        WHEN name = 'Barcelona' AND country = 'Spain' THEN 41.3825802
        WHEN name = 'Berlin' AND country = 'Germany' THEN 52.5173885
        WHEN name = 'Amsterdam' AND country = 'Netherlands' THEN 52.3730796
        WHEN name = 'Lisbon' AND country = 'Portugal' THEN 38.7077507
        WHEN name = 'Prague' AND country = 'Czech Republic' THEN 50.0874654
        ELSE latitude
    END,
    longitude = CASE
        WHEN name = 'Copenhagen' AND country = 'Denmark' THEN 12.5700724
        WHEN name = 'Paris' AND country = 'France' THEN 2.3483915
        WHEN name = 'Rome' AND country = 'Italy' THEN 12.4829321
        WHEN name = 'Barcelona' AND country = 'Spain' THEN 2.177073
        WHEN name = 'Berlin' AND country = 'Germany' THEN 13.3951309
        WHEN name = 'Amsterdam' AND country = 'Netherlands' THEN 4.8924534
        WHEN name = 'Lisbon' AND country = 'Portugal' THEN -9.1365919
        WHEN name = 'Prague' AND country = 'Czech Republic' THEN 14.4212535
        ELSE longitude
    END
WHERE (name, country) IN (
    ('Copenhagen', 'Denmark'),
    ('Paris', 'France'),
    ('Rome', 'Italy'),
    ('Barcelona', 'Spain'),
    ('Berlin', 'Germany'),
    ('Amsterdam', 'Netherlands'),
    ('Lisbon', 'Portugal'),
    ('Prague', 'Czech Republic')
);


-- 3. Make city coordinates mandatory
ALTER TABLE city
    MODIFY COLUMN latitude DOUBLE NOT NULL,
    MODIFY COLUMN longitude DOUBLE NOT NULL;


-- 4. Add geographical columns to experience
ALTER TABLE experience
    ADD COLUMN location VARCHAR(255) NULL,
    ADD COLUMN latitude DOUBLE NULL,
    ADD COLUMN longitude DOUBLE NULL;
