/* Write your T-SQL query statement below */
Select patient_id,patient_name,conditions 
From Patients 
WHERE conditions LIKE '% DIAB1%' OR conditions LIKE 'DIAB1%';