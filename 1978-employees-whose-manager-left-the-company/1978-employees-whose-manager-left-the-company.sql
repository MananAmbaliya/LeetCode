# Write your MySQL query statement below
Select employee_id
From Employees
where salary < 30000 And manager_id not in (Select employee_id From Employees)
ORDER BY employee_id ASC;