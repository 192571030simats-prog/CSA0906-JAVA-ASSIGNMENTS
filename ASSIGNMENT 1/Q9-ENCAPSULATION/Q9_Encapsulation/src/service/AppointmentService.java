package service;

import java.util.HashSet;
import java.util.Set;

public class AppointmentService {
    private final Set<String> bookedSlots = new HashSet<>();

    public boolean book(String doctorId, String date, String time) {
        String key = doctorId + "|" + date + "|" + time;
        return bookedSlots.add(key);
    }
}
