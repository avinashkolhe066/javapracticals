-- Create Employee Table
DROP TABLE IF EXISTS employee;

CREATE TABLE employee (
    id INT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    department VARCHAR(100),
    salary DOUBLE
);

-- Insert Sample Employee Records
INSERT INTO employee (id, name, department, salary) VALUES (101, 'John Smith', 'IT', 75000.00);
INSERT INTO employee (id, name, department, salary) VALUES (102, 'Jane Doe', 'HR', 65000.00);
INSERT INTO employee (id, name, department, salary) VALUES (103, 'Mike Johnson', 'Finance', 80000.00);
INSERT INTO employee (id, name, department, salary) VALUES (104, 'Sarah Williams', 'IT', 72000.00);
INSERT INTO employee (id, name, department, salary) VALUES (105, 'David Brown', 'Marketing', 68000.00);
