-- Database: StudentProfilesDB
-- NetBeans: Services > Databases > Java DB > Create Database
-- Username: app, Password: app

CREATE TABLE Profile (
    studentID    VARCHAR(20) NOT NULL PRIMARY KEY,
    name         VARCHAR(100),
    programme    VARCHAR(100),
    email        VARCHAR(100),
    hobbies      VARCHAR(255),
    introduction VARCHAR(500)
);

-- Sample data
INSERT INTO Profile (studentID, name, programme, email, hobbies, introduction)
VALUES ('2026000001', 'Sample Student', 'CS240', 'sample@example.com', 'Reading', 'This is a sample profile.');