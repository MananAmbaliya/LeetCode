/* Write your T-SQL query statement below */
WITH friends AS (
    SELECT requester_id AS id
    FROM RequestAccepted

    UNION ALL

    SELECT accepter_id AS id
    FROM RequestAccepted
)

SELECT top 1 id, COUNT(*) AS num
FROM friends
GROUP BY id
ORDER BY num DESC
