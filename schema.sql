CREATE DATABASE IF NOT EXISTS hospital_opd_db;
USE hospital_opd_db;

CREATE TABLE doctors (
    doctor_id INT AUTO_INCREMENT PRIMARY KEY,
    doctor_name VARCHAR(100) NOT NULL,
    specialization VARCHAR(100) NOT NULL,
    is_available BOOLEAN DEFAULT TRUE
);

CREATE TABLE patients (
    patient_id INT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(100) NOT NULL,
    age INT NOT NULL,
    phone VARCHAR(15) NOT NULL UNIQUE
);

CREATE TABLE appointments (
    appointment_id INT AUTO_INCREMENT PRIMARY KEY,
    patient_id INT NOT NULL,
    doctor_id INT NOT NULL,
    symptoms VARCHAR(255) NOT NULL,
    severity_level INT NOT NULL,
    status ENUM('WAITING', 'IN_CONSULTATION', 'COMPLETED') DEFAULT 'WAITING',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (patient_id) REFERENCES patients(patient_id) ON DELETE CASCADE,
    FOREIGN KEY (doctor_id) REFERENCES doctors(doctor_id) ON DELETE CASCADE
);

INSERT INTO doctors (doctor_name, specialization) VALUES
('Dr. Aarav Sharma', 'Emergency Medicine'),
('Dr. Priya Nair', 'General Physician'),
('Dr. Rohan Kulkarni', 'Cardiology');
