SELECT employee_id,department_id
FROM (
SELECT employee_id,department_id,primary_flag,
COUNT(employee_id) OVER(partition BY employee_id) AS dept_cnt FROM Employee) AS emp_counts
WHERE primary_flag = 'Y' OR dept_cnt = 1
