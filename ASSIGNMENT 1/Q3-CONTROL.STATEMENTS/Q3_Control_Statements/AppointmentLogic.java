public class AppointmentLogic {
    static String findSlot(boolean[] booked) {
        for (int i = 0; i < booked.length; i++) {
            if (i < 0) continue;
            if (!booked[i]) {
                booked[i] = true;
                return "Slot " + (i + 1);
            }
        }
        return "No slot available";
    }

    static String nextPatient(String[] names, int[] priority) {
        if (names.length == 0) return "Queue is empty";
        int best = -1;
        for (int i = 0; i < names.length; i++) {
            if (names[i] == null || names[i].isBlank()) continue;
            if (best == -1 || priority[i] < priority[best]) best = i;
        }
        if (best == -1) return "No valid patient";
        return names[best];
    }

    public static void main(String[] args) {
        boolean[] booked = {true, false, false};
        System.out.println("Next available: " + findSlot(booked));

        String[] patients = {"Regular - Anu", "Senior - Bala", "Emergency - Devi"};
        int[] priority = {3, 2, 1}; // lower number means higher priority
        System.out.println("Next patient: " + nextPatient(patients, priority));
        System.out.println("When all slots are booked: " + findSlot(new boolean[]{true, true}));
    }
}
