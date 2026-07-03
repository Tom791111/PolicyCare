
# PolicyCare Final Edition

保單匯總整理與保障分析系統，定位為「畢業專題 + 求職作品集」版本。

## 開發環境
- JDK 11
- Eclipse Java SE + WindowBuilder
- Maven Project
- MySQL 8.0
- MVC + DAO Pattern + Service Layer

## 專案重點
- 手機尺寸 Swing UI：390 x 844
- 登入、手機驗證 OTP、首頁 Dashboard
- 保單 CRUD、保單照片匯入、保障分類分析
- 即將到期提醒、保費繳費提醒、通知中心
- 我的帳戶、後台入口、使用者管理、保險公司管理、險種管理
- Final Edition 擴充架構：50+ JFrame、20+ Model、20+ DAO、20+ MySQL Tables

## 匯入 Eclipse
1. File → Import
2. Maven → Existing Maven Projects
3. 選擇本專案資料夾
4. 等 Maven Dependencies 載入完成
5. 執行 `controller.Main`

## MySQL 建置
1. 開啟 MySQL Workbench
2. 執行 `sql/policycare_final_db.sql`
3. 修改 `src/main/resources/db.properties`

預設帳號：`admin@policycare.com`  
預設密碼：`1234`

## 主要資料表
roles, users, otp_verify, user_login_logs, insurance_companies, policy_types, policies, policy_coverages, policy_photos, policy_documents, beneficiaries, payments, payment_records, payment_reminders, expire_reminders, claims, claim_documents, notifications, addresses, vehicles, properties, agents, system_logs, settings

## 作品集說明
此版本保留可執行主介面 `AppFrame`，同時建立完整 Final Edition 分層架構，方便後續將每個 JFrame 與 DAO / Service / MySQL 功能逐步串接完成。


## v4 Design System 更新

本版新增 `component` 套件，建立 PolicyCare 專屬 Design System：

- PCButton
- PCCard
- PCTextField
- PCComboBox
- PCIcon
- PCTopBar
- PCBottomNavigation
- PCCircleChart
- PCSummaryCard
- PCPolicyCard
- PCNotificationCard

並已修正 `BaseMobileFrame.java` 與 `UITheme.java` 版本不一致導致的紅字問題。

詳細說明請看 `DESIGN_SYSTEM.md`。

## v4.1 更新
- 登入頁移除多餘手機驗證欄位，恢復為 Email + 密碼登入。
- 「註冊新帳號」按鈕已串接註冊頁。
- 註冊成功後會寫入 MySQL `users` 資料表，預設角色為一般使用者 `USER`。
- 修正 `users` 資料表使用 `role_id`，但 DAO 讀取 `role` 欄位造成登入錯誤的問題。

## v4.2 更新
- 登入首頁已恢復手機驗證碼欄位。
- 註冊新帳號欄位已增加：姓名、生日、地址、手機、Email、密碼。
- 註冊成功會寫入 users 資料表：name、birthday、address、phone、email、password。
- Demo 版手機驗證碼會直接顯示，正式版可改串簡訊 API。

## v4.3 Admin Functions Update

本版已強化後台管理功能：

- 後台管理首頁：六大管理入口可點擊
- 使用者管理：新增 / 搜尋 / 修改 / 刪除 / 匯出
- 保單管理：新增 / 搜尋 / 修改 / 刪除 / 匯出
- 保險公司管理：新增 / 搜尋 / 修改 / 刪除 / 匯出
- 險種管理：新增 / 搜尋 / 修改 / 刪除 / 匯出
- 理賠管理：新增 / 搜尋 / 修改 / 刪除 / 匯出
- 系統紀錄：查看紀錄、清除畫面紀錄、匯出紀錄
- 後台儀表板：可從統計卡片快速進入各管理頁

目前後台 CRUD 為 UI + 記憶體示範功能，方便畢業專題展示流程；後續可將 AdminCrudFrame 串接各 DAO / Service 寫入 MySQL。

## v4.4 功能修正版

本版修正使用者回報的「按鈕可點但沒有實際功能」問題：

- 我的帳戶：個人資料、變更密碼、通知設定、資料備份已改成可輸入與可操作頁面。
- 個人資料：可編輯姓名、生日、地址、手機、Email，並完成儲存提示。
- 變更密碼：新增目前密碼、新密碼、確認密碼驗證。
- 通知設定：新增到期提醒、繳費提醒、理賠通知開關與提醒天數選擇。
- 資料備份：可建立本機備份文字檔。
- 後台管理：使用者管理、保單管理、保險公司管理、險種管理、理賠管理、系統紀錄可進入管理頁。

