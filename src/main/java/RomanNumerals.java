import java.util.HashMap;

public class RomanNumerals {
    static void main() {
        HashMap<Integer,String> romanNumeralsList = new HashMap<>();
        romanNumeralsList.put(1, "I");
        romanNumeralsList.put(2, "II");
        romanNumeralsList.put(3, "III");
        romanNumeralsList.put(4, "IV");
        romanNumeralsList.put(5, "V");
        romanNumeralsList.put(6, "VI");
        romanNumeralsList.put(7, "VII");
        romanNumeralsList.put(8, "VIII");
        romanNumeralsList.put(9, "IX");
        romanNumeralsList.put(10, "X");

        // use here to try it out - change the number to whatever you want:
        try {
            System.out.println(getRomanNumerals(romanNumeralsList, 22));
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static String getRomanNumerals(HashMap<Integer, String> romanNumeralsList, int number) {

        String ten = romanNumeralsList.get(10);

        if (number > 20) {
            throw new IllegalArgumentException("We only accept numbers till 20!");
        }

        String result = "";

        if (number >= 1 && number <= 10) {
            result = romanNumeralsList.get(number);
            return result;
        } else if (number <= 20) {
            int remainder = number - 10;
            result = ten.concat(romanNumeralsList.get(remainder));
            return result;
        }

        return result;
    }
}
