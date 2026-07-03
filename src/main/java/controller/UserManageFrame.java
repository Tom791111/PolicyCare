package controller;

public class UserManageFrame extends AdminCrudFrame {
    public UserManageFrame() {
        super("使用者管理", "user",
                new String[]{"姓名", "手機", "Email", "角色", "狀態"},
                new String[]{
                        "姓名：管理員｜手機：0912345678｜Email：admin@policycare.com｜角色：管理員｜狀態：啟用",
                        "姓名：王小明｜手機：0922000111｜Email：ming@gmail.com｜角色：一般使用者｜狀態：啟用",
                        "姓名：林小美｜手機：0933000222｜Email：mei@gmail.com｜角色：一般使用者｜狀態：停用"
                });
    }
}
