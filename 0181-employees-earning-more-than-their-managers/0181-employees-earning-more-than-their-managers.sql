select e.name as Employee
from Employee e
join Employee m
 on e.managerid=m.Id
where  e.salary>m.salary;


-- Synced seamlessly with LeetHub Pro
-- Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
-- Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna