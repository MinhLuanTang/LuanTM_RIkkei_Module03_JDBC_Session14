CREATE DATABASE IF NOT EXISTS jdbcsession14
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE jdbcsession14;

CREATE TABLE IF NOT EXISTS students (
                                        id INT PRIMARY KEY AUTO_INCREMENT,
                                        name VARCHAR(100) NOT NULL,
                                        age INT NOT NULL
);

DROP PROCEDURE IF EXISTS add_students;
CREATE PROCEDURE add_students(
    IN in_name VARCHAR(100),
    IN in_age INT
)
BEGIN
    INSERT INTO students (name, age)
    VALUES (in_name, in_age);
END;

DROP PROCEDURE IF EXISTS update_student;
CREATE PROCEDURE update_student(
    IN in_id INT,
    IN in_name VARCHAR(100),
    IN in_age INT
)
BEGIN
    UPDATE students
    SET name = in_name,
        age = in_age
    WHERE id = in_id;
END;

DROP PROCEDURE IF EXISTS delete_students_by_age;
CREATE PROCEDURE delete_students_by_age(
    IN in_age INT
)
BEGIN
    DELETE FROM students
    WHERE age < in_age;
END;