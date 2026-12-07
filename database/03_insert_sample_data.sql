INSERT INTO domains VALUES (1,'M.Tech CSE','2026',120,'B.Tech or equivalent'),(2,'M.Tech ECE','2026',80,'B.Tech or equivalent'),(3,'iM.Tech CSE','2026',100,'10+2');
INSERT INTO courses VALUES
(101,'CS501','Database Management Systems','Relational databases and SQL',1,'Monsoon',NULL,4,80),
(102,'CS502','Machine Learning','Supervised and unsupervised learning',1,'Monsoon',NULL,4,80),
(103,'CS503','Enterprise Software Development','Enterprise application development',1,'Monsoon',NULL,3,70),
(104,'CS504','Algorithms','Algorithm design and analysis',1,'Monsoon',NULL,4,80),
(201,'EC501','Digital Signal Processing','Signals and systems',1,'Monsoon',NULL,4,60);
INSERT INTO course_domain VALUES (1,101,1),(2,102,1),(3,103,1),(4,104,1),(5,201,2),(6,101,3),(7,104,3);
INSERT INTO course_schedule VALUES
(1,101,'10:00-11:00','Monday','202','Academic Block'),(2,102,'11:00-12:00','Monday','301','Academic Block'),
(3,103,'14:00-15:00','Tuesday','105','Academic Block'),(4,104,'09:00-10:00','Wednesday','204','Academic Block'),(5,201,'10:00-11:00','Thursday','ECE-12','ECE Block');
INSERT INTO employees VALUES (501,'Ananya','Rao','ananya.rao@example.edu','Associate Professor'),(502,'Vikram','Shah','vikram.shah@example.edu','Assistant Professor'),(503,'Meera','Nair','meera.nair@example.edu','Assistant Professor'),(504,'Rahul','Iyer','rahul.iyer@example.edu','Professor');
INSERT INTO faculty_courses VALUES (1,501,101),(2,502,102),(3,503,103),(4,504,104),(5,502,201);
INSERT INTO students VALUES (1001,'MT2026001','Aarav','Sharma','aarav@example.edu'),(1002,'MT2026002','Diya','Menon','diya@example.edu'),(1003,'MT2026003','Ishaan','Reddy','ishaan@example.edu'),(1004,'MT2026004','Kavya','Patel','kavya@example.edu'),(1005,'MT2026005','Neel','Verma','neel@example.edu');
INSERT INTO student_courses VALUES (1,1001,101,NULL,NULL),(2,1002,101,NULL,NULL),(3,1003,101,NULL,NULL),(4,1001,102,NULL,NULL),(5,1004,102,NULL,NULL),(6,1002,103,NULL,NULL),(7,1005,104,NULL,NULL);
