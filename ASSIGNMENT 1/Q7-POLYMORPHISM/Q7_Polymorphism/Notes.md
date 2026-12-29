# Q7 Notes
- Overloading: calculateFee(int) and calculateFee(int, int) are selected at compile time.
- Overriding: subclasses replace calculatePriority(); the runtime object determines the method.
- @Override asks the compiler to verify the override.
- final prevents a method/class/variable from being overridden/extended/reassigned as applicable.
- equals() compares logical equality; hashCode() must be consistent with equals().
- Trace: Patient reference points to EmergencyPatient; calling calculatePriority() executes EmergencyPatient.calculatePriority(), returning 1.
