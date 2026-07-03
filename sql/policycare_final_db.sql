
DROP DATABASE IF EXISTS policycare_db;
CREATE DATABASE policycare_db DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE policycare_db;

CREATE TABLE roles (id INT PRIMARY KEY AUTO_INCREMENT, role_name VARCHAR(50) NOT NULL, description VARCHAR(255));
CREATE TABLE users (id INT PRIMARY KEY AUTO_INCREMENT, role_id INT, name VARCHAR(100), birthday VARCHAR(20), address VARCHAR(255), email VARCHAR(100) UNIQUE, password VARCHAR(100), phone VARCHAR(30), status VARCHAR(20) DEFAULT 'ACTIVE', created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, FOREIGN KEY(role_id) REFERENCES roles(id));
CREATE TABLE otp_verify (id INT PRIMARY KEY AUTO_INCREMENT, user_id INT, phone VARCHAR(30), code VARCHAR(10), expired_at DATETIME, verified TINYINT DEFAULT 0, FOREIGN KEY(user_id) REFERENCES users(id));
CREATE TABLE user_login_logs (id INT PRIMARY KEY AUTO_INCREMENT, user_id INT, login_time DATETIME, ip VARCHAR(50), device VARCHAR(100), FOREIGN KEY(user_id) REFERENCES users(id));
CREATE TABLE insurance_companies (id INT PRIMARY KEY AUTO_INCREMENT, company_name VARCHAR(100), phone VARCHAR(30), website VARCHAR(255));
CREATE TABLE policy_types (id INT PRIMARY KEY AUTO_INCREMENT, type_name VARCHAR(100), category VARCHAR(50), description VARCHAR(255));
CREATE TABLE policies (id INT PRIMARY KEY AUTO_INCREMENT, user_id INT, company_id INT, type_id INT, policy_name VARCHAR(150), policy_number VARCHAR(100), insured_name VARCHAR(100), holder_name VARCHAR(100), coverage_amount DECIMAL(14,2), annual_premium DECIMAL(14,2), start_date DATE, end_date DATE, status VARCHAR(30), photo_path VARCHAR(500), FOREIGN KEY(user_id) REFERENCES users(id), FOREIGN KEY(company_id) REFERENCES insurance_companies(id), FOREIGN KEY(type_id) REFERENCES policy_types(id));
CREATE TABLE policy_coverages (id INT PRIMARY KEY AUTO_INCREMENT, policy_id INT, coverage_name VARCHAR(100), coverage_type VARCHAR(50), coverage_amount DECIMAL(14,2), note VARCHAR(255), FOREIGN KEY(policy_id) REFERENCES policies(id));
CREATE TABLE policy_photos (id INT PRIMARY KEY AUTO_INCREMENT, policy_id INT, file_path VARCHAR(500), photo_note VARCHAR(255), created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, FOREIGN KEY(policy_id) REFERENCES policies(id));
CREATE TABLE policy_documents (id INT PRIMARY KEY AUTO_INCREMENT, policy_id INT, file_path VARCHAR(500), file_type VARCHAR(30), created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, FOREIGN KEY(policy_id) REFERENCES policies(id));
CREATE TABLE beneficiaries (id INT PRIMARY KEY AUTO_INCREMENT, policy_id INT, name VARCHAR(100), relation VARCHAR(50), percentage DECIMAL(5,2), FOREIGN KEY(policy_id) REFERENCES policies(id));
CREATE TABLE payments (id INT PRIMARY KEY AUTO_INCREMENT, policy_id INT, pay_type VARCHAR(50), amount DECIMAL(14,2), due_date DATE, status VARCHAR(30), FOREIGN KEY(policy_id) REFERENCES policies(id));
CREATE TABLE payment_records (id INT PRIMARY KEY AUTO_INCREMENT, payment_id INT, paid_amount DECIMAL(14,2), paid_date DATE, method VARCHAR(50), FOREIGN KEY(payment_id) REFERENCES payments(id));
CREATE TABLE payment_reminders (id INT PRIMARY KEY AUTO_INCREMENT, policy_id INT, remind_date DATE, message VARCHAR(255), is_done TINYINT DEFAULT 0, FOREIGN KEY(policy_id) REFERENCES policies(id));
CREATE TABLE expire_reminders (id INT PRIMARY KEY AUTO_INCREMENT, policy_id INT, remind_date DATE, message VARCHAR(255), is_done TINYINT DEFAULT 0, FOREIGN KEY(policy_id) REFERENCES policies(id));
CREATE TABLE claims (id INT PRIMARY KEY AUTO_INCREMENT, policy_id INT, claim_title VARCHAR(100), claim_amount DECIMAL(14,2), claim_date DATE, status VARCHAR(30), note VARCHAR(255), FOREIGN KEY(policy_id) REFERENCES policies(id));
CREATE TABLE claim_documents (id INT PRIMARY KEY AUTO_INCREMENT, claim_id INT, file_path VARCHAR(500), file_type VARCHAR(30), FOREIGN KEY(claim_id) REFERENCES claims(id));
CREATE TABLE notifications (id INT PRIMARY KEY AUTO_INCREMENT, user_id INT, title VARCHAR(100), content VARCHAR(500), is_read TINYINT DEFAULT 0, created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, FOREIGN KEY(user_id) REFERENCES users(id));
CREATE TABLE addresses (id INT PRIMARY KEY AUTO_INCREMENT, user_id INT, city VARCHAR(50), district VARCHAR(50), address VARCHAR(255), FOREIGN KEY(user_id) REFERENCES users(id));
CREATE TABLE vehicles (id INT PRIMARY KEY AUTO_INCREMENT, user_id INT, plate_no VARCHAR(30), brand VARCHAR(50), model VARCHAR(50), year_no INT, FOREIGN KEY(user_id) REFERENCES users(id));
CREATE TABLE properties (id INT PRIMARY KEY AUTO_INCREMENT, user_id INT, property_name VARCHAR(100), address VARCHAR(255), property_type VARCHAR(50), FOREIGN KEY(user_id) REFERENCES users(id));
CREATE TABLE agents (id INT PRIMARY KEY AUTO_INCREMENT, company_id INT, agent_name VARCHAR(100), phone VARCHAR(30), email VARCHAR(100), FOREIGN KEY(company_id) REFERENCES insurance_companies(id));
CREATE TABLE system_logs (id INT PRIMARY KEY AUTO_INCREMENT, user_id INT, action VARCHAR(100), detail VARCHAR(500), created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, FOREIGN KEY(user_id) REFERENCES users(id));
CREATE TABLE settings (id INT PRIMARY KEY AUTO_INCREMENT, user_id INT, setting_key VARCHAR(100), setting_value VARCHAR(255), FOREIGN KEY(user_id) REFERENCES users(id));

INSERT INTO roles(role_name, description) VALUES ('ADMIN','管理員'),('USER','一般使用者');
INSERT INTO users(role_id,name,birthday,address,email,password,phone) VALUES (1,'管理員','1990-01-01','台北市信義區','admin@policycare.com','1234','0912345678');
INSERT INTO insurance_companies(company_name, phone, website) VALUES ('全球人壽','0800-000-001','https://example.com'),('台灣人壽','0800-000-002','https://example.com'),('富邦產險','0800-000-003','https://example.com');
INSERT INTO policy_types(type_name, category, description) VALUES ('壽險','壽險','身故保障'),('醫療險','健康險','住院醫療'),('意外險','意外險','意外事故'),('車險','產險','汽車保險'),('住宅火險','產險','住宅財產');
INSERT INTO policies(user_id,company_id,type_id,policy_name,policy_number,insured_name,holder_name,coverage_amount,annual_premium,start_date,end_date,status,photo_path) VALUES
(1,1,1,'終身壽險','DEMO1000','少棠','少棠',20000000,22800,'2024-01-01','2038-12-31','有效',''),
(1,2,2,'醫療險','DEMO1001','少棠','少棠',3000000,18600,'2024-05-21','2026-05-20','有效',''),
(1,3,4,'汽車保險','DEMO1002','少棠','少棠',1500000,28500,'2024-11-30','2025-11-30','有效','');
