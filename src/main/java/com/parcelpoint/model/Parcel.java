
package com.parcelpoint.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Parcel {

    private int parcelId;
    private String trackingNo;
    private String senderName;
    private String senderPhone;
    private String receiverName;
    private String receiverCity;
    private BigDecimal weightKg;
    private BigDecimal charge;
    private String status;
    private LocalDate bookedOn;

    public Parcel() {
    }

    public Parcel(int parcelId, String trackingNo, String senderName,
                  String senderPhone, String receiverName, String receiverCity,
                  BigDecimal weightKg, BigDecimal charge, String status,
                  LocalDate bookedOn) {
        this.parcelId = parcelId;
        this.trackingNo = trackingNo;
        this.senderName = senderName;
        this.senderPhone = senderPhone;
        this.receiverName = receiverName;
        this.receiverCity = receiverCity;
        this.weightKg = weightKg;
        this.charge = charge;
        this.status = status;
        this.bookedOn = bookedOn;
    }

    public int getParcelId() {
        return parcelId;
    }

    public void setParcelId(int parcelId) {
        this.parcelId = parcelId;
    }

    public String getTrackingNo() {
        return trackingNo;
    }

    public void setTrackingNo(String trackingNo) {
        this.trackingNo = trackingNo;
    }

    public String getSenderName() {
        return senderName;
    }

    public void setSenderName(String senderName) {
        this.senderName = senderName;
    }

    public String getSenderPhone() {
        return senderPhone;
    }

    public void setSenderPhone(String senderPhone) {
        this.senderPhone = senderPhone;
    }

    public String getReceiverName() {
        return receiverName;
    }

    public void setReceiverName(String receiverName) {
        this.receiverName = receiverName;
    }

    public String getReceiverCity() {
        return receiverCity;
    }

    public void setReceiverCity(String receiverCity) {
        this.receiverCity = receiverCity;
    }

    public BigDecimal getWeightKg() {
        return weightKg;
    }

    public void setWeightKg(BigDecimal weightKg) {
        this.weightKg = weightKg;
    }

    public BigDecimal getCharge() {
        return charge;
    }

    public void setCharge(BigDecimal charge) {
        this.charge = charge;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDate getBookedOn() {
        return bookedOn;
    }

    public void setBookedOn(LocalDate bookedOn) {
        this.bookedOn = bookedOn;
    }
}
