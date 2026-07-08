package com.logix.saas.company.logistics.model;

import com.logix.saas.company.logistics.dto.VehicleLog;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Filter;
import org.hibernate.annotations.FilterDef;
import org.hibernate.annotations.ParamDef;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "VEHICLES")

@FilterDef(name = "tenantFilter", parameters = @ParamDef(name = "tenantId", type = String.class))
@Filter(name="tenantFilter", condition = "tenant_id = :tenantId")

@Setter
@Getter
public class Vehicle {
    @Id
    @Column(name = "ID")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToMany(mappedBy = "vehicle", cascade = CascadeType.ALL)
    private List<Shipment> shipmentList = new ArrayList<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "DRIVER_ID")
    private Driver driver;

    @Column(name = "PLATE_NUMBER")
    private String plateNumber;

    @Column(name = "VEHICLE_MODEL")
    private String vehicleModel;

    @Column(name = "VEHICLE_STATUS")
    private String vehicleStatus;

    @ElementCollection
    @CollectionTable(name = "vehicle_main_logs", joinColumns = @JoinColumn(name = "vehicle_id"))
    private List<VehicleLog> mainLogs = new ArrayList<>();

    @Column(name = "CAPACITY_KG")
    private Integer capacityKg;

    @Column(name = "TENANT_ID")
    private String tenantId;

    @PrePersist
    @PreUpdate
    public void prePersist(){
        String tenantId= com.logix.saas.company.logistics.context.TenantContext.getTenantId();
        if(tenantId!=null)
        {
            this.tenantId = tenantId;
        }
    }


    public Vehicle(String plateNumber, String vehicleModel, String vehicleStatus, Integer capacityKg) {
        this.plateNumber = plateNumber;
        this.vehicleModel = vehicleModel;
        this.vehicleStatus = vehicleStatus;
        this.capacityKg = capacityKg;
    }

    public Vehicle(){}

}
