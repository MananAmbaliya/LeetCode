/* Write your T-SQL query statement below */
Select p.product_name,sum(o.unit) as unit
From Products as p
Join Orders as o
on p.product_id = o.product_id
WHERE o.order_date >= '2020-02-01' AND o.order_date < '2020-03-01'
GROUP BY p.product_id, p.product_name
HAVING SUM(o.unit) >= 100;
