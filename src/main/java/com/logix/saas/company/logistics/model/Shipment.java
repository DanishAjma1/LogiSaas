package com.logix.saas.company.logistics.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.sql.Date;

@Entity
@Table(name = "SHIPMENTS")
@Setter
@Getter
public class Shipment {
    @Id
    @Column(name = "ID")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vehicle_id")
    private Vehicle vehicle;

    @Column(name = "TRACKING_NUMBER")
    private String trackingNumber;

    @Column(name = "CURRENT_CITY")
    private String currentCity;

    @Column(name = "DESTINATION_CITY")
    private String destinationCity;

    @Column(name = "LOAD_KG")
    private int loadKg;

    @Column(name = "SHIPMENT_DATE")
    private Date shipmentDate;

    @Column(name = "SHIPMENT_STATUS")
    private String shipmentStatus;

    public Shipment(String trackingNumbers, String destinationCity, String shipmentStatus,Date shipmentDate, int loadKg, String currentCity) {
        this.trackingNumber=trackingNumbers;
        this.destinationCity=destinationCity;
        this.shipmentStatus=shipmentStatus;
        this.shipmentDate= shipmentDate;
        this.loadKg=loadKg;
        this.currentCity=currentCity;
    }

    public Shipment() {
    }
}
