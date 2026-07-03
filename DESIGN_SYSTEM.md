# PolicyCare Design System v4

本版建立 `component` 套件，讓所有手機版 JFrame 可以共用 UI 元件，避免每一頁重新手刻按鈕、卡片、導覽列造成版面跑掉。

## 手機尺寸

- JFrame：390 × 844
- Header：72px
- Bottom Navigation：72px
- 內容寬度：320px
- 左右留白：18px

## 新增元件

```text
src/main/java/component
├── PCButton.java
├── PCCard.java
├── PCTextField.java
├── PCComboBox.java
├── PCIcon.java
├── PCTopBar.java
├── PCBottomNavigation.java
├── PCCircleChart.java
├── PCSummaryCard.java
├── PCPolicyCard.java
└── PCNotificationCard.java
```

## 使用方式

### 按鈕

```java
JButton saveBtn = new PCButton("儲存", PCButton.Type.PRIMARY);
```

### 卡片

```java
JPanel card = new PCCard();
card.setBounds(24, 100, 342, 120);
```

### 輸入框

```java
JTextField nameField = new PCTextField("保單名稱");
```

### 下拉選單

```java
JComboBox<String> typeBox = new PCComboBox(new String[]{"壽險", "醫療險", "意外險"});
```

### 底部導覽列

```java
PCBottomNavigation nav = new PCBottomNavigation("首頁");
nav.setBounds(0, 744, UITheme.W, UITheme.NAV_H);
```

## 已修正相容性

`UITheme.java` 已補上以下方法，避免舊版 Frame 紅字：

```java
primaryButton(String text)
iconButton(String text)
textField(String placeholder)
comboBox(String[] items)
label(String text, int size, int style, Color color)
```

`BaseMobileFrame.java` 已改用新的 Design System 元件。

## 編譯測試

已使用 `javac` 檢查所有 Java 檔案可編譯。
