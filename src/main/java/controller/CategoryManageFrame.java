package controller;

public class CategoryManageFrame extends AdminCrudFrame {
    public CategoryManageFrame() {
        super("險種管理", "chart",
                new String[]{"險種名稱", "分類", "說明", "是否列入總保障"},
                new String[]{
                        "險種名稱：壽險｜分類：人身保險｜說明：身故 / 完全失能保障｜是否列入總保障：是",
                        "險種名稱：醫療險｜分類：健康保險｜說明：住院 / 手術 / 實支實付｜是否列入總保障：是",
                        "險種名稱：意外險｜分類：傷害保險｜說明：意外身故 / 失能 / 醫療｜是否列入總保障：是",
                        "險種名稱：產險 / 車險｜分類：財產保險｜說明：車體、責任、財損保障｜是否列入總保障：是"
                });
    }
}
