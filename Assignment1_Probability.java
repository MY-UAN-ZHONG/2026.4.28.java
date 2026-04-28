// 1. 定義抽象父類別
abstract class BasePage {
    protected int pageNumber;
    protected String topic;
    protected String description;
    protected String formula;
    protected String example;

    // 格式化輸出方法 (統一印出四行)
    public void displayPageInfo() {
        System.out.println("--- 投影片第 " + pageNumber + " 頁 ---");
        System.out.println("主題：" + topic);
        System.out.println("說明：" + description);
        System.out.println("公式：" + (formula.isEmpty() ? "無特定公式" : formula));
        System.out.println("數值範例：" + example);
        System.out.println();
    }
}

// 2. 為每一頁建立獨立的 Class，並補齊所有的數值範例

class Page2_Def extends BasePage {
    public Page2_Def() {
        this.pageNumber = 2;
        this.topic = "機率的定義";
        this.description = "機率表示某件事情發生的可能性。";
        this.formula = "P(A) = 事件A發生的個數 / 全部可能情況";
        this.example = "若擲一枚公正骰子，出現偶數的機率為 3 / 6 = 0.5";
    }
}

class Page3_SampleSpace extends BasePage {
    public Page3_SampleSpace() {
        this.pageNumber = 3;
        this.topic = "樣本空間 (Sample Space)";
        this.description = "S: 所有可能結果的集合。例如抽一位學生，所有學生就是樣本空間。";
        this.formula = "S = {e1, e2, ..., en}";
        this.example = "若全校有 100 名學生，則樣本空間 S 包含這 100 名學生，n(S) = 100";
    }
}

class Page4_Event extends BasePage {
    public Page4_Event() {
        this.pageNumber = 4;
        this.topic = "事件 (Event)";
        this.description = "A: 我們關心的事件。例如抽到建中學生。";
        this.formula = "A ⊆ S (事件為樣本空間的子集)";
        this.example = "若全校有 30 名建中學生，則事件 A 包含這 30 人，n(A) = 30";
    }
}

class Page5_Formula extends BasePage {
    public Page5_Formula() {
        this.pageNumber = 5;
        this.topic = "基本公式";
        this.description = "口訣：我要的 / 全部的情況。";
        this.formula = "P(A) = n(A) / n(S)";
        this.example = "抽中建中學生的機率：P(A) = 30(建中人數) / 100(總人數) = 0.3";
    }
}

class Page6_Complement extends BasePage {
    public Page6_Complement() {
        this.pageNumber = 6;
        this.topic = "補事件";
        this.description = "A不發生的機率。例如：不是建中的機率。";
        this.formula = "P(A^C) = 1 - P(A)";
        this.example = "若抽中建中的機率 P(A)=0.3，則抽中非建中的機率 P(A^C) = 1 - 0.3 = 0.7";
    }
}

class Page7_Union extends BasePage {
    public Page7_Union() {
        this.pageNumber = 7;
        this.topic = "聯集 (OR)";
        this.description = "A或B發生的機率。若互斥則不需扣除交集。";
        this.formula = "P(A ∪ B) = P(A) + P(B) - P(A ∩ B)";
        this.example = "若 P(A)=0.53, P(B)=0.45, P(A∩B)=0.20，則 P(A∪B) = 0.53 + 0.45 - 0.20 = 0.78";
    }
}

class Page8_Intersection extends BasePage {
    public Page8_Intersection() {
        this.pageNumber = 8;
        this.topic = "交集 (AND)";
        this.description = "A且B同時發生的機率。";
        this.formula = "P(A ∩ B) = P(A) * P(B|A)";
        this.example = "若 P(A)=0.60, P(B|A)=0.35，則 P(A∩B) = 0.60 * 0.35 = 0.21";
    }
}

class Page9_Conditional extends BasePage {
    public Page9_Conditional() {
        this.pageNumber = 9;
        this.topic = "條件機率";
        this.description = "已知B發生時，A發生的機率。";
        this.formula = "P(A|B) = P(A ∩ B) / P(B)";
        this.example = "若 P(B)=0.65, P(A∩B)=0.30，則 P(A|B) = 0.30 / 0.65 ≈ 0.46";
    }
}

class Page10_Independent extends BasePage {
    public Page10_Independent() {
        this.pageNumber = 10;
        this.topic = "獨立事件";
        this.description = "A與B發生與否互不影響。";
        this.formula = "P(A ∩ B) = P(A) * P(B)";
        this.example = "若 P(A)=0.60, P(B)=0.45，則獨立時的交集 P(A∩B) = 0.60 * 0.45 = 0.27";
    }
}

class Page11_Bayes extends BasePage {
    public Page11_Bayes() {
        this.pageNumber = 11;
        this.topic = "貝氏定理";
        this.description = "已知結果，反推原因。";
        this.formula = "P(A|B) = [P(B|A)P(A)] / P(B)";
        this.example = "若 P(A)=0.20, P(B|A)=0.85, P(B)=0.25，則 P(A|B) = (0.85 * 0.20) / 0.25 = 0.68";
    }
}

class Page12_TotalProb extends BasePage {
    public Page12_TotalProb() {
        this.pageNumber = 12;
        this.topic = "全機率公式";
        this.description = "將所有可能導致A發生的條件機率加總。";
        this.formula = "P(A) = Σ P(A|Bi)P(Bi)";
        this.example = "若 B1, B2 各佔 0.5，且 P(A|B1)=0.8, P(A|B2)=0.2，則 P(A) = (0.8*0.5) + (0.2*0.5) = 0.5";
    }
}

class Page13_School1 extends BasePage {
    public Page13_School1() {
        this.pageNumber = 13;
        this.topic = "學校例子";
        this.description = "交大中：建中J人，北一女B人，總人數N。";
        this.formula = "P(建中) = J / N,  P(北一女) = B / N";
        this.example = "若總人數 N=100，建中 J=30 人，北一女 B=20 人，則 P(建中) = 30 / 100 = 0.3";
    }
}

class Page14_School2 extends BasePage {
    public Page14_School2() {
        this.pageNumber = 14;
        this.topic = "建中或北一女 (互斥)";
        this.description = "兩者不可能同時發生，故直接相加。";
        this.formula = "P(建中 ∪ 北一女) = (J + B) / N";
        this.example = "延續上例：P(建中∪北一女) = (30 + 20) / 100 = 0.5";
    }
}

// 3. 主程式執行
public class Assignment1_Probability {
    public static void main(String[] args) {
        System.out.println("=== Assignment 1: Probability (Individual Classes & Full Examples) ===\n");

        // 利用 Polymorphism (多型) 管理所有子類別實體
        BasePage[] pages = new BasePage[13];
        pages[0] = new Page2_Def();
        pages[1] = new Page3_SampleSpace();
        pages[2] = new Page4_Event();
        pages[3] = new Page5_Formula();
        pages[4] = new Page6_Complement();
        pages[5] = new Page7_Union();
        pages[6] = new Page8_Intersection();
        pages[7] = new Page9_Conditional();
        pages[8] = new Page10_Independent();
        pages[9] = new Page11_Bayes();
        pages[10] = new Page12_TotalProb();
        pages[11] = new Page13_School1();
        pages[12] = new Page14_School2();

        // 循環輸出每一頁的資訊
        for (BasePage page : pages) {
            page.displayPageInfo();
        }
    }
}