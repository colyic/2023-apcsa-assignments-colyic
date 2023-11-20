public class AppointmentBook {
    // 8 periods (1-8)
    // duration (0 - 59 minutes)
    
    public int findFreeBlock(int period, int duration) {
        int count = 0;
        
        for (int i = 1; i < 60; i ++) {
            if (isMinuteFree(period, i)) {
                count++;
            } else {
                count = 0;
            }

            if (count == duration) {
                return i - duration;
            }
        }
        return -1;
    }

    public boolean makeAppointment(int startPeriod, int endPeriod, int duration) {
        for(int i = startPeriod; i < endPeriod; i++) {
            if (findFreeBlock(i, duration) != -1) {
                reserveBlock(i, findFreeBlock(i, duration), duration);
                return true;
            }
        }
        return false;
    }
}