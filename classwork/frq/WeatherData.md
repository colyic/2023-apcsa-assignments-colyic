public class WeatherData {
    private ArrayList<Double> temperatures;

    public void cleanData(double lower, double upper) {
        if (temperatures.size() > 0) {
            for (int i = 0; i < temperatures.size(); i++) {
                if (temperatures.get(i) < lower || temperatures.get(i) > upper) {
                    temperatures.remove(i);
                    i = i - 1;
                }
            }
        }
    }

    public int longestHeatWave(double threshold) {
        int highestCount = 0;
        int count = 0;

        for (int i = 0; i < temperatures.size(); i++) {
            if (temperatures.get(i) > threshold) {
                count++;
            } else {
                if (count > highestCount) {
                    highestCount = count;
                }
                count = 0;
            }
        }
        return highestCount;
    }
}