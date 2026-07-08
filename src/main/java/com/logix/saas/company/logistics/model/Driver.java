package com.logix.saas.company.logistics.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "DRIVERS")
@Data
@ToString
public class Driver {
    @Id
    @Column(name = "ID")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "DRIVER_NAME")
    private String driverName;

    @Column(name = "LICENSE_NUMBER")
    private String licenseNumber;

    @Column(name = "Driver_STATUS")
    private String driverStatus;

    @OneToMany(mappedBy = "driver",cascade = CascadeType.ALL)
    private List<Vehicle> vehicleList = new ArrayList<>();

    public Driver(String driverName, String licenseNumber, String driverStatus) {
        this.driverName = driverName;
        this.licenseNumber = licenseNumber;
        this.driverStatus = driverStatus;
    }

    public Driver() {
    }
}
