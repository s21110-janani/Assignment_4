CREATE DATABASE university_db;
USE university_db;

CREATE TABLE students (
    student_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    email VARCHAR(100) UNIQUE,
    password VARCHAR(100)
);

CREATE TABLE courses (
    course_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    instructor VARCHAR(100),
    credits INT
);

CREATE TABLE registrations (
    reg_id INT AUTO_INCREMENT PRIMARY KEY,
    student_id INT,
    course_id INT,
    date DATE,
    UNIQUE(student_id, course_id),
    FOREIGN KEY (student_id) REFERENCES students(student_id),
    FOREIGN KEY (course_id) REFERENCES courses(course_id)
);

INSERT INTO students (name, email, password) VALUES
('Kamal Perera', 'kamal@gmail.com', '1234'),
('Nimal Silva', 'nimal@gmail.com', '1234');

INSERT INTO courses (name, instructor, credits) VALUES
('Server Side Web Programming', 'Dr. Silva', 3),
('Database Systems', 'Dr. Perera', 2),
('Software Engineering', 'Dr. Fernando', 3);