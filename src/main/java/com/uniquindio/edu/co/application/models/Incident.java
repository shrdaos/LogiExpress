package com.uniquindio.edu.co.application.models;

import com.uniquindio.edu.co.application.models.enums.ShipmentStatus;

import java.util.Date;
import java.util.UUID;

public class Incident {
    private String id;
    private String description;
    private Date timestamp;
    private ShipmentStatus relatedStatus;

    public Incident(String description, ShipmentStatus relatedStatus) {
        this.id = UUID.randomUUID().toString();
        this.description = description;
        this.timestamp = new Date();
        this.relatedStatus = relatedStatus;
    }

    public Incident(String id, String description, Date timestamp, ShipmentStatus relatedStatus) {
        this.id = id;
        this.description = description;
        this.timestamp = timestamp;
        this.relatedStatus = relatedStatus;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Date getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Date timestamp) {
        this.timestamp = timestamp;
    }

    public ShipmentStatus getRelatedStatus() {
        return relatedStatus;
    }

    public void setRelatedStatus(ShipmentStatus relatedStatus) {
        this.relatedStatus = relatedStatus;
    }

    public void report() {
        // Log incident reporting
        System.out.println("Incident reported: " + this.description);
    }

    @Override
    public String toString() {
        return "Incident{" +
                "id='" + id + '\'' +
                ", description='" + description + '\'' +
                ", timestamp=" + timestamp +
                ", relatedStatus=" + relatedStatus +
                '}';
    }
}

