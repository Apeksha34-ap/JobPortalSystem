-- Company Data

INSERT INTO job (description, location, salary, title, company_id) VALUES
('Develop Spring Boot REST APIs','Pune','600000','Java Developer',3),
('Develop enterprise applications','Mumbai','700000','Backend Developer',4),
('Work on Salesforce platform','Pune','500000','Salesforce Developer',5),
('Create responsive web applications','Remote','450000','Frontend Developer',3),
('Maintain database and APIs','Mumbai','650000','Full Stack Developer',4);

INSERT INTO company (company_name, email, location, website) VALUES
('Infosys','hr@infosys.com','Pune','https://www.infosys.com'),
('TCS','hr@tcs.com','Mumbai','https://www.tcs.com'),
('Accenture','hr@accenture.com','Pune','https://www.accenture.com');


-- Job Data


-- User Data

INSERT INTO users (email, full_name, password, role) VALUES
('rahul@gmail.com','Rahul Patil',
'$2a$10$FSfcBTJ5AKNMACtE/mphwOm9lRytJoWzkEwbq2N.s4M8scTHuiT6y',
'JOB_SEEKER'),

('priya@gmail.com','Priya Sharma',
'$2a$10$FSfcBTJ5AKNMACtE/mphwOm9lRytJoWzkEwbq2N.s4M8scTHuiT6y',
'JOB_SEEKER');


-- Application Data

INSERT INTO application (status, job_id, user_id) VALUES
('APPLIED',1,1),
('APPLIED',2,1),
('APPLIED',3,2);