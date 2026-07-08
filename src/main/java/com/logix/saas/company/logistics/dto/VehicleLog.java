package com.logix.saas.company.logistics.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.Embeddable;
import lombok.Setter;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.Objects;

@Embeddable
@Setter
// A simple structural layout for your log items
public final class VehicleLog {
    private  Timestamp timestamp;
    private  String reason;
    private  double charges;

    public VehicleLog(
            Timestamp timestamp,
            String reason,
            double charges
    ) {
        this.timestamp = timestamp;
        this.reason = reason;
        this.charges = charges;
    }

    public VehicleLog() {
    }


    public Timestamp timestamp() {
        return timestamp;
    }

    public String reason() {
        return reason;
    }

    public double charges() {
        return charges;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null || obj.getClass() != this.getClass()) return false;
        var that = (VehicleLog) obj;
        return Objects.equals(this.timestamp, that.timestamp) &&
                Objects.equals(this.reason, that.reason) &&
                Double.doubleToLongBits(this.charges) == Double.doubleToLongBits(that.charges);
    }

    @Override
    public int hashCode() {
        return Objects.hash(timestamp, reason, charges);
    }

    @Override
    public String toString() {
        return "VehicleLog[" +
                "timestamp=" + timestamp + ", " +
                "reason=" + reason + ", " +
                "charges=" + charges + ']';
    }
}