# Classroom Resource Booking and Conflict Management System

A console-based Java prototype for scheduling shared classroom resources.

## Features
- Book rooms, labs and seminar halls by date and time.
- Reject overlapping bookings for the same resource and date.
- Allow adjacent bookings and simultaneous bookings for different resources.
- List bookings chronologically and cancel by ID.
- Validate resource names, faculty names and time intervals.

## Run (JDK 8 or later)
```sh
javac BookingSystem.java BookingSystemTest.java
java BookingSystem
```
## Test
```sh
java BookingSystemTest
```
The regression tests cover conflicts, adjacent intervals, separate resources, cancellation, rebooking and invalid intervals.

## Design
A LinkedHashMap maps resource names to ArrayLists of bookings. Conflict detection scans the selected resource's bookings in O(n) time and uses the condition `newStart < existingEnd && existingStart < newEnd` for matching dates. Booking records encapsulate scheduling details. Java LocalDate and LocalTime handle date and time parsing.

## Limitations
Data is stored in memory and is lost when the program exits. This prototype does not include authentication, database persistence, a web frontend or concurrent access.

This implementation was prepared with AI assistance and should be reviewed and tested before use as a skills demonstration.
