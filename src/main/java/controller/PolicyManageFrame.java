package controller;

public class PolicyManageFrame extends AdminCrudFrame {
    public PolicyManageFrame() {
        super("保單管理", "policy",
                new String[]{"保險公司", "保單名稱", "險種", "保單號碼", "保障金額", "到期日"},
                new String[]{
                        "保險公司：全球人壽｜保單名稱：終身壽險｜險種：壽險｜保單號碼：DEMO1000｜保障金額：2000萬｜到期日：2038-12-31",
                        "保險公司：台灣人壽｜保單名稱：醫療險｜險種：醫療險｜保單號碼：DEMO1001｜保障金額：300萬｜到期日：2026-05-20",
                        "保險公司：富邦產險｜保單名稱：汽車保險｜險種：車險｜保單號碼：DEMO1002｜保障金額：150萬｜到期日：2025-11-30"
                });
    }
}
