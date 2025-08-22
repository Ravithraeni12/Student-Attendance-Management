package com.attendance;

import java.util.HashMap;
import java.util.Map;

public class AttendanceRecord {
    private Map<String, String> attendanceStatus; // date → status

    public AttendanceRecord() {
        this.attendanceStatus = new HashMap<>();
    }

    public boolean addAttendance(String date, String status) {
        if (attendanceStatus.containsKey(date)) {
            return false; // already marked
        }
        attendanceStatus.put(date, status);
        return true;
    }

    public Map<String, String> getAttendanceStatus() {
        return attendanceStatus;
    }

    public int getTotalPresentDays() {
        int count = 0;
        for (String status : attendanceStatus.values()) {
            if (status.equalsIgnoreCase("Present")) {
                count++;
            }
        }
        return count;
    }
}
