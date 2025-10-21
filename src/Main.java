/**
 * Purpose: Hypotenuse Calculation
 *
 * @ author SaxbyMod
 * @ version 1.0.0 - Date 8/28/2025
 */
public class Main {

    public static float HypotenuseCalcInt (int B, int H) {
        double Half = 0.5;
        System.out.println("Doing the following; "+ Half + "("+ B + "*" + H + ")");
        return (float)(((double)B*(double)H)*Half);
    }

    public static float HypotenuseCalcDouble (double B, double H) {
        double Half = 0.5;
        System.out.println("Doing the following; "+ Half + "("+ B + "*" + H + ")");
        return (float)((B*H)*Half);
    }

    public static void main(String[] args) {
        System.out.println("Calculating the Hypotenuse of two Integers");
        int retInt = (int)HypotenuseCalcInt(3,4);
        System.out.println("Returned Value: "+ retInt);
        System.out.println("Calculating the Hypotenuse of two Doubles");
        double retDouble = HypotenuseCalcDouble(2.5,5.5);
        System.out.println("Returned Value: "+ retDouble);
    }
}