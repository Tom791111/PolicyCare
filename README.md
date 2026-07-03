# 🛡️ PolicyCare－智慧保單管理系統

> **Java Swing｜MVC｜MySQL｜Insurance Management System**

![Java](https://img.shields.io/badge/Java-JDK11-orange)
![Swing](https://img.shields.io/badge/GUI-Java%20Swing-blue)
![MySQL](https://img.shields.io/badge/Database-MySQL-4479A1)
![Architecture](https://img.shields.io/badge/Architecture-MVC-success)
![License](https://img.shields.io/badge/License-MIT-green)

---

# 📖 專案介紹

**PolicyCare（智慧保單管理系統）** 是一套以 **Java Swing** 開發的桌面應用程式，採用 **MVC（Model–View–Controller）架構**，並結合 **MySQL** 資料庫，協助使用者集中管理各類保單資訊、理賠紀錄、繳費提醒及相關文件。

本系統提供完整的保單生命週期管理，從會員登入、保單建立、理賠申請、通知提醒，到管理者後台與報表分析，打造一站式保單管理平台。

---

# 🎯 專案特色

* 👤 使用者登入／註冊
* 🔐 OTP 驗證
* 📄 保單管理
* 💰 繳費管理
* ⏰ 到期提醒
* 📑 理賠申請
* 📷 保單照片管理
* 🧾 OCR 文件辨識
* 🔔 通知中心
* 📊 Dashboard 儀表板
* 📈 統計分析
* 🛠️ 管理者後台
* 💾 資料備份
* 🗄️ MySQL 資料庫
* 🏗️ MVC 三層式架構

---

# ✨ 系統功能

## 👤 使用者管理

提供：

* 會員註冊
* 使用者登入
* 忘記密碼
* OTP 驗證
* 個人資料管理
* 密碼修改

---

## 📄 保單管理

可管理：

* 新增保單
* 修改保單
* 查詢保單
* 刪除保單
* 保單明細

支援多種類型保單。

---

## 🛡️ 保單保障內容

管理：

* 保單類型
* 保障內容
* 保險公司
* 受益人資料

---

## 💰 繳費管理

提供：

* 保費紀錄
* 繳費提醒
* 繳費歷史
* 未繳查詢

---

## ⏰ 到期提醒

系統自動提醒：

* 保單到期
* 保費到期
* 保單更新

---

## 📑 理賠管理

建立：

* 理賠申請
* 理賠文件
* 理賠進度
* 理賠紀錄

---

## 📷 文件管理

支援：

* 保單照片
* 附件管理
* OCR 文件辨識

---

## 📊 Dashboard

統整：

* 保單數量
* 保費統計
* 到期提醒
* 通知資訊
* 保單摘要

---

## 🔔 通知中心

整合：

* 系統通知
* 保費提醒
* 保單到期提醒

---

## 🛠️ 管理者後台

管理：

* 使用者
* 保單
* 保險公司
* 類別
* 系統設定
* 系統日誌
* 報表

---

# 🏗️ 系統架構

本專案採用 MVC 設計模式。

```text
PolicyCare
│
├── Controller
├── Service
├── DAO
├── Model
├── Component
├── Util
├── Exception
└── MySQL Database
```

---

# 📂 專案結構

```text
src
│
├── controller
├── service
│   └── impl
├── dao
│   └── impl
├── model
├── component
├── util
└── exception
```

---

# 💻 使用技術

| 技術         | 說明          |
| ---------- | ----------- |
| Java       | JDK 11      |
| Java Swing | GUI 使用者介面   |
| MVC        | 系統架構        |
| JDBC       | MySQL 資料庫連線 |
| MySQL      | 關聯式資料庫      |
| Eclipse    | 開發工具        |
| Git        | 版本控制        |
| GitHub     | 專案管理        |

---

# 🗃️ 資料庫設計

主要資料表：

* User
* Policy
* Company
* PolicyType
* PolicyCoverage
* Beneficiary
* Payment
* PaymentRecord
* PaymentReminder
* ExpireReminder
* ClaimDocument
* Notification
* Dashboard
* Address
* Vehicle
* Property
* Agent
* OTPVerify
* SystemLog
* Report

---

# 🚀 執行方式

## 1️⃣ Clone 專案

```bash
git clone https://github.com/你的GitHub帳號/PolicyCare.git
```

---

## 2️⃣ 建立 MySQL 資料庫

```sql
CREATE DATABASE policycare;
```

---

## 3️⃣ 修改資料庫設定

請修改 `DBUtil.java` 中的資料庫連線資訊。

```properties
db.url=jdbc:mysql://localhost:3306/policycare
db.user=root
db.password=你的密碼
```

---

## 4️⃣ 執行專案

執行：

```text
Main.java
```

即可啟動系統。

---


# 🎥 系統展示

```markdown
## 系統操作影片

[▶ 點擊觀看展示影片](./media/PolicyCareDemo.mp4)
```

---

# 🔮 未來規劃

* AI 保單分析
* OCR 自動辨識保單內容
* 雲端同步
* Google Drive 備份
* LINE Notify 推播
* 行動版 Android App
* iOS App
* PDF 保單報表匯出
* 保單到期智慧分析
* 多人共享家庭保單管理

---

# 👨‍💻 作者

**甘少棠**

UI / UX Designer｜Java Developer

**PolicyCare－智慧保單管理系統**

---

# 📄 License

MIT License

Copyright © 2026 KST Studio

