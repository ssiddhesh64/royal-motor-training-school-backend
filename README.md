# Driving School Backend

Backend system for managing a motor training school, including **user management, slot scheduling, and concurrency-safe booking system**.

---

## Features

- User management APIs
- Slot scheduling and availability system
- Concurrency-safe slot booking (prevents double booking)
- REST API design
- Clean layered architecture (Controller → Service → Repository)

---

## Tech Stack

- Java
- Spring Boot
- Spring Data JPA
- H2 Database (development)
- PostgreSQL

---

## APIs

### User APIs
- `POST /users` → Create user
- `GET /users` → Fetch users

---

### Slot APIs
- `GET /slots` → Get available slots

---

### Booking APIs
- `POST /bookings` → Book a slot

---

## Slot Booking Design

- Predefined time slots stored in database
- Each booking references a `slot_id`
- Concurrency handled using:
    - Transactional locking (`SELECT ... FOR UPDATE`)
    - Capacity checks to prevent overbooking

---

## Example Booking Request

```json
{
  "userId": 1,
  "slotId": 10
}