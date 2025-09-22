public class BmiService {
    public int calculate(double height, int weight) {
        int bmi;
        double index = weight / Math.pow(height, 2);
        bmi = (int) index;
        return bmi;
    }
}
