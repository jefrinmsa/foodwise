INSERT INTO hostels (name, location, capacity) VALUES ('Main Hostel', 'North Campus', 500);

-- Insert Users (Password is {noop}password for testing)
INSERT INTO users (name, email, password, role, hostel_id) VALUES 
('Admin User', 'admin@hostel.com', '{noop}password', 'ADMIN', 1),
('Kitchen Staff', 'kitchen@hostel.com', '{noop}password', 'KITCHEN', 1),
('Super Admin', 'super@hostel.com', '{noop}password', 'SUPER_ADMIN', 1);

-- Optionally add some students
INSERT INTO students (name, room_no, meal_plan, hostel_id) VALUES 
('John Doe', '101A', 'veg', 1),
('Jane Smith', '102B', 'non-veg', 1);

-- Insert Sample Donation Partners
INSERT INTO donation_partners (name, type, email, phone, address) VALUES 
('Helping Hands NGO', 'NGO', 'contact@helpinghands.org', '9876543210', '123 Green Valley, North Campus'),
('Sunshine Old Age Home', 'OLD_AGE_HOME', 'manager@sunshinehome.org', '9876543211', '45 High Street, North Campus'),
('Hope Orphanage', 'ORPHANAGE', 'info@hopeorphanage.org', '9876543212', '10 West Side, North Campus');

