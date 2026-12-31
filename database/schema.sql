USE parcelpoint_db;

DROP TABLE IF EXISTS parcel_events;
DROP TABLE IF EXISTS parcels;

CREATE TABLE parcels (
    parcel_id INT PRIMARY KEY AUTO_INCREMENT,
    tracking_no VARCHAR(10) NOT NULL UNIQUE,
    sender_name VARCHAR(100) NOT NULL,
    sender_phone VARCHAR(10) NOT NULL,
    receiver_name VARCHAR(100) NOT NULL,
    receiver_city VARCHAR(40) NOT NULL,
    weight_kg DECIMAL(5,2) NOT NULL,
    charge DECIMAL(7,2) NOT NULL,
    status VARCHAR(16) NOT NULL DEFAULT 'BOOKED',
    booked_on DATE NOT NULL
) ENGINE=InnoDB
DEFAULT CHARSET=utf8mb4
COLLATE=utf8mb4_general_ci;

CREATE TABLE parcel_events (
    event_id INT PRIMARY KEY AUTO_INCREMENT,
    parcel_id INT NOT NULL,
    event_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    location VARCHAR(40) NOT NULL,
    status VARCHAR(16) NOT NULL
) ENGINE=InnoDB
DEFAULT CHARSET=utf8mb4
COLLATE=utf8mb4_general_ci;