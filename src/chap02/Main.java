package chap02;

public class Main {
    private int basesalary;
    private int bonus;
    public Main(int basesalary, int bonus){
        setBasesalary(basesalary);
        setBonus(bonus);
    }

    public int calculateSalary(char grade) {
        // 输入验证
        if (grade < 'A' || grade > 'E') {
            throw new IllegalArgumentException("Invalid grade: " + grade + ". Grade must be between A and E.");
        }

        switch (grade) {
            case 'A':
                return basesalary + bonus;
            case 'B':
                return basesalary + (int)(bonus * 0.8);
            case 'C':
                return basesalary + (int)(bonus * 0.6);
            case 'D':
                return basesalary + (int)(bonus * 0.4);
            case 'E':
                return basesalary;
            default:
                // 这行理论上不会执行到，因为上面已经做了输入验证
                throw new IllegalArgumentException("Unexpected grade: " + grade);
        }
    }
    private void setBasesalary(int baseSalary) {
        if (baseSalary < 0) {
            throw new IllegalArgumentException("底薪不能小于0");
        }
        this.basesalary= baseSalary;
    }
    private int getBasesalary() {
        return basesalary;
    }

    private int getBonus() {
        return bonus;
    }

    private void setBonus(int bonus) {
        if (bonus < 0) {
            throw new IllegalArgumentException("奖金不能小于0");
        }
        this.bonus = bonus;
    }
}
