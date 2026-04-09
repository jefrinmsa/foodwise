-- Create Database first
CREATE DATABASE IF NOT EXISTS food_waste_db;
USE food_waste_db;

-- Insert initial hostel
INSERT INTO hostels (name, location, capacity) VALUES ('Main Hostel', 'North Campus', 500);

-- Insert Users (Password is 'password' encoded using BCrypt for testing)
-- $2a$10$wY1twJw24991.fIrbqg4quP.0tD7Xf96/3.pY8e/yTzZTo4sTzWqi
INSERT INTO users (name, email, password, role, hostel_id) VALUES 
('Admin User', 'admin@hostel.com', '$2a$10$wY1twJw24991.fIrbqg4quP.0tD7Xf96/3.pY8e/yTzZTo4sTzWqi', 'ADMIN', 1),
('Kitchen Staff', 'kitchen@hostel.com', '$2a$10$wY1twJw24991.fIrbqg4quP.0tD7Xf96/3.pY8e/yTzZTo4sTzWqi', 'KITCHEN', 1),
('Super Admin', 'super@hostel.com', '$2a$10$wY1twJw24991.fIrbqg4quP.0tD7Xf96/3.pY8e/yTzZTo4sTzWqi', 'SUPER_ADMIN', 1);

-- Optionally add some students
INSERT INTO students (name, room_no, meal_plan, hostel_id) VALUES 
('John Doe', '101A', 'veg', 1),
('Jane Smith', '102B', 'non-veg', 1);
