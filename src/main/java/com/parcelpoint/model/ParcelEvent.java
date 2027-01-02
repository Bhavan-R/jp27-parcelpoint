
package com.parcelpoint.model;

import java.time.LocalDateTime;

public class ParcelEvent {

    private int eventId;
    private int parcelId;
    private LocalDateTime eventTime;
    private String location;
    private String status;

    public ParcelEvent() {
    }

    public ParcelEvent(int eventId, int parcelId, LocalDateTime eventTime,
                       String location, String status) {
        this.eventId = eventId;
        this.parcelId = parcelId;
        this.eventTime = eventTime;
        this.location = location;
        this.status = status;
    }

    public int getEventId() {
        return eventId;
    }

    public void setEventId(int eventId) {
        this.eventId = eventId;
    }

    public int getParcelId() {
        return parcelId;
    }

    public void setParcelId(int parcelId) {
        this.parcelId = parcelId;
    }

    public LocalDateTime getEventTime() {
        return eventTime;
    }

    public void setEventTime(LocalDateTime eventTime) {
        this.eventTime = eventTime;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
