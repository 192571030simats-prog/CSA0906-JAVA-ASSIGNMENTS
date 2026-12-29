# Q9 Package and Access Design
- model: Patient and Doctor data classes.
- service: AppointmentService business logic.
- app: Main application entry point.
- Fields are private; constructors and public methods form the controlled API.
- AppointmentService uses a private Set to prevent duplicate doctor/date/time bookings.
- Run from this folder: javac -d out src/model/*.java src/service/*.java src/app/*.java
- Then: java -cp out app.Main
