select (SELECT max(num)
FROM MyNumbers
GROUP BY num having (count(*)=1) order by max(num) desc limit 1) as num;

