package controller;

public class ClaimManageFrame extends AdminCrudFrame {
    public ClaimManageFrame() {
        super("理賠管理", "bell",
                new String[]{"申請人", "保單號碼", "事故類型", "理賠金額", "處理狀態"},
                new String[]{
                        "申請人：王小明｜保單號碼：DEMO1001｜事故類型：住院醫療｜理賠金額：35,000｜處理狀態：審核中",
                        "申請人：林小美｜保單號碼：DEMO1002｜事故類型：車禍事故｜理賠金額：80,000｜處理狀態：已結案"
                });
    }
}
