# Q3 SIMATS-style Pseudocode

## (a) Allocate the next available appointment slot
BEGIN
    INPUT doctor, requestedDate
    SET slotFound = FALSE
    FOR each slot in doctor's availableSlots
        IF slot.date = requestedDate AND slot.status = AVAILABLE THEN
            SET slot.status = BOOKED
            DISPLAY slot
            SET slotFound = TRUE
            BREAK
        END IF
    END FOR
    IF slotFound = FALSE THEN
        DISPLAY "No slot available; add patient to waiting list"
        RETURN WAITLIST
    END IF
    RETURN BOOKED
END

## (b) Select the next patient
BEGIN
    IF waitingQueue is EMPTY THEN
        DISPLAY "Queue is empty"
        RETURN NULL
    END IF
    SET selectedPatient = NULL
    SET highestPriority = very large number
    FOR each patient in waitingQueue
        IF patient record is invalid THEN
            CONTINUE
        END IF
        IF patient is Emergency THEN
            SET priority = 1
        ELSE IF patient.age >= 60 THEN
            SET priority = 2
        ELSE IF patient has appointment THEN
            SET priority = 3
        ELSE
            SET priority = 4
        END IF
        IF priority < highestPriority THEN
            SET highestPriority = priority
            SET selectedPatient = patient
        END IF
    END FOR
    REMOVE selectedPatient from waitingQueue
    RETURN selectedPatient
END

## Control statement explanation
- if-else selects a rule based on category, age or slot status.
- switch can select a fee policy or appointment mode from fixed options.
- break exits the loop after a suitable slot is found.
- continue skips an invalid queue record.
- return sends the selected slot/patient or a no-result value to the caller.
