package controller;

public class CompanyManageFrame extends AdminCrudFrame {
    public CompanyManageFrame() {
        super("保險公司管理", "shield",
                new String[]{"公司名稱", "公司類型", "客服電話", "官方網站", "狀態"},
                new String[]{
                        "公司名稱：全球人壽｜公司類型：壽險公司｜客服電話：0800-000-662｜官方網站：www.transglobe.com.tw｜狀態：啟用",
                        "公司名稱：台灣人壽｜公司類型：壽險公司｜客服電話：0800-099-850｜官方網站：www.taiwanlife.com｜狀態：啟用",
                        "公司名稱：富邦產險｜公司類型：產險公司｜客服電話：0800-009-888｜官方網站：www.fubon.com｜狀態：啟用"
                });
    }
}
