# Q1 Design Notes

## Inputs
Patient ID, name, age, category; doctor ID, speciality and fee; appointment date/time; payment status.

## Outputs
Registration confirmation, token, appointment confirmation, queue order, bill and daily summary.

## Candidate classes
Patient, Doctor, Appointment, Bill, Token, QueueManager and HealthCentre.

## Business rules and assumptions
- Patient IDs are unique.
- Token numbers are unique per branch per day.
- One doctor cannot have two bookings in the same time slot.
- Emergency patients receive highest queue priority.
- Patients aged 60 or above are treated as senior citizens.
- Doctors accept bookings only during available hours.
- Bills are generated after consultation.
