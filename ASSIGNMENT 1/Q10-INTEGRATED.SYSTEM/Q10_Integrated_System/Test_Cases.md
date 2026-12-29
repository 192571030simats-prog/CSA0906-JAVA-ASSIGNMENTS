# Q10 Test Plan

| Test | Input / condition | Expected result |
|---|---|---|
| T1 | Register regular patient | Patient gets a unique token |
| T2 | Register senior patient age 67 | Patient is assigned senior priority |
| T3 | Register emergency patient | Emergency receives highest priority |
| T4 | Book doctor D01 at same date/time twice | First succeeds; second is rejected |
| T5 | Tele-consultation with fee Rs.500 | Tele fee becomes Rs.550 before subsidy |
| T6 | Eligible patient receives 20% subsidy | Final bill is Rs.440 |
| T7 | Negative age | Registration rejected |
| T8 | Negative doctor fee | Doctor creation rejected |

## Requirement impact analysis
The original design is retained and extended. Appointment gains a consultation mode; bill calculation applies a tele-consultation charge and subsidy rule. The queue priority method already supports emergency and senior cases. This avoids rewriting stable patient and doctor classes.

## Limitations
This prototype uses in-memory collections, so data is lost when the program ends. It does not include login, database persistence, real calendar integration or concurrent multi-user booking. A production system should use a database and branch-specific token sequences.
