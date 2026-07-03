# PolicyCare ER Model

```mermaid
erDiagram
    roles {
        INT id PK
        VARCHAR(50) role_name
        VARCHAR(255) description
    }
    users {
        INT id PK
        INT role_id FK
        VARCHAR(100) name
        VARCHAR(20) birthday
        VARCHAR(255) address
        VARCHAR(100) email
        VARCHAR(100) password
        VARCHAR(30) phone
        VARCHAR(20) status
        TIMESTAMP created_at
    }
    otp_verify {
        INT id PK
        INT user_id FK
        VARCHAR(30) phone
        VARCHAR(10) code
        DATETIME expired_at
        TINYINT verified
    }
    user_login_logs {
        INT id PK
        INT user_id FK
        DATETIME login_time
        VARCHAR(50) ip
        VARCHAR(100) device
    }
    insurance_companies {
        INT id PK
        VARCHAR(100) company_name
        VARCHAR(30) phone
        VARCHAR(255) website
    }
    policy_types {
        INT id PK
        VARCHAR(100) type_name
        VARCHAR(50) category
        VARCHAR(255) description
    }
    policies {
        INT id PK
        INT user_id FK
        INT company_id FK
        INT type_id FK
        VARCHAR(150) policy_name
        VARCHAR(100) policy_number
        VARCHAR(100) insured_name
        VARCHAR(100) holder_name
        DECIMAL coverage_amount
        DECIMAL annual_premium
        DATE start_date
        DATE end_date
        VARCHAR(30) status
        VARCHAR(500) photo_path
    }
    policy_coverages {
        INT id PK
        INT policy_id FK
        VARCHAR(100) coverage_name
        VARCHAR(50) coverage_type
        DECIMAL coverage_amount
        VARCHAR(255) note
    }
    policy_photos {
        INT id PK
        INT policy_id FK
        VARCHAR(500) file_path
        VARCHAR(255) photo_note
        TIMESTAMP created_at
    }
    policy_documents {
        INT id PK
        INT policy_id FK
        VARCHAR(500) file_path
        VARCHAR(30) file_type
        TIMESTAMP created_at
    }
    beneficiaries {
        INT id PK
        INT policy_id FK
        VARCHAR(100) name
        VARCHAR(50) relation
        DECIMAL percentage
    }
    payments {
        INT id PK
        INT policy_id FK
        VARCHAR(50) pay_type
        DECIMAL amount
        DATE due_date
        VARCHAR(30) status
    }
    payment_records {
        INT id PK
        INT payment_id FK
        DECIMAL paid_amount
        DATE paid_date
        VARCHAR(50) method
    }
    payment_reminders {
        INT id PK
        INT policy_id FK
        DATE remind_date
        VARCHAR(255) message
        TINYINT is_done
    }
    expire_reminders {
        INT id PK
        INT policy_id FK
        DATE remind_date
        VARCHAR(255) message
        TINYINT is_done
    }
    claims {
        INT id PK
        INT policy_id FK
        VARCHAR(100) claim_title
        DECIMAL claim_amount
        DATE claim_date
        VARCHAR(30) status
        VARCHAR(255) note
    }
    claim_documents {
        INT id PK
        INT claim_id FK
        VARCHAR(500) file_path
        VARCHAR(30) file_type
    }
    notifications {
        INT id PK
        INT user_id FK
        VARCHAR(100) title
        VARCHAR(500) content
        TINYINT is_read
        TIMESTAMP created_at
    }
    addresses {
        INT id PK
        INT user_id FK
        VARCHAR(50) city
        VARCHAR(50) district
        VARCHAR(255) address
    }
    vehicles {
        INT id PK
        INT user_id FK
        VARCHAR(30) plate_no
        VARCHAR(50) brand
        VARCHAR(50) model
        INT year_no
    }
    properties {
        INT id PK
        INT user_id FK
        VARCHAR(100) property_name
        VARCHAR(255) address
        VARCHAR(50) property_type
    }
    agents {
        INT id PK
        INT company_id FK
        VARCHAR(100) agent_name
        VARCHAR(30) phone
        VARCHAR(100) email
    }
    system_logs {
        INT id PK
        INT user_id FK
        VARCHAR(100) action
        VARCHAR(500) detail
        TIMESTAMP created_at
    }
    settings {
        INT id PK
        INT user_id FK
        VARCHAR(100) setting_key
        VARCHAR(255) setting_value
    }
    roles ||--o{ users : "id to role_id"
    users ||--o{ otp_verify : "id to user_id"
    users ||--o{ user_login_logs : "id to user_id"
    users ||--o{ policies : "id to user_id"
    insurance_companies ||--o{ policies : "id to company_id"
    policy_types ||--o{ policies : "id to type_id"
    policies ||--o{ policy_coverages : "id to policy_id"
    policies ||--o{ policy_photos : "id to policy_id"
    policies ||--o{ policy_documents : "id to policy_id"
    policies ||--o{ beneficiaries : "id to policy_id"
    policies ||--o{ payments : "id to policy_id"
    payments ||--o{ payment_records : "id to payment_id"
    policies ||--o{ payment_reminders : "id to policy_id"
    policies ||--o{ expire_reminders : "id to policy_id"
    policies ||--o{ claims : "id to policy_id"
    claims ||--o{ claim_documents : "id to claim_id"
    users ||--o{ notifications : "id to user_id"
    users ||--o{ addresses : "id to user_id"
    users ||--o{ vehicles : "id to user_id"
    users ||--o{ properties : "id to user_id"
    insurance_companies ||--o{ agents : "id to company_id"
    users ||--o{ system_logs : "id to user_id"
    users ||--o{ settings : "id to user_id"
```
