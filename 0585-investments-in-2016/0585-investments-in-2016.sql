SELECT ROUND(SUM(i.tiv_2016), 2) AS tiv_2016
FROM Insurance i
WHERE EXISTS (
    SELECT 1
    FROM Insurance x
    WHERE x.tiv_2015 = i.tiv_2015
    AND x.pid <> i.pid
)
AND NOT EXISTS (
    SELECT 1
    FROM Insurance y
    WHERE y.lat = i.lat
    AND y.lon = i.lon
    AND y.pid <> i.pid
);