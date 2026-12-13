# Write your MySQL query statement below
SELECT p.product_id as product_id, IFNULL(ROUND(SUM(u.units*p.price)/SUM(u.units),2),0) as average_price
FROM prices p
LEFT JOIN unitssold u
ON p.product_id = u.product_id
AND u.purchase_date >= p.start_date
AND u.purchase_date <= p.end_date
GROUP BY product_id;
