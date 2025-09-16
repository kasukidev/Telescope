package cc.insidious.telescope.utilities.number;

import lombok.experimental.UtilityClass;

@UtilityClass
public class NumberUtil {
    public String formatCost(long number){
        return String.format("%,d", number);
    }

    public String formatCost(double number) {
        return String.format("%,.2f", number);
    }

    public double calculateTax(long price) {
        return price * 0.015;
    }
}
