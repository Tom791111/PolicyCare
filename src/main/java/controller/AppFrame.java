package controller;

import model.Policy;
import model.Summary;
import model.User;
import service.PolicyService;
import service.UserService;
import service.impl.PolicyServiceImpl;
import service.impl.UserServiceImpl;
import util.UITheme;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.io.File;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.Map;

public class AppFrame extends JFrame {
    private final CardLayout cards = new CardLayout();
    private final JPanel root = new JPanel(cards);
    private final PolicyService policyService = new PolicyServiceImpl();
    private final UserService userService = new UserServiceImpl();

    private User currentUser = new User(1, "少棠", "admin@policycare.com", "1234", "ADMIN");
    private JTextField loginEmail;
    private JTextField loginPwd;
    private JTextField phoneField;
    private JTextField verifyCodeField;
    private String currentVerifyCode = "123456";
    private JTextField regName;
    private JTextField regBirthday;
    private JTextField regAddress;
    private JTextField regPhone;
    private JTextField regEmail;
    private JTextField regPwd;
    private JTextField searchField;
    private JPanel homeBody;
    private JPanel listBody;
    private JPanel summaryBody;
    private JPanel profileBody;
    private JLabel selectedFileLabel;
    private String selectedPhoto;

    public AppFrame() {
        setTitle("PolicyCare Final Edition");
        root.setPreferredSize(new Dimension(UITheme.W, UITheme.H));
        root.setMinimumSize(new Dimension(UITheme.W, UITheme.H));
        fit(root, UITheme.W, UITheme.H);
        setResizable(false);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        root.setBackground(UITheme.BG);
        setContentPane(root);

        root.add(loginPanel(), "login");
        root.add(registerPanel(), "register");
        root.add(homePanel(), "home");
        root.add(listPanel(), "list");
        root.add(formPanel(null), "form");
        root.add(summaryPanel(), "summary");
        root.add(photoPanel(), "photo");
        root.add(profilePanel(), "profile");
        root.add(adminPanel(), "admin");
        root.add(policyCountPanel(), "policyCount");
        root.add(annualCoveragePanel(), "annualCoverage");
        root.add(expiringPanel(), "expiring");
        root.add(paymentReminderPanel(), "paymentReminder");
        root.add(reminderCenterPanel(), "reminderCenter");
        root.add(profileInfoPanel(), "profileInfo");
        root.add(changePasswordPanel(), "changePwd");
        root.add(notificationSettingPanel(), "notifySetting");
        root.add(backupPanel(), "backup");
        root.add(simpleInfoPanel("使用條款", "本系統為畢業專題展示用途，保單資料請自行確認正確性。", "我知道了"), "terms");
        root.add(simpleInfoPanel("關於我們", "PolicyCare 是保單匯總、保障分析與保單照片管理系統。", "返回我的帳戶"), "about");
        pack();
        setLocationRelativeTo(null);
        cards.show(root, "login");
    }

    private JPanel header(String title, boolean back) {
        JPanel h = new JPanel(new BorderLayout());
        h.setBackground(Color.WHITE);
        h.setPreferredSize(new Dimension(UITheme.W, UITheme.HEADER_H));
        h.setBorder(BorderFactory.createEmptyBorder(16, 14, 10, 14));

        JPanel leftBox = new JPanel(new BorderLayout());
        leftBox.setOpaque(false);
        leftBox.setPreferredSize(new Dimension(48, 44));
        if (back) {
            JButton b = UITheme.ghost("‹");
            b.setFont(UITheme.font(Font.BOLD, 32));
            b.setForeground(UITheme.TEXT);
            b.addActionListener(e -> go("home"));
            leftBox.add(b, BorderLayout.WEST);
        }
        h.add(leftBox, BorderLayout.WEST);

        JLabel t = UITheme.label(title, Font.BOLD, 18);
        t.setHorizontalAlignment(SwingConstants.CENTER);
        h.add(t, BorderLayout.CENTER);

        JPanel rightBox = new JPanel(new BorderLayout());
        rightBox.setOpaque(false);
        rightBox.setPreferredSize(new Dimension(48, 44));
        JLabel right = UITheme.icon("bell", UITheme.BLUE, 24);
        right.setHorizontalAlignment(SwingConstants.RIGHT);
        rightBox.add(right, BorderLayout.EAST);
        h.add(rightBox, BorderLayout.EAST);
        return h;
    }

    private JPanel bottom(String active) {
        JPanel nav = new JPanel(new GridLayout(1, 5));
        nav.setBackground(Color.WHITE);
        nav.setPreferredSize(new Dimension(UITheme.W, UITheme.NAV_H));
        nav.setBorder(BorderFactory.createEmptyBorder(8, 0, 8, 0));
        navItem(nav, "home", "首頁", active);
        navItem(nav, "policy", "保單", active);
        navItem(nav, "chart", "分析", active);
        navItem(nav, "camera", "拍照", active);
        navItem(nav, "user", "我的", active);
        return nav;
    }

    private void navItem(JPanel nav, String icon, String text, String active) {
        String target = icon.equals("policy") ? "list" : icon.equals("chart") ? "summary" : icon.equals("camera") ? "photo" : icon.equals("user") ? "profile" : "home";
        boolean isActive = target.equals(active);
        JButton b = new JButton(text, new UITheme.LineIcon(icon, isActive ? UITheme.BLUE : UITheme.MUTED, 22));
        b.setVerticalTextPosition(SwingConstants.BOTTOM);
        b.setHorizontalTextPosition(SwingConstants.CENTER);
        b.setFont(UITheme.font(Font.BOLD, 11));
        b.setForeground(isActive ? UITheme.BLUE : UITheme.MUTED);
        b.setBorder(null);
        b.setContentAreaFilled(false);
        b.setFocusPainted(false);
        b.addActionListener(e -> go(target));
        nav.add(b);
    }

    private void go(String name) {
        if ("home".equals(name)) refreshHome();
        if ("list".equals(name)) refreshList();
        if ("summary".equals(name)) refreshSummary();
        if ("profile".equals(name)) refreshProfile();
        if ("policyCount".equals(name)) refreshStaticPage(name);
        if ("annualCoverage".equals(name)) refreshStaticPage(name);
        if ("expiring".equals(name)) refreshStaticPage(name);
        if ("paymentReminder".equals(name)) refreshStaticPage(name);
        if ("reminderCenter".equals(name)) refreshStaticPage(name);
        cards.show(root, name);
    }


    private <T extends JComponent> T fit(T c, int w, int h) {
        Dimension d = new Dimension(w, h);
        c.setPreferredSize(d);
        c.setMinimumSize(d);
        c.setMaximumSize(d);
        c.setAlignmentX(Component.CENTER_ALIGNMENT);
        return c;
    }

    private JLabel leftTitle(String text) {
        JLabel l = sectionTitle(text);
        l.setAlignmentX(Component.CENTER_ALIGNMENT);
        l.setHorizontalAlignment(SwingConstants.LEFT);
        fit(l, UITheme.CONTENT_W, 28);
        return l;
    }

    private JPanel loginPanel() {
        JPanel p = UITheme.page();
        JPanel body = UITheme.content();
        p.add(UITheme.scroll(body), BorderLayout.CENTER);

        body.add(Box.createVerticalStrut(28));
        JLabel shield = UITheme.icon("shield", UITheme.BLUE, 56);
        shield.setAlignmentX(Component.CENTER_ALIGNMENT);
        body.add(shield);

        JLabel title = UITheme.label("PolicyCare", Font.BOLD, 30);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        body.add(title);
        JLabel sub = UITheme.label("保單匯總管理系統", Font.PLAIN, 15);
        sub.setForeground(UITheme.MUTED);
        sub.setAlignmentX(Component.CENTER_ALIGNMENT);
        body.add(sub);

        body.add(Box.createVerticalStrut(26));
        JLabel welcome = UITheme.label("歡迎回來！", Font.BOLD, 20);
        welcome.setAlignmentX(Component.CENTER_ALIGNMENT);
        body.add(welcome);
        JLabel hint = UITheme.label("請登入您的帳號，並完成手機驗證", Font.PLAIN, 13);
        hint.setForeground(UITheme.MUTED);
        hint.setAlignmentX(Component.CENTER_ALIGNMENT);
        body.add(hint);
        body.add(Box.createVerticalStrut(22));

        loginEmail = UITheme.input("Email");
        loginEmail.setText("admin@policycare.com");
        body.add(fieldBlock("Email", loginEmail));
        body.add(Box.createVerticalStrut(10));

        loginPwd = UITheme.input("密碼");
        loginPwd.setText("1234");
        body.add(fieldBlock("密碼", loginPwd));
        body.add(Box.createVerticalStrut(10));

        phoneField = UITheme.input("手機號碼");
        phoneField.setText("0912345678");
        body.add(fieldBlock("手機號碼", phoneField));
        body.add(Box.createVerticalStrut(10));

        JPanel otpBlock = new JPanel();
        otpBlock.setOpaque(false);
        otpBlock.setLayout(new BoxLayout(otpBlock, BoxLayout.Y_AXIS));
        fit(otpBlock, UITheme.INPUT_W, 76);
        JLabel otpLabel = UITheme.label("手機驗證碼", Font.BOLD, 12);
        otpLabel.setForeground(UITheme.MUTED);
        fit(otpLabel, UITheme.INPUT_W, 20);
        otpBlock.add(otpLabel);
        JPanel otpRow = new JPanel(new BorderLayout(8, 0));
        otpRow.setOpaque(false);
        fit(otpRow, UITheme.INPUT_W, 48);
        verifyCodeField = UITheme.input("請輸入驗證碼");
        verifyCodeField.setPreferredSize(new Dimension(220, 46));
        JButton getCode = UITheme.outline("取得");
        getCode.setPreferredSize(new Dimension(92, 46));
        getCode.addActionListener(e -> sendOtpCode());
        otpRow.add(verifyCodeField, BorderLayout.CENTER);
        otpRow.add(getCode, BorderLayout.EAST);
        otpBlock.add(otpRow);
        body.add(otpBlock);

        JPanel remember = new JPanel(new BorderLayout());
        remember.setOpaque(false);
        fit(remember, UITheme.INPUT_W, 30);
        JCheckBox cb = new JCheckBox("記住我");
        cb.setOpaque(false);
        cb.setSelected(true);
        cb.setFont(UITheme.font(Font.PLAIN, 12));
        remember.add(cb, BorderLayout.WEST);
        JLabel forget = UITheme.label("忘記密碼？", Font.BOLD, 12);
        forget.setForeground(UITheme.BLUE);
        remember.add(forget, BorderLayout.EAST);
        body.add(remember);

        body.add(Box.createVerticalStrut(14));
        JButton login = UITheme.btn("登入");
        fit(login, UITheme.INPUT_W, 50);
        login.addActionListener(e -> doLogin());
        body.add(login);
        body.add(Box.createVerticalStrut(14));
        JLabel or = UITheme.label("或", Font.PLAIN, 12);
        or.setForeground(UITheme.MUTED);
        or.setAlignmentX(Component.CENTER_ALIGNMENT);
        body.add(or);
        body.add(Box.createVerticalStrut(14));
        JButton register = UITheme.outline("註冊新帳號");
        fit(register, UITheme.INPUT_W, 48);
        register.addActionListener(e -> go("register"));
        body.add(register);

        body.add(Box.createVerticalStrut(22));
        JLabel demo = UITheme.label("Demo：admin@policycare.com / 1234 / 驗證碼 123456", Font.PLAIN, 12);
        demo.setForeground(UITheme.MUTED);
        demo.setAlignmentX(Component.CENTER_ALIGNMENT);
        body.add(demo);
        return p;
    }

    private JPanel registerPanel() {
        JPanel p = UITheme.page();
        p.add(header("註冊新帳號", true), BorderLayout.NORTH);
        JPanel body = UITheme.content();
        p.add(UITheme.scroll(body), BorderLayout.CENTER);

        body.add(Box.createVerticalStrut(14));
        JLabel shield = UITheme.icon("user", UITheme.BLUE, 48);
        shield.setAlignmentX(Component.CENTER_ALIGNMENT);
        body.add(shield);
        body.add(Box.createVerticalStrut(12));

        JLabel title = UITheme.label("建立您的 PolicyCare 帳號", Font.BOLD, 18);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        body.add(title);
        JLabel hint = UITheme.label("註冊後即可新增保單、管理保障與提醒", Font.PLAIN, 12);
        hint.setForeground(UITheme.MUTED);
        hint.setAlignmentX(Component.CENTER_ALIGNMENT);
        body.add(hint);
        body.add(Box.createVerticalStrut(18));

        regName = UITheme.input("請輸入姓名");
        body.add(fieldBlock("姓名", regName));
        body.add(Box.createVerticalStrut(10));

        regBirthday = UITheme.input("例如：1990-01-01");
        body.add(fieldBlock("生日", regBirthday));
        body.add(Box.createVerticalStrut(10));

        regAddress = UITheme.input("請輸入地址");
        body.add(fieldBlock("地址", regAddress));
        body.add(Box.createVerticalStrut(10));

        regPhone = UITheme.input("請輸入手機號碼");
        body.add(fieldBlock("手機", regPhone));
        body.add(Box.createVerticalStrut(10));

        regEmail = UITheme.input("請輸入 Email");
        body.add(fieldBlock("Email", regEmail));
        body.add(Box.createVerticalStrut(10));

        regPwd = UITheme.input("請輸入密碼");
        body.add(fieldBlock("密碼", regPwd));
        body.add(Box.createVerticalStrut(18));

        JButton create = UITheme.btn("建立帳號");
        fit(create, UITheme.INPUT_W, 50);
        create.addActionListener(e -> doRegister());
        body.add(create);
        body.add(Box.createVerticalStrut(16));

        JButton backLogin = UITheme.outline("返回登入");
        fit(backLogin, UITheme.INPUT_W, 48);
        backLogin.addActionListener(e -> go("login"));
        body.add(backLogin);
        body.add(Box.createVerticalStrut(20));

        return p;
    }

    private JPanel fieldBlock(String title, JTextField field) {
        JPanel block = new JPanel();
        block.setOpaque(false);
        block.setLayout(new BoxLayout(block, BoxLayout.Y_AXIS));
        fit(block, UITheme.INPUT_W, 68);
        JLabel label = UITheme.label(title, Font.BOLD, 12);
        label.setForeground(UITheme.MUTED);
        fit(label, UITheme.INPUT_W, 20);
        block.add(label);
        fit(field, UITheme.INPUT_W, 46);
        block.add(field);
        return block;
    }

    private void sendOtpCode() {
        String phone = phoneField == null ? "" : phoneField.getText().trim();
        if (phone.isEmpty()) {
            JOptionPane.showMessageDialog(this, "請先輸入手機號碼");
            return;
        }
        currentVerifyCode = String.valueOf(100000 + new java.util.Random().nextInt(900000));
        verifyCodeField.setText(currentVerifyCode);
        JOptionPane.showMessageDialog(this, "已產生手機驗證碼：" + currentVerifyCode + "\nDemo 版會直接顯示驗證碼，正式版可串接簡訊 API。");
    }

    private void doLogin() {
        String email = loginEmail.getText().trim();
        String password = loginPwd.getText().trim();
        String phone = phoneField == null ? "" : phoneField.getText().trim();
        String code = verifyCodeField == null ? "" : verifyCodeField.getText().trim();
        if (email.isEmpty() || password.isEmpty() || phone.isEmpty() || code.isEmpty()) {
            JOptionPane.showMessageDialog(this, "請輸入 Email、密碼、手機號碼與驗證碼");
            return;
        }
        if (!code.equals(currentVerifyCode)) {
            JOptionPane.showMessageDialog(this, "手機驗證碼錯誤，請重新取得驗證碼");
            return;
        }
        try {
            User u = userService.login(email, password);
            if (u != null) {
                currentUser = u;
                go("home");
            } else {
                JOptionPane.showMessageDialog(this, "帳號或密碼錯誤");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "登入時發生錯誤：" + ex.getMessage());
        }
    }

    private void doRegister() {
        String name = regName.getText().trim();
        String birthday = regBirthday.getText().trim();
        String address = regAddress.getText().trim();
        String phone = regPhone.getText().trim();
        String email = regEmail.getText().trim();
        String pwd = regPwd.getText().trim();

        if (name.isEmpty() || birthday.isEmpty() || address.isEmpty() || phone.isEmpty() || email.isEmpty() || pwd.isEmpty()) {
            JOptionPane.showMessageDialog(this, "請完整填寫姓名、生日、地址、手機、Email、密碼");
            return;
        }
        if (!email.contains("@")) {
            JOptionPane.showMessageDialog(this, "請輸入正確 Email 格式");
            return;
        }
        if (pwd.length() < 4) {
            JOptionPane.showMessageDialog(this, "密碼至少 4 碼");
            return;
        }

        try {
            User newUser = new User(0, name, email, pwd, "USER", birthday, address, phone);
            userService.register(newUser);
            JOptionPane.showMessageDialog(this, "註冊成功，請使用新帳號登入");
            loginEmail.setText(email);
            loginPwd.setText("");
            phoneField.setText(phone);
            verifyCodeField.setText("");
            regName.setText("");
            regBirthday.setText("");
            regAddress.setText("");
            regPhone.setText("");
            regEmail.setText("");
            regPwd.setText("");
            go("login");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "註冊失敗，請確認 Email 是否重複或資料庫是否已建立：" + ex.getMessage());
        }
    }

    private JPanel homePanel() {
        JPanel p = UITheme.page();
        homeBody = UITheme.content();
        p.add(UITheme.scroll(homeBody), BorderLayout.CENTER);
        p.add(bottom("home"), BorderLayout.SOUTH);
        return p;
    }

    private void refreshHome() {
        homeBody.removeAll();
        Summary s = safeSummary();

        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);
        fit(top, UITheme.CONTENT_W, 58);
        JPanel texts = new JPanel();
        texts.setOpaque(false);
        texts.setLayout(new BoxLayout(texts, BoxLayout.Y_AXIS));
        texts.add(UITheme.label("嗨！" + currentUser.getName() + " 👋", Font.BOLD, 22));
        JLabel sub = UITheme.label("這是您的保單總覽", Font.PLAIN, 13);
        sub.setForeground(UITheme.MUTED);
        texts.add(sub);
        top.add(texts, BorderLayout.WEST);
        JButton bellBtn = UITheme.ghost("");
        bellBtn.setIcon(new UITheme.LineIcon("bell", UITheme.BLUE, 28));
        bellBtn.addActionListener(e -> go("reminderCenter"));
        top.add(bellBtn, BorderLayout.EAST);
        homeBody.add(top);
        homeBody.add(Box.createVerticalStrut(18));

        JPanel hero = new UITheme.RoundedPanel(24, UITheme.BLUE);
        hero.setLayout(new BorderLayout());
        hero.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));
        fit(hero, UITheme.CONTENT_W, 126);
        JLabel amount = new JLabel("<html><font color='white'>總保障金額 (NTD)</font><br><font size='7' color='white'>" + wan(s.totalCoverage) + " 萬</font></html>");
        amount.setFont(UITheme.font(Font.BOLD, 17));
        hero.add(amount, BorderLayout.WEST);
        hero.add(UITheme.icon("shield", new Color(180, 205, 255), 58), BorderLayout.EAST);
        homeBody.add(hero);
        homeBody.add(Box.createVerticalStrut(14));

        JPanel grid = new JPanel(new GridLayout(2, 2, 12, 12));
        grid.setOpaque(false);
        fit(grid, UITheme.CONTENT_W, 170);
        grid.add(statCardButton("保單張數", s.policyCount + " 張", "policy", UITheme.BLUE, "policyCount"));
        grid.add(statCardButton("全年總保障", wan(s.totalCoverage) + " 萬", "chart", UITheme.TEXT, "annualCoverage"));
        grid.add(statCardButton("即將到期", s.expiringSoon + " 張", "bell", UITheme.ORANGE, "expiring"));
        grid.add(statCardButton("代繳提醒", "3 筆", "bell", UITheme.RED, "paymentReminder"));
        homeBody.add(grid);
        homeBody.add(Box.createVerticalStrut(18));

        homeBody.add(leftTitle("快速功能"));
        JPanel quick = new JPanel(new GridLayout(1, 4, 10, 10));
        quick.setOpaque(false);
        fit(quick, UITheme.CONTENT_W, 86);
        quick.add(quickButton("plus", "新增", "form"));
        quick.add(quickButton("camera", "拍照", "photo"));
        quick.add(quickButton("chart", "分析", "summary"));
        quick.add(quickButton("policy", "保單", "list"));
        homeBody.add(quick);
        homeBody.add(Box.createVerticalStrut(18));

        homeBody.add(leftTitle("保障分析"));
        JPanel analysis = UITheme.card();
        fit(analysis, UITheme.CONTENT_W, 140);
        analysis.setLayout(new FlowLayout(FlowLayout.CENTER, 12, 8));
        analysis.add(new DonutPanel(s.coverageByType));
        analysis.add(legendPanel(s.coverageByType));
        homeBody.add(analysis);

        homeBody.revalidate();
        homeBody.repaint();
    }

    private JLabel sectionTitle(String text) {
        JLabel l = UITheme.label(text, Font.BOLD, 17);
        l.setAlignmentX(Component.LEFT_ALIGNMENT);
        return l;
    }
    private JLabel centerTitle(String text) {
        JLabel l = UITheme.label(text, Font.BOLD, 17);
        l.setHorizontalAlignment(SwingConstants.CENTER);
        l.setAlignmentX(Component.CENTER_ALIGNMENT);
        fit(l, UITheme.CONTENT_W, 28);
        return l;
    }


    private JPanel statCard(String title, String value, String icon, Color color) {
        JPanel c = UITheme.card();
        c.setLayout(new BorderLayout());
        c.add(UITheme.icon(icon, color, 24), BorderLayout.WEST);
        JLabel t = new JLabel("<html><span style='color:#788296;font-size:10px'>" + title + "</span><br><b>" + value + "</b></html>");
        t.setFont(UITheme.font(Font.BOLD, 16));
        t.setForeground(UITheme.TEXT);
        c.add(t, BorderLayout.CENTER);
        return c;
    }

    private JButton statCardButton(String title, String value, String icon, Color color, String target) {
        JButton b = new JButton();
        b.setLayout(new BorderLayout(8, 0));
        b.setBackground(Color.WHITE);
        b.setFocusPainted(false);
        b.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(UITheme.LINE, 1, true), BorderFactory.createEmptyBorder(12, 12, 12, 12)));
        b.add(UITheme.icon(icon, color, 24), BorderLayout.WEST);
        JLabel t = new JLabel("<html><span style='color:#788296;font-size:10px'>" + title + "</span><br><b>" + value + "</b></html>");
        t.setFont(UITheme.font(Font.BOLD, 15));
        t.setForeground(UITheme.TEXT);
        b.add(t, BorderLayout.CENTER);
        b.addActionListener(e -> go(target));
        return b;
    }

    private JButton quickButton(String icon, String label, String target) {
        JButton b = new JButton(label, new UITheme.LineIcon(icon, UITheme.BLUE, 25));
        b.setVerticalTextPosition(SwingConstants.BOTTOM);
        b.setHorizontalTextPosition(SwingConstants.CENTER);
        b.setFont(UITheme.font(Font.BOLD, 12));
        b.setForeground(UITheme.BLUE);
        b.setBackground(Color.WHITE);
        b.setFocusPainted(false);
        b.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(UITheme.LINE, 1, true), BorderFactory.createEmptyBorder(8, 4, 8, 4)));
        b.addActionListener(e -> {
            if ("form".equals(target)) root.add(formPanel(null), "form");
            go(target);
        });
        return b;
    }

    private JPanel listPanel() {
        JPanel p = UITheme.page();
        p.add(header("我的保單", true), BorderLayout.NORTH);
        JPanel wrap = UITheme.content();
        JPanel search = new JPanel(new BorderLayout(8, 0));
        search.setOpaque(false);
        fit(search, UITheme.CONTENT_W, 48);
        search.setAlignmentX(Component.CENTER_ALIGNMENT);
        searchField = UITheme.input("搜尋保單名稱 / 保險公司");
        search.add(searchField, BorderLayout.CENTER);
        JButton add = UITheme.btn("＋");
        add.setPreferredSize(new Dimension(52, 46));
        add.addActionListener(e -> { root.add(formPanel(null), "form"); go("form"); });
        search.add(add, BorderLayout.EAST);
        wrap.add(search);
        wrap.add(Box.createVerticalStrut(14));

        JPanel tabs = new JPanel(new GridLayout(1, 3, 8, 8));
        tabs.setOpaque(false);
        fit(tabs, UITheme.CONTENT_W, 36);
        tabs.setAlignmentX(Component.CENTER_ALIGNMENT);
        tabs.add(tab("全部", true));
        tabs.add(tab("有效", false));
        tabs.add(tab("失效", false));
        wrap.add(tabs);
        wrap.add(Box.createVerticalStrut(14));

        listBody = new JPanel();
        listBody.setLayout(new BoxLayout(listBody, BoxLayout.Y_AXIS));
        listBody.setBackground(UITheme.BG);
        listBody.setAlignmentX(Component.CENTER_ALIGNMENT);
        wrap.add(listBody);

        p.add(UITheme.scroll(wrap), BorderLayout.CENTER);
        p.add(bottom("list"), BorderLayout.SOUTH);
        return p;
    }

    private JButton tab(String text, boolean active) {
        JButton b = UITheme.ghost(text);
        b.setForeground(active ? UITheme.BLUE : UITheme.MUTED);
        b.setBorder(BorderFactory.createMatteBorder(0, 0, active ? 2 : 1, 0, active ? UITheme.BLUE : UITheme.LINE));
        return b;
    }

    private void refreshList() {
        if (listBody == null) return;
        listBody.removeAll();
        java.util.List<Policy> list;
        try {
            list = policyService.search(searchField == null ? "" : searchField.getText());
        } catch (Exception ex) {
            list = java.util.Collections.emptyList();
        }
        if (list.isEmpty()) {
            JPanel empty = UITheme.softCard();
            fit(empty, UITheme.CONTENT_W, 120);
            empty.add(UITheme.label("目前尚無保單資料，請新增第一張保單。", Font.BOLD, 14), BorderLayout.CENTER);
            listBody.add(empty);
        }
        for (Policy pol : list) {
            listBody.add(policyCard(pol));
            listBody.add(Box.createVerticalStrut(12));
        }
        listBody.revalidate();
        listBody.repaint();
    }

    private JPanel policyCard(Policy pol) {
        JPanel card = UITheme.card();
        fit(card, UITheme.CONTENT_W, 130);
        card.setLayout(new BorderLayout(12, 0));
        card.add(UITheme.icon("shield", UITheme.BLUE, 34), BorderLayout.WEST);

        String end = pol.getEndDate() == null ? "-" : pol.getEndDate().toString();
        JLabel info = new JLabel("<html><b>" + nz(pol.getCompanyName()) + "</b>　<span style='color:#35A853'>有效</span><br>" +
                nz(pol.getPolicyName()) + "｜" + nz(pol.getPolicyType()) + "<br><span style='color:#788296'>保單號碼：</span>" + nz(pol.getPolicyNumber()) +
                "<br><b>" + wan(pol.getCoverageAmount()) + " 萬</b>　<span style='color:#788296'>到期 " + end + "</span></html>");
        info.setFont(UITheme.font(Font.PLAIN, 13));
        card.add(info, BorderLayout.CENTER);

        JButton view = UITheme.ghost("›");
        view.setFont(UITheme.font(Font.BOLD, 26));
        view.setForeground(UITheme.BLUE);
        view.addActionListener(e -> { root.add(formPanel(pol), "form"); cards.show(root, "form"); });
        card.add(view, BorderLayout.EAST);
        return card;
    }

    private JPanel formPanel(Policy existing) {
        JPanel p = UITheme.page();
        p.add(header(existing == null ? "新增保單" : "編輯保單", true), BorderLayout.NORTH);
        JPanel body = UITheme.content();

        String[] labels = {"保險公司*", "保單名稱*", "保單號碼*", "險種分類*", "被保險人*", "要保人", "保障金額(NTD)", "年繳保費(NTD)", "到期日(yyyy-mm-dd)"};
        JTextField[] fs = new JTextField[labels.length];
        for (int i = 0; i < labels.length; i++) {
            JLabel l = UITheme.label(labels[i], Font.BOLD, 12);
            l.setAlignmentX(Component.LEFT_ALIGNMENT);
            body.add(l);
            body.add(Box.createVerticalStrut(6));
            fs[i] = UITheme.input(labels[i]);
            body.add(fs[i]);
            body.add(Box.createVerticalStrut(12));
        }
        if (existing != null) fillForm(existing, fs);

        JButton photo = UITheme.outline("選擇保單照片 / PDF");
        fit(photo, UITheme.INPUT_W, 46);
        photo.addActionListener(e -> choosePhoto());
        body.add(photo);
        body.add(Box.createVerticalStrut(10));
        selectedFileLabel = UITheme.label(selectedPhoto == null ? "尚未選擇檔案" : selectedPhoto, Font.PLAIN, 12);
        selectedFileLabel.setForeground(UITheme.MUTED);
        selectedFileLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        body.add(selectedFileLabel);
        body.add(Box.createVerticalStrut(18));

        JButton save = UITheme.btn("儲存保單");
        fit(save, UITheme.INPUT_W, 50);
        save.addActionListener(e -> savePolicy(existing, fs));
        body.add(save);
        body.add(Box.createVerticalStrut(12));

        if (existing != null) {
            JButton del = UITheme.outline("刪除保單");
            del.setForeground(UITheme.RED);
            fit(del, UITheme.INPUT_W, 48);
            del.addActionListener(e -> deletePolicy(existing));
            body.add(del);
        }

        p.add(UITheme.scroll(body), BorderLayout.CENTER);
        return p;
    }

    private void fillForm(Policy p, JTextField[] fs) {
        String[] values = {
                nz(p.getCompanyName()), nz(p.getPolicyName()), nz(p.getPolicyNumber()), nz(p.getPolicyType()),
                nz(p.getInsuredName()), nz(p.getHolderName()), p.getCoverageAmount().toPlainString(),
                p.getAnnualPremium().toPlainString(), p.getEndDate() == null ? "" : p.getEndDate().toString()
        };
        for (int i = 0; i < values.length; i++) fs[i].setText(values[i]);
        selectedPhoto = p.getPhotoPath();
    }

    private void savePolicy(Policy existing, JTextField[] fs) {
        try {
            Policy x = existing == null ? new Policy() : existing;
            x.setCompanyName(fs[0].getText());
            x.setPolicyName(fs[1].getText());
            x.setPolicyNumber(fs[2].getText());
            x.setPolicyType(fs[3].getText());
            x.setInsuredName(fs[4].getText());
            x.setHolderName(fs[5].getText());
            x.setCoverageAmount(parseMoney(fs[6].getText()));
            x.setAnnualPremium(parseMoney(fs[7].getText()));
            x.setStartDate(x.getStartDate() == null ? LocalDate.now() : x.getStartDate());
            x.setEndDate(fs[8].getText().trim().isEmpty() ? LocalDate.now().plusYears(1) : LocalDate.parse(fs[8].getText().trim()));
            x.setStatus("有效");
            x.setPhotoPath(selectedPhoto);
            policyService.save(x);
            JOptionPane.showMessageDialog(this, "已儲存");
            go("list");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "請確認欄位格式：" + ex.getMessage());
        }
    }

    private void deletePolicy(Policy existing) {
        int yes = JOptionPane.showConfirmDialog(this, "確定刪除此保單？", "刪除確認", JOptionPane.YES_NO_OPTION);
        if (yes == JOptionPane.YES_OPTION) {
            try {
                policyService.delete(existing.getId());
                go("list");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        }
    }

    private JPanel summaryPanel() {
        JPanel p = UITheme.page();
        p.add(header("總保障分析", true), BorderLayout.NORTH);
        summaryBody = UITheme.content();
        p.add(UITheme.scroll(summaryBody), BorderLayout.CENTER);
        p.add(bottom("summary"), BorderLayout.SOUTH);
        return p;
    }

    private void refreshSummary() {
        summaryBody.removeAll();
        Summary s = safeSummary();
        JPanel hero = new UITheme.RoundedPanel(24, UITheme.BLUE);
        hero.setLayout(new BorderLayout());
        hero.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));
        fit(hero, UITheme.CONTENT_W, 116);
        hero.add(new JLabel("<html><font color='white'>總保障金額 (NTD)</font><br><font size='7' color='white'>" + wan(s.totalCoverage) + " 萬</font></html>"), BorderLayout.WEST);
        hero.add(UITheme.icon("chart", Color.WHITE, 46), BorderLayout.EAST);
        summaryBody.add(hero);
        summaryBody.add(Box.createVerticalStrut(18));
        JLabel summaryTitle = sectionTitle("各險種保障金額");
        summaryTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        summaryBody.add(summaryTitle);
        summaryBody.add(Box.createVerticalStrut(10));

        BigDecimal total = s.totalCoverage.compareTo(BigDecimal.ZERO) <= 0 ? BigDecimal.ONE : s.totalCoverage;
        for (Map.Entry<String, BigDecimal> e : s.coverageByType.entrySet()) {
            summaryBody.add(barCard(e.getKey(), e.getValue(), total));
            summaryBody.add(Box.createVerticalStrut(10));
        }
        if (s.coverageByType.isEmpty()) {
            JPanel empty = UITheme.softCard();
            fit(empty, UITheme.CONTENT_W, 120);
            empty.add(UITheme.label("新增保單後，這裡會自動顯示保障分析。", Font.BOLD, 14));
            summaryBody.add(empty);
        }
        summaryBody.revalidate();
        summaryBody.repaint();
    }

    private JPanel barCard(String name, BigDecimal value, BigDecimal total) {
        JPanel card = UITheme.card();
        card.setLayout(new BorderLayout(0, 8));
        fit(card, UITheme.CONTENT_W, 76);
        JLabel top = UITheme.label(name + "　" + wan(value) + " 萬", Font.BOLD, 14);
        card.add(top, BorderLayout.NORTH);
        JProgressBar bar = new JProgressBar(0, 100);
        int percent = value.multiply(new BigDecimal("100")).divide(total, 0, RoundingMode.HALF_UP).intValue();
        bar.setValue(Math.min(100, Math.max(0, percent)));
        bar.setStringPainted(true);
        bar.setString(percent + "%");
        bar.setForeground(UITheme.BLUE);
        bar.setBackground(UITheme.LINE);
        card.add(bar, BorderLayout.CENTER);
        return card;
    }

    private JPanel photoPanel() {
        JPanel p = UITheme.page();
        p.add(header("拍照 / 匯入保單", true), BorderLayout.NORTH);
        JPanel body = UITheme.content();

        JPanel upload = new UITheme.RoundedPanel(24, Color.WHITE);
        upload.setLayout(new BoxLayout(upload, BoxLayout.Y_AXIS));
        upload.setBorder(BorderFactory.createEmptyBorder(28, 22, 28, 22));
        fit(upload, UITheme.CONTENT_W, 240);
        JLabel icon = UITheme.icon("camera", UITheme.BLUE, 64);
        icon.setAlignmentX(Component.CENTER_ALIGNMENT);
        upload.add(icon);
        upload.add(Box.createVerticalStrut(14));
        JLabel title = UITheme.label("拍照上傳", Font.BOLD, 22);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        upload.add(title);
        JLabel sub = UITheme.label("支援 JPG / PNG / PDF", Font.PLAIN, 12);
        sub.setForeground(UITheme.MUTED);
        sub.setAlignmentX(Component.CENTER_ALIGNMENT);
        upload.add(sub);
        upload.add(Box.createVerticalStrut(18));
        JButton choose = UITheme.outline("選擇照片 / PDF");
        fit(choose, 260, 44);
        choose.setAlignmentX(Component.CENTER_ALIGNMENT);
        choose.addActionListener(e -> choosePhoto());
        upload.add(choose);
        body.add(upload);
        body.add(Box.createVerticalStrut(16));

        selectedFileLabel = UITheme.label("尚未選擇檔案", Font.PLAIN, 12);
        selectedFileLabel.setForeground(UITheme.MUTED);
        selectedFileLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        body.add(selectedFileLabel);
        body.add(Box.createVerticalStrut(12));

        JTextArea note = new JTextArea("照片說明（選填）");
        note.setFont(UITheme.font(Font.PLAIN, 14));
        note.setLineWrap(true);
        note.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(UITheme.LINE, 1, true), BorderFactory.createEmptyBorder(12, 12, 12, 12)));
        fit(note, UITheme.CONTENT_W, 120);
        body.add(note);
        body.add(Box.createVerticalStrut(18));
        JButton up = UITheme.btn("上傳");
        fit(up, UITheme.CONTENT_W, 50);
        up.addActionListener(e -> JOptionPane.showMessageDialog(this, selectedPhoto == null ? "請先選擇檔案" : "已建立保單照片紀錄"));
        body.add(up);

        p.add(UITheme.scroll(body), BorderLayout.CENTER);
        p.add(bottom("photo"), BorderLayout.SOUTH);
        return p;
    }

    private JPanel profilePanel() {
        JPanel p = UITheme.page();
        p.add(header("我的帳戶", false), BorderLayout.NORTH);
        profileBody = UITheme.content();
        p.add(UITheme.scroll(profileBody), BorderLayout.CENTER);
        p.add(bottom("profile"), BorderLayout.SOUTH);
        return p;
    }

    private void refreshProfile() {
        if (profileBody == null) return;
        JPanel body = profileBody;
        body.removeAll();

        JPanel card = UITheme.card();
        fit(card, UITheme.CONTENT_W, 116);
        card.setLayout(new BorderLayout(12, 0));
        card.add(UITheme.icon("user", UITheme.BLUE, 52), BorderLayout.WEST);
        card.add(UITheme.label("<html><b>" + currentUser.getName() + "</b><br><span style='color:#788296'>" + currentUser.getEmail() + "</span></html>", Font.PLAIN, 16), BorderLayout.CENTER);
        body.add(card);
        body.add(Box.createVerticalStrut(16));

        body.add(profileRow("個人資料", "profileInfo"));
        body.add(profileRow("變更密碼", "changePwd"));
        body.add(profileRow("通知設定", "notifySetting"));
        body.add(profileRow("資料備份", "backup"));
        body.add(profileRow("使用條款", "terms"));
        body.add(profileRow("關於我們", "about"));

        JButton admin = UITheme.btn("後台管理入口");
        fit(admin, UITheme.CONTENT_W, 50);
        admin.addActionListener(e -> go("admin"));
        body.add(Box.createVerticalStrut(8));
        body.add(admin);
        body.add(Box.createVerticalStrut(12));
        JButton logout = UITheme.outline("登出登入");
        logout.setForeground(UITheme.RED);
        fit(logout, UITheme.CONTENT_W, 50);
        logout.addActionListener(e -> cards.show(root, "login"));
        body.add(logout);
        body.revalidate();
        body.repaint();
    }

    private JButton profileRow(String text, String target) {
        JButton row = UITheme.outline(text + "  ›");
        row.setHorizontalAlignment(SwingConstants.LEFT);
        fit(row, UITheme.CONTENT_W, 48);
        row.addActionListener(e -> cards.show(root, target));
        return row;
    }

    private JPanel simpleInfoPanel(String title, String desc, String buttonText) {
        JPanel p = UITheme.page();
        p.add(header(title, true), BorderLayout.NORTH);
        JPanel body = UITheme.content();
        JPanel card = UITheme.card();
        fit(card, UITheme.CONTENT_W, 160);
        card.add(UITheme.label("<html><b>" + title + "</b><br><br><span style='color:#788296'>" + desc + "</span></html>", Font.PLAIN, 15), BorderLayout.CENTER);
        body.add(card);
        body.add(Box.createVerticalStrut(16));
        JButton ok = UITheme.btn(buttonText);
        fit(ok, UITheme.CONTENT_W, 50);
        ok.addActionListener(e -> go("profile"));
        body.add(ok);
        p.add(UITheme.scroll(body), BorderLayout.CENTER);
        p.add(bottom("profile"), BorderLayout.SOUTH);
        return p;
    }

    private JPanel profileInfoPanel() {
        JPanel p = UITheme.page();
        p.add(header("個人資料", true), BorderLayout.NORTH);
        JPanel body = UITheme.content();
        JLabel hint = UITheme.label("請維護帳戶基本資料，儲存後會更新我的帳戶卡片。", Font.PLAIN, 13);
        hint.setForeground(UITheme.MUTED);
        fit(hint, UITheme.CONTENT_W, 28);
        body.add(hint);
        body.add(Box.createVerticalStrut(10));

        JTextField name = UITheme.input("姓名"); name.setText(currentUser.getName());
        JTextField email = UITheme.input("Email"); email.setText(currentUser.getEmail());
        JTextField phone = UITheme.input("手機"); phone.setText(currentUser.getPhone());
        JTextField birthday = UITheme.input("生日 YYYY-MM-DD"); birthday.setText(currentUser.getBirthday());
        JTextField address = UITheme.input("地址"); address.setText(currentUser.getAddress());
        addFormField(body, "姓名", name);
        addFormField(body, "Email", email);
        addFormField(body, "手機", phone);
        addFormField(body, "生日", birthday);
        addFormField(body, "地址", address);

        JButton save = UITheme.btn("儲存個人資料");
        fit(save, UITheme.CONTENT_W, 50);
        save.addActionListener(e -> {
            if (name.getText().trim().isEmpty() || email.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "姓名與 Email 不可空白");
                return;
            }
            currentUser.setName(name.getText().trim());
            currentUser.setEmail(email.getText().trim());
            currentUser.setPhone(phone.getText().trim());
            currentUser.setBirthday(birthday.getText().trim());
            currentUser.setAddress(address.getText().trim());
            refreshProfile();
            JOptionPane.showMessageDialog(this, "個人資料已儲存");
            go("profile");
        });
        body.add(Box.createVerticalStrut(10));
        body.add(save);
        p.add(UITheme.scroll(body), BorderLayout.CENTER);
        p.add(bottom("profile"), BorderLayout.SOUTH);
        return p;
    }

    private JPanel changePasswordPanel() {
        JPanel p = UITheme.page();
        p.add(header("變更密碼", true), BorderLayout.NORTH);
        JPanel body = UITheme.content();
        JPasswordField oldPwd = new JPasswordField(); stylePassword(oldPwd, "目前密碼");
        JPasswordField newPwd = new JPasswordField(); stylePassword(newPwd, "新密碼");
        JPasswordField confirm = new JPasswordField(); stylePassword(confirm, "再次輸入新密碼");
        addFormField(body, "目前密碼", oldPwd);
        addFormField(body, "新密碼", newPwd);
        addFormField(body, "確認新密碼", confirm);
        JButton save = UITheme.btn("更新密碼");
        fit(save, UITheme.CONTENT_W, 50);
        save.addActionListener(e -> {
            String o = new String(oldPwd.getPassword());
            String n = new String(newPwd.getPassword());
            String c = new String(confirm.getPassword());
            if (!currentUser.getPassword().equals(o)) { JOptionPane.showMessageDialog(this, "目前密碼不正確"); return; }
            if (n.length() < 4) { JOptionPane.showMessageDialog(this, "新密碼至少 4 碼"); return; }
            if (!n.equals(c)) { JOptionPane.showMessageDialog(this, "兩次輸入的新密碼不同"); return; }
            currentUser.setPassword(n);
            JOptionPane.showMessageDialog(this, "密碼已更新，請重新登入");
            cards.show(root, "login");
        });
        body.add(Box.createVerticalStrut(12));
        body.add(save);
        p.add(UITheme.scroll(body), BorderLayout.CENTER);
        p.add(bottom("profile"), BorderLayout.SOUTH);
        return p;
    }

    private JPanel notificationSettingPanel() {
        JPanel p = UITheme.page();
        p.add(header("通知設定", true), BorderLayout.NORTH);
        JPanel body = UITheme.content();
        JCheckBox expire = new JCheckBox("保單到期提醒"); expire.setSelected(true);
        JCheckBox payment = new JCheckBox("保費繳費提醒"); payment.setSelected(true);
        JCheckBox claim = new JCheckBox("理賠進度通知"); claim.setSelected(true);
        JComboBox<String> before = new JComboBox<>(new String[]{"7 天前提醒", "14 天前提醒", "30 天前提醒", "60 天前提醒"});
        styleCheck(expire); styleCheck(payment); styleCheck(claim); styleCombo(before);
        body.add(settingCard("提醒項目", expire, payment, claim));
        body.add(Box.createVerticalStrut(12));
        addFormField(body, "提醒時間", before);
        JButton save = UITheme.btn("儲存通知設定");
        fit(save, UITheme.CONTENT_W, 50);
        save.addActionListener(e -> JOptionPane.showMessageDialog(this,
                "通知設定已儲存\n" + before.getSelectedItem() + "\n到期提醒：" + onOff(expire) + "\n繳費提醒：" + onOff(payment) + "\n理賠通知：" + onOff(claim)));
        body.add(Box.createVerticalStrut(12));
        body.add(save);
        p.add(UITheme.scroll(body), BorderLayout.CENTER);
        p.add(bottom("profile"), BorderLayout.SOUTH);
        return p;
    }

    private JPanel backupPanel() {
        JPanel p = UITheme.page();
        p.add(header("資料備份", true), BorderLayout.NORTH);
        JPanel body = UITheme.content();
        JPanel card = UITheme.card();
        fit(card, UITheme.CONTENT_W, 150);
        card.add(UITheme.label("<html><b>備份內容</b><br><br><span style='color:#788296'>保單資料、保障分析、保單照片路徑、提醒設定與帳戶資料。</span></html>", Font.PLAIN, 14), BorderLayout.CENTER);
        body.add(card);
        body.add(Box.createVerticalStrut(16));
        JButton backup = UITheme.btn("建立備份");
        fit(backup, UITheme.CONTENT_W, 50);
        backup.addActionListener(e -> createBackupFile());
        body.add(backup);
        body.add(Box.createVerticalStrut(12));
        JButton export = UITheme.outline("匯出 CSV 報表");
        fit(export, UITheme.CONTENT_W, 48);
        export.addActionListener(e -> createBackupFile());
        body.add(export);
        p.add(UITheme.scroll(body), BorderLayout.CENTER);
        p.add(bottom("profile"), BorderLayout.SOUTH);
        return p;
    }

    private void addFormField(JPanel body, String label, JComponent field) {
        JLabel l = UITheme.label(label, Font.BOLD, 13);
        l.setForeground(UITheme.TEXT);
        fit(l, UITheme.CONTENT_W, 22);
        body.add(l);
        body.add(Box.createVerticalStrut(6));
        fit(field, UITheme.CONTENT_W, 46);
        body.add(field);
        body.add(Box.createVerticalStrut(12));
    }

    private JPanel settingCard(String title, JCheckBox... boxes) {
        JPanel c = UITheme.card();
        fit(c, UITheme.CONTENT_W, 154);
        c.setLayout(new BoxLayout(c, BoxLayout.Y_AXIS));
        c.add(UITheme.label(title, Font.BOLD, 15));
        c.add(Box.createVerticalStrut(10));
        for (JCheckBox box : boxes) c.add(box);
        return c;
    }

    private void styleCheck(JCheckBox cb) {
        cb.setFont(UITheme.font(Font.PLAIN, 14));
        cb.setForeground(UITheme.TEXT);
        cb.setOpaque(false);
    }

    private void styleCombo(JComboBox<String> combo) {
        combo.setFont(UITheme.font(Font.PLAIN, 14));
        combo.setBackground(Color.WHITE);
    }

    private void stylePassword(JPasswordField f, String placeholder) {
        f.setFont(UITheme.font(Font.PLAIN, 14));
        f.setToolTipText(placeholder);
        f.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(UITheme.LINE, 1, true), BorderFactory.createEmptyBorder(0, 14, 0, 14)));
        f.setMaximumSize(new Dimension(UITheme.INPUT_W, 46));
        f.setPreferredSize(new Dimension(UITheme.INPUT_W, 46));
    }

    private String onOff(JCheckBox box) { return box.isSelected() ? "開啟" : "關閉"; }

    private void createBackupFile() {
        try {
            String fileName = "PolicyCare_Backup_" + java.time.LocalDate.now() + ".txt";
            java.io.File file = new java.io.File(fileName);
            try (java.io.PrintWriter out = new java.io.PrintWriter(new java.io.FileWriter(file))) {
                out.println("PolicyCare Backup");
                out.println("User=" + currentUser.getName() + ", " + currentUser.getEmail());
                out.println("Generated=" + java.time.LocalDateTime.now());
                out.println("Summary=" + safeSummary().policyCount + " policies");
            }
            JOptionPane.showMessageDialog(this, "備份完成：" + file.getAbsolutePath());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "備份失敗：" + ex.getMessage());
        }
    }


    private void refreshStaticPage(String name) {
        // 這些頁面在開啟時會顯示即時從 safeSummary() 與資料庫讀取的內容；保留此方法避免切頁時紅字。
    }

    private JPanel policyCountPanel() {
        JPanel p = UITheme.page();
        p.add(header("保單張數", true), BorderLayout.NORTH);
        JPanel body = UITheme.content();
        try {
            java.util.List<Policy> list = policyService.search("");
            JPanel info = UITheme.card();
            fit(info, UITheme.CONTENT_W, 92);
            info.add(UITheme.label("<html><b>目前共有 " + list.size() + " 張保單</b><br><span style='color:#788296'>點選保單頁可新增、修改、刪除與匯入照片。</span></html>", Font.PLAIN, 15), BorderLayout.CENTER);
            body.add(info);
            body.add(Box.createVerticalStrut(14));
            for (Policy pol : list) {
                body.add(policyCard(pol));
                body.add(Box.createVerticalStrut(10));
            }
        } catch (Exception ex) {
            body.add(simpleMessageCard("目前無法讀取保單張數。"));
        }
        p.add(UITheme.scroll(body), BorderLayout.CENTER);
        p.add(bottom("home"), BorderLayout.SOUTH);
        return p;
    }

    private JPanel annualCoveragePanel() {
        JPanel p = UITheme.page();
        p.add(header("全年總保障", true), BorderLayout.NORTH);
        JPanel body = UITheme.content();
        Summary s = safeSummary();
        JPanel hero = new UITheme.RoundedPanel(24, UITheme.BLUE);
        hero.setLayout(new BorderLayout());
        hero.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));
        fit(hero, UITheme.CONTENT_W, 112);
        hero.add(new JLabel("<html><font color='white'>全年總保障金額</font><br><font size='7' color='white'>" + wan(s.totalCoverage) + " 萬</font></html>"), BorderLayout.WEST);
        hero.add(UITheme.icon("shield", Color.WHITE, 46), BorderLayout.EAST);
        body.add(hero);
        body.add(Box.createVerticalStrut(16));
        JLabel title = sectionTitle("保障分類明細");
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        body.add(title);
        body.add(Box.createVerticalStrut(10));

        Map<String, BigDecimal> grouped = groupedCoverage(s.coverageByType);
        BigDecimal total = s.totalCoverage.compareTo(BigDecimal.ZERO) <= 0 ? BigDecimal.ONE : s.totalCoverage;
        for (Map.Entry<String, BigDecimal> e : grouped.entrySet()) {
            body.add(barCard(e.getKey(), e.getValue(), total));
            body.add(Box.createVerticalStrut(10));
        }
        p.add(UITheme.scroll(body), BorderLayout.CENTER);
        p.add(bottom("summary"), BorderLayout.SOUTH);
        return p;
    }

    private JPanel expiringPanel() {
        JPanel p = UITheme.page();
        p.add(header("即將到期", true), BorderLayout.NORTH);
        JPanel body = UITheme.content();
        body.add(centerTitle("保單到期提醒"));
        body.add(Box.createVerticalStrut(14));
        body.add(reminderHero("30 天內即將到期", "系統會依保單到期日提醒續保與檢查保障缺口。", "bell", UITheme.ORANGE));
        body.add(Box.createVerticalStrut(14));
        addReminderRows(body, true);
        body.add(Box.createVerticalStrut(12));
        JButton setting = UITheme.btn("設定到期提醒");
        fit(setting, UITheme.CONTENT_W, 50);
        setting.addActionListener(e -> go("reminderCenter"));
        body.add(setting);
        p.add(UITheme.scroll(body), BorderLayout.CENTER);
        p.add(bottom("home"), BorderLayout.SOUTH);
        return p;
    }

    private JPanel paymentReminderPanel() {
        JPanel p = UITheme.page();
        p.add(header("代繳提醒", true), BorderLayout.NORTH);
        JPanel body = UITheme.content();
        body.add(centerTitle("保費繳費提醒"));
        body.add(Box.createVerticalStrut(14));
        body.add(reminderHero("3 筆待繳提醒", "到繳費日前 30 / 14 / 7 天顯示提醒，可作為未來通知中心資料。", "bell", UITheme.RED));
        body.add(Box.createVerticalStrut(14));
        addReminderRows(body, false);
        body.add(Box.createVerticalStrut(12));
        JButton setting = UITheme.btn("設定繳費提醒");
        fit(setting, UITheme.CONTENT_W, 50);
        setting.addActionListener(e -> go("reminderCenter"));
        body.add(setting);
        p.add(UITheme.scroll(body), BorderLayout.CENTER);
        p.add(bottom("home"), BorderLayout.SOUTH);
        return p;
    }

    private JPanel reminderCenterPanel() {
        JPanel p = UITheme.page();
        p.add(header("提醒中心", true), BorderLayout.NORTH);
        JPanel body = UITheme.content();
        body.add(centerTitle("保單即將繳費 / 到期提醒"));
        body.add(Box.createVerticalStrut(14));
        body.add(reminderHero("智慧提醒功能", "依照保單到期日與年繳保費，提前提醒續保、繳費與保障檢查。", "bell", UITheme.BLUE));
        body.add(Box.createVerticalStrut(14));

        body.add(reminderSettingCard("到期提醒", "到期前 90 / 60 / 30 / 7 天", true));
        body.add(Box.createVerticalStrut(10));
        body.add(reminderSettingCard("繳費提醒", "繳費日前 30 / 14 / 7 / 1 天", true));
        body.add(Box.createVerticalStrut(10));
        body.add(reminderSettingCard("保障缺口提醒", "每月檢查壽險、醫療、意外、產險分類", false));
        body.add(Box.createVerticalStrut(16));
        JButton save = UITheme.btn("儲存提醒設定");
        fit(save, UITheme.CONTENT_W, 50);
        save.addActionListener(e -> JOptionPane.showMessageDialog(this, "提醒設定已儲存（MVP Demo）"));
        body.add(save);
        p.add(UITheme.scroll(body), BorderLayout.CENTER);
        p.add(bottom("home"), BorderLayout.SOUTH);
        return p;
    }

    private JPanel reminderHero(String title, String desc, String icon, Color color) {
        JPanel c = UITheme.card();
        fit(c, UITheme.CONTENT_W, 116);
        c.setLayout(new BorderLayout(12, 0));
        c.add(UITheme.icon(icon, color, 40), BorderLayout.WEST);
        JLabel text = UITheme.label("<html><b>" + title + "</b><br><span style='color:#788296'>" + desc + "</span></html>", Font.PLAIN, 14);
        c.add(text, BorderLayout.CENTER);
        return c;
    }

    private JPanel reminderSettingCard(String title, String desc, boolean selected) {
        JPanel c = UITheme.card();
        fit(c, UITheme.CONTENT_W, 76);
        c.setLayout(new BorderLayout(12, 0));
        JCheckBox cb = new JCheckBox();
        cb.setSelected(selected);
        cb.setOpaque(false);
        c.add(cb, BorderLayout.WEST);
        c.add(UITheme.label("<html><b>" + title + "</b><br><span style='color:#788296'>" + desc + "</span></html>", Font.PLAIN, 14), BorderLayout.CENTER);
        return c;
    }

    private void addReminderRows(JPanel body, boolean expiring) {
        String[] items = expiring
                ? new String[]{"富邦產險｜車險｜到期 2025-11-30｜剩 30 天", "台灣人壽｜醫療險｜到期 2026-05-20｜建議提前檢查", "全球人壽｜壽險｜到期 2038-12-31｜長期有效"}
                : new String[]{"全球人壽｜壽險｜年繳 22,800 元｜下次繳費 2026-01-15", "台灣人壽｜醫療險｜年繳 18,600 元｜下次繳費 2026-05-20", "富邦產險｜車險｜年繳 28,500 元｜下次繳費 2025-11-30"};
        for (String it : items) {
            JPanel c = UITheme.card();
            fit(c, UITheme.CONTENT_W, 72);
            c.add(UITheme.label("<html>" + it.replace("｜", "<br><span style='color:#788296'>") + "</span></html>", Font.BOLD, 13), BorderLayout.CENTER);
            body.add(c);
            body.add(Box.createVerticalStrut(10));
        }
    }

    private JPanel simpleMessageCard(String text) {
        JPanel c = UITheme.card();
        fit(c, UITheme.CONTENT_W, 110);
        c.add(UITheme.label("<html>" + text + "</html>", Font.PLAIN, 14), BorderLayout.CENTER);
        return c;
    }

    private Map<String, BigDecimal> groupedCoverage(Map<String, BigDecimal> src) {
        Map<String, BigDecimal> out = new LinkedHashMap<>();
        out.put("壽險", BigDecimal.ZERO);
        out.put("醫療險", BigDecimal.ZERO);
        out.put("意外險", BigDecimal.ZERO);
        out.put("產險 / 車險", BigDecimal.ZERO);
        out.put("其他", BigDecimal.ZERO);
        if (src == null) return out;
        for (Map.Entry<String, BigDecimal> e : src.entrySet()) {
            String k = e.getKey() == null ? "" : e.getKey();
            BigDecimal v = e.getValue() == null ? BigDecimal.ZERO : e.getValue();
            if (k.contains("壽")) out.put("壽險", out.get("壽險").add(v));
            else if (k.contains("醫") || k.contains("療") || k.contains("健康")) out.put("醫療險", out.get("醫療險").add(v));
            else if (k.contains("意外")) out.put("意外險", out.get("意外險").add(v));
            else if (k.contains("產") || k.contains("車") || k.contains("汽車") || k.contains("財產")) out.put("產險 / 車險", out.get("產險 / 車險").add(v));
            else out.put("其他", out.get("其他").add(v));
        }
        return out;
    }

    private JPanel adminPanel() {
        JPanel p = UITheme.page();
        p.add(header("後台管理", true), BorderLayout.NORTH);
        JPanel body = UITheme.content();
        JLabel hint = UITheme.label("請選擇後台模組，進入後可新增、查詢、修改、刪除。", Font.PLAIN, 13);
        hint.setForeground(UITheme.MUTED);
        fit(hint, UITheme.CONTENT_W, 30);
        body.add(hint);
        body.add(Box.createVerticalStrut(8));
        addAdminRow(body, "使用者管理", () -> new UserManageFrame().setVisible(true));
        addAdminRow(body, "保單管理", () -> new PolicyManageFrame().setVisible(true));
        addAdminRow(body, "保險公司管理", () -> new CompanyManageFrame().setVisible(true));
        addAdminRow(body, "險種管理", () -> new CategoryManageFrame().setVisible(true));
        addAdminRow(body, "理賠管理", () -> new ClaimManageFrame().setVisible(true));
        addAdminRow(body, "系統紀錄", () -> new SystemLogFrame().setVisible(true));
        JButton dash = UITheme.btn("後台儀表板");
        fit(dash, UITheme.CONTENT_W, 50);
        dash.addActionListener(e -> new AdminDashboardFrame().setVisible(true));
        body.add(Box.createVerticalStrut(10));
        body.add(dash);
        p.add(UITheme.scroll(body), BorderLayout.CENTER);
        return p;
    }

    private void addAdminRow(JPanel body, String text, Runnable action) {
        JButton row = UITheme.outline(text + "  ›");
        row.setHorizontalAlignment(SwingConstants.LEFT);
        fit(row, UITheme.CONTENT_W, 54);
        row.addActionListener(e -> action.run());
        body.add(row);
        body.add(Box.createVerticalStrut(12));
    }

    private void choosePhoto() {
        JFileChooser fc = new JFileChooser();
        fc.setFileFilter(new FileNameExtensionFilter("保單影像或 PDF", "jpg", "jpeg", "png", "pdf"));
        if (fc.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            File f = fc.getSelectedFile();
            selectedPhoto = f.getAbsolutePath();
            if (selectedFileLabel != null) selectedFileLabel.setText("已選擇：" + f.getName());
        }
    }

    private JPanel legendPanel(Map<String, BigDecimal> data) {
        JPanel p = new JPanel();
        p.setOpaque(false);
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        if (data == null || data.isEmpty()) {
            p.add(UITheme.label("尚無分析資料", Font.BOLD, 14));
            return p;
        }
        int i = 0;
        Color[] colors = {UITheme.BLUE, UITheme.GREEN, UITheme.ORANGE, UITheme.PURPLE, UITheme.RED};
        for (String k : data.keySet()) {
            JLabel row = UITheme.label("● " + k + "　" + wan(data.get(k)) + "萬", Font.BOLD, 13);
            row.setForeground(colors[i % colors.length]);
            p.add(row);
            p.add(Box.createVerticalStrut(7));
            i++;
        }
        return p;
    }

    private Summary safeSummary() {
        try {
            Summary s = policyService.summary();
            return s == null ? new Summary() : s;
        } catch (Exception e) {
            return new Summary();
        }
    }

    private String wan(BigDecimal n) {
        if (n == null) return "0";
        return n.divide(new BigDecimal("10000"), 0, RoundingMode.HALF_UP).toPlainString();
    }

    private String money(BigDecimal n) {
        if (n == null) return "0 元";
        return n.setScale(0, RoundingMode.HALF_UP).toPlainString() + " 元";
    }

    private BigDecimal parseMoney(String s) {
        if (s == null || s.trim().isEmpty()) return BigDecimal.ZERO;
        return new BigDecimal(s.trim().replace(",", ""));
    }

    private String nz(String s) {
        return s == null || s.trim().isEmpty() ? "-" : s;
    }

    private static class DonutPanel extends JPanel {
        private final Map<String, BigDecimal> data;
        DonutPanel(Map<String, BigDecimal> data) {
            this.data = data == null ? new LinkedHashMap<>() : data;
            setOpaque(false);
            setPreferredSize(new Dimension(110, 100));
            setMinimumSize(new Dimension(110, 100));
        }
        @Override protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            Color[] colors = {UITheme.BLUE, UITheme.GREEN, UITheme.ORANGE, UITheme.PURPLE, UITheme.RED};
            BigDecimal total = BigDecimal.ZERO;
            for (BigDecimal v : data.values()) total = total.add(v == null ? BigDecimal.ZERO : v);
            int x = 12, y = 10, w = 80, h = 80;
            if (total.compareTo(BigDecimal.ZERO) <= 0) {
                g2.setColor(UITheme.LINE);
                g2.fillOval(x, y, w, h);
            } else {
                int start = 90;
                int i = 0;
                for (BigDecimal v : data.values()) {
                    int arc = v.multiply(new BigDecimal("360")).divide(total, 0, RoundingMode.HALF_UP).intValue();
                    g2.setColor(colors[i % colors.length]);
                    g2.fillArc(x, y, w, h, start, -arc);
                    start -= arc;
                    i++;
                }
            }
            g2.setColor(Color.WHITE);
            g2.fillOval(x + 22, y + 22, w - 44, h - 44);
            g2.dispose();
        }
    }
}
