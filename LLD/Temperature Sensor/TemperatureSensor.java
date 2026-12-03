import java.util.ArrayList;
class TemperatureSensor {
    // Add private storage for accepted readings.
    private ArrayList<Integer> sensorData = new ArrayList<>();
    // getReadings must return a copy, not this internal collection.

    public TemperatureSensor() {
    }

    public boolean addReading(int value) {
        if(value>=-50 && value<=150){
        sensorData.add(value);
        return true;
        }
        return false;
    }

    public int getReadingCount() {
        return sensorData.size();
    }

    public double getAverage() {
        int sum = 0;
        for(int val:sensorData){
            sum+=val;
        }
        if(sensorData.size()>0)
        {
                return (double)sum/sensorData.size();
        }
        return 0;
    }

    public int[] getReadings() {
        int tempArr[] = new int[sensorData.size()];
        for(int i=0;i<sensorData.size();i++){
            tempArr[i]=sensorData.get(i);
        }
        return tempArr;
    }

    public static void main(String[] args) {

  TemperatureSensor obj = new TemperatureSensor();
  System.out.println(obj.getAverage());
  System.out.println(obj.addReading(20));
  System.out.println(obj.addReading(30));
  System.out.println(obj.addReading(20));
  System.out.println(obj.addReading(5));
  System.out.println(obj.getReadingCount());
  System.out.println(obj.getAverage());
  System.out.println(obj.getReadings().toString());

    }
}