public class СourseСonvector {
    public static double converter(UsdRates from, UsdRates to, double amount) {
        return (amount * from.getRate()) / to.getRate();
    }
}
