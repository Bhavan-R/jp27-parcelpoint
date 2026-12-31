
USE parcelpoint_db;

INSERT INTO parcels
(parcel_id, tracking_no, sender_name, sender_phone, receiver_name, receiver_city, weight_kg, charge, status, booked_on)
VALUES
(1, 'PP10000001', 'Arun V', '9000000001', 'Bala S', 'Chennai', 1.20, 140.00, 'DELIVERED', '2026-12-08'),
(2, 'PP10000002', 'Charu M', '9000000002', 'Deepan K', 'Bengaluru', 0.40, 60.00, 'OUT_FOR_DELIVERY', '2026-12-11'),
(3, 'PP10000003', 'Esakki R', '9000000003', 'Farhan A', 'Madurai', 2.75, 260.00, 'IN_TRANSIT', '2026-12-12'),
(4, 'PP10000004', 'Gopi N', '9000000004', 'Hamsa T', 'Coimbatore', 0.90, 100.00, 'BOOKED', '2026-12-13'),
(5, 'PP10000005', 'Indira P', '9000000005', 'Jeeva L', 'Hyderabad', 5.00, 420.00, 'IN_TRANSIT', '2026-12-13');

INSERT INTO parcel_events
(event_id, parcel_id, event_time, location, status)
VALUES
(1, 1, '2026-12-08 11:00:00', 'Coimbatore', 'BOOKED'),
(2, 1, '2026-12-09 06:30:00', 'Coimbatore Hub', 'IN_TRANSIT'),
(3, 1, '2026-12-10 08:15:00', 'Chennai', 'OUT_FOR_DELIVERY'),
(4, 1, '2026-12-10 14:40:00', 'Chennai', 'DELIVERED'),
(5, 2, '2026-12-11 10:20:00', 'Coimbatore', 'BOOKED'),
(6, 2, '2026-12-12 07:00:00', 'Coimbatore Hub', 'IN_TRANSIT'),
(7, 2, '2026-12-14 09:10:00', 'Bengaluru', 'OUT_FOR_DELIVERY'),
(8, 3, '2026-12-12 16:00:00', 'Coimbatore', 'BOOKED'),
(9, 3, '2026-12-13 06:45:00', 'Coimbatore Hub', 'IN_TRANSIT'),
(10, 4, '2026-12-13 12:30:00', 'Coimbatore', 'BOOKED'),
(11, 5, '2026-12-13 17:10:00', 'Coimbatore', 'BOOKED'),
(12, 5, '2026-12-14 05:50:00', 'Coimbatore Hub', 'IN_TRANSIT');
